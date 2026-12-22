$manifest = Get-Content -Raw "C:\Users\WKEC\Projects\Mekanized-Colonies\style\buildings.json" | ConvertFrom-Json
$cards = foreach($b in $manifest){
  $img = "$($b.schematicPrefix).png"
  "<article class='card'><img src='$img' alt='$($b.name) preview'><h2>$($b.name)</h2><p><strong>Category:</strong> $($b.category)</p><p><strong>Schematic:</strong> $($b.schematicPrefix) (levels $($b.levels))</p><p class='note'>Concept preview image generated. Replace with in-game schematic render after scan.</p></article>"
}
$html = @"
<!doctype html>
<html lang='en'>
<head>
<meta charset='utf-8'>
<meta name='viewport' content='width=device-width,initial-scale=1'>
<title>Mekanized Colonies - Building Previews</title>
<style>
body{font-family:Segoe UI,Arial,sans-serif;background:#14181d;color:#eef3f8;margin:0;padding:32px}
h1{margin:0 0 8px} p.lead{color:#b8c3cf;max-width:900px}
.grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(320px,1fr));gap:20px;margin-top:24px}
.card{background:#1d232c;border:1px solid #303947;border-radius:12px;padding:16px}
.card img{width:100%;height:auto;border-radius:8px;border:1px solid #394352;background:#111}
.card h2{margin:12px 0 8px;font-size:20px}
.card p{margin:6px 0;color:#c9d4df}
.note{color:#9fb0c2;font-size:13px}
</style>
</head>
<body>
<h1>Mekanized Colonies - Building Previews</h1>
<p class='lead'>Preview image for every planned style-pack building. These are generated concept previews; final previews should be replaced with in-game schematic renders after MineColonies scan/export.</p>
<div class='grid'>
$($cards -join "`n")
</div>
</body>
</html>
"@
[System.IO.File]::WriteAllText("C:\Users\WKEC\Projects\Mekanized-Colonies\previews\index.html",$html,[System.Text.UTF8Encoding]::new($false))
'ok'
