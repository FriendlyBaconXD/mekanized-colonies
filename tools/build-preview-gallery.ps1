param(
    [string]$Root = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
)

$ErrorActionPreference = "Stop"
$manifestPath = Join-Path $Root "style/buildings.json"
$outputPath = Join-Path $Root "previews/index.html"
$manifest = Get-Content $manifestPath -Raw | ConvertFrom-Json

function Html([object]$Value) {
    return [System.Net.WebUtility]::HtmlEncode([string]$Value)
}

$cards = foreach ($building in $manifest) {
    $imageRoot = Join-Path $Root "previews/buildings/$($building.id)"
    $images = @()
    if (Test-Path $imageRoot) {
        $images = Get-ChildItem $imageRoot -File |
            Where-Object { $_.Extension -in ".png", ".jpg", ".jpeg", ".webp" } |
            Sort-Object Name
    }

    $schematics = Get-ChildItem (Join-Path $Root "style/schematics") -Recurse -File -ErrorAction SilentlyContinue |
        Where-Object { $_.Extension -eq ".nbt" -and $_.BaseName -like "$($building.schematicPrefix)*" }

    $imageMarkup = if ($images.Count -gt 0) {
        ($images | ForEach-Object {
            $relative = [System.IO.Path]::GetRelativePath($Root, $_.FullName).Replace("\", "/")
            "<img src='../$relative' alt='$(Html $building.name) preview' loading='lazy' />"
        }) -join ""
    } else {
        "<div class='placeholder'>Preview pending</div>"
    }

    $schematicState = if ($schematics.Count -gt 0) {
        "Schematic ready: $($schematics.Count)"
    } else {
        "Schematic pending"
    }
    $previewState = if ($images.Count -gt 0) {
        "Preview ready: $($images.Count)"
    } else {
        "Preview pending"
    }

    @"
      <article class='card'>
        <div class='images'>$imageMarkup</div>
        <div class='body'>
          <h2>$(Html $building.name)</h2>
          <p class='category'>$(Html $building.category) · $($building.levels) levels</p>
          <p>$previewState<br />$schematicState</p>
        </div>
      </article>
"@
}

$html = @"
<!doctype html>
<html lang='en'>
<head>
  <meta charset='utf-8' />
  <meta name='viewport' content='width=device-width, initial-scale=1' />
  <title>Mekanized Colonies — Building Preview Gallery</title>
  <style>
    :root { color-scheme: dark; font-family: system-ui, sans-serif; }
    body { max-width: 1400px; margin: 0 auto; padding: 2rem; background: #151719; color: #eef0f2; }
    h1 { margin-bottom: .25rem; }
    .intro { color: #afb8c0; margin-top: 0; }
    .grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 1rem; }
    .card { overflow: hidden; border: 1px solid #394149; border-radius: 10px; background: #20252a; }
    .images { min-height: 180px; display: grid; grid-template-columns: repeat(auto-fit, minmax(140px, 1fr)); background: #101214; }
    img { width: 100%; height: 220px; object-fit: contain; }
    .placeholder { display: grid; place-items: center; min-height: 180px; color: #89939c; }
    .body { padding: 1rem; }
    .body h2 { margin: 0; }
    .category { color: #76d2b0; text-transform: uppercase; font-size: .75rem; letter-spacing: .08em; }
  </style>
</head>
<body>
  <h1>Mekanized Colonies Building Preview Gallery</h1>
  <p class='intro'>Every building in the Classic-derived style pack is tracked here. A release is not style-complete until its schematic and preview are ready.</p>
  <main class='grid'>
    $($cards -join "`n")
  </main>
</body>
</html>
"@

New-Item -ItemType Directory -Force (Split-Path $outputPath) | Out-Null
Set-Content -Path $outputPath -Value $html -Encoding UTF8
Write-Host "Wrote $outputPath with $($manifest.Count) building cards."
