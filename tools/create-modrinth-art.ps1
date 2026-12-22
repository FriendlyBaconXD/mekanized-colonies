Add-Type -AssemblyName System.Drawing

$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot

function New-Brush([System.Drawing.Color]$top, [System.Drawing.Color]$bottom, [int]$height) {
    return New-Object System.Drawing.Drawing2D.LinearGradientBrush(
        [System.Drawing.Point]::new(0, 0),
        [System.Drawing.Point]::new(0, $height),
        $top,
        $bottom
    )
}

function Save-Png([System.Drawing.Bitmap]$bitmap, [string]$path) {
    $bitmap.Save($path, [System.Drawing.Imaging.ImageFormat]::Png)
    $bitmap.Dispose()
}

function Draw-Block([System.Drawing.Graphics]$g, [int]$x, [int]$y, [int]$w, [int]$h, [System.Drawing.Color]$front, [System.Drawing.Color]$side, [System.Drawing.Color]$roof) {
    $depth = [Math]::Max(8, [int]($w * 0.16))
    $frontBrush = New-Object System.Drawing.SolidBrush($front)
    $sideBrush = New-Object System.Drawing.SolidBrush($side)
    $roofBrush = New-Object System.Drawing.SolidBrush($roof)
    $g.FillRectangle($frontBrush, $x, $y, $w, $h)
    $g.FillPolygon($sideBrush, @(
        [System.Drawing.Point]::new($x + $w, $y),
        [System.Drawing.Point]::new($x + $w + $depth, $y - $depth),
        [System.Drawing.Point]::new($x + $w + $depth, $y + $h - $depth),
        [System.Drawing.Point]::new($x + $w, $y + $h)
    ))
    $g.FillPolygon($roofBrush, @(
        [System.Drawing.Point]::new($x, $y),
        [System.Drawing.Point]::new($x + $depth, $y - $depth),
        [System.Drawing.Point]::new($x + $w + $depth, $y - $depth),
        [System.Drawing.Point]::new($x + $w, $y)
    ))
    $frontBrush.Dispose()
    $sideBrush.Dispose()
    $roofBrush.Dispose()
}

function Draw-Window([System.Drawing.Graphics]$g, [int]$x, [int]$y, [int]$w, [int]$h) {
    $glow = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(220, 52, 225, 242))
    $frame = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(220, 24, 66, 82), 3)
    $g.FillRectangle($glow, $x, $y, $w, $h)
    $g.DrawRectangle($frame, $x, $y, $w, $h)
    $glow.Dispose()
    $frame.Dispose()
}

function Draw-Pipe([System.Drawing.Graphics]$g, [System.Drawing.Point[]]$points, [int]$width = 12) {
    $shadow = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(220, 64, 31, 25), ($width + 6))
    $copper = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(255, 204, 112, 52), $width)
    $g.DrawLines($shadow, $points)
    $g.DrawLines($copper, $points)
    $shadow.Dispose()
    $copper.Dispose()
}

# Square project icon.
$icon = New-Object System.Drawing.Bitmap(1024, 1024)
$ig = [System.Drawing.Graphics]::FromImage($icon)
$ig.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
$bg = New-Brush ([System.Drawing.Color]::FromArgb(255, 11, 18, 29)) ([System.Drawing.Color]::FromArgb(255, 29, 49, 61)) 1024
$ig.FillRectangle($bg, 0, 0, 1024, 1024)
$bg.Dispose()

$outer = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(80, 87, 239, 255), 28)
$inner = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(235, 62, 220, 247), 12)
$copper = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(235, 213, 122, 57), 16)
$ig.DrawEllipse($outer, 150, 150, 724, 724)
$ig.DrawEllipse($inner, 188, 188, 648, 648)
$ig.DrawArc($copper, 210, 210, 600, 600, 212, 178)
$ig.DrawArc($copper, 210, 210, 600, 600, 32, 178)
$outer.Dispose()
$inner.Dispose()
$copper.Dispose()

Draw-Block $ig 240 560 150 190 ([System.Drawing.Color]::FromArgb(255, 48, 73, 84)) ([System.Drawing.Color]::FromArgb(255, 28, 45, 55)) ([System.Drawing.Color]::FromArgb(255, 92, 111, 117))
Draw-Block $ig 430 460 190 290 ([System.Drawing.Color]::FromArgb(255, 54, 81, 91)) ([System.Drawing.Color]::FromArgb(255, 30, 49, 59)) ([System.Drawing.Color]::FromArgb(255, 104, 123, 125))
Draw-Block $ig 670 540 125 210 ([System.Drawing.Color]::FromArgb(255, 45, 70, 82)) ([System.Drawing.Color]::FromArgb(255, 27, 44, 55)) ([System.Drawing.Color]::FromArgb(255, 89, 108, 115))
Draw-Window $ig 282 602 46 56
Draw-Window $ig 482 522 58 72
Draw-Window $ig 574 522 24 72
Draw-Window $ig 704 585 38 50

$coreGlow = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(70, 44, 228, 255))
$core = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(255, 96, 235, 249))
$ig.FillEllipse($coreGlow, 302, 260, 420, 420)
$ig.FillEllipse($core, 392, 350, 240, 240)
$coreGlow.Dispose()
$core.Dispose()
$coreLine = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(255, 222, 255, 255), 12)
$ig.DrawEllipse($coreLine, 392, 350, 240, 240)
$ig.DrawLine($coreLine, 512, 392, 512, 548)
$ig.DrawLine($coreLine, 432, 470, 592, 470)
$coreLine.Dispose()
Save-Png $icon (Join-Path $root "modrinth-icon.png")
$ig.Dispose()

# Wide featured gallery image.
$gallery = New-Object System.Drawing.Bitmap(1600, 900)
$gg = [System.Drawing.Graphics]::FromImage($gallery)
$gg.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
$sky = New-Brush ([System.Drawing.Color]::FromArgb(255, 18, 27, 52)) ([System.Drawing.Color]::FromArgb(255, 91, 52, 71)) 900
$gg.FillRectangle($sky, 0, 0, 1600, 900)
$sky.Dispose()

$sun = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(100, 255, 209, 115))
$gg.FillEllipse($sun, 1120, 130, 270, 270)
$sun.Dispose()
$horizon = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(255, 34, 42, 49))
$gg.FillRectangle($horizon, 0, 610, 1600, 290)
$horizon.Dispose()
$road = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(255, 46, 53, 55))
$gg.FillPolygon($road, @(
    [System.Drawing.Point]::new(0, 900),
    [System.Drawing.Point]::new(1600, 900),
    [System.Drawing.Point]::new(1060, 650),
    [System.Drawing.Point]::new(680, 650)
))
$road.Dispose()

# Distant settlement silhouettes.
Draw-Block $gg 80 480 250 150 ([System.Drawing.Color]::FromArgb(255, 38, 49, 58)) ([System.Drawing.Color]::FromArgb(255, 26, 35, 44)) ([System.Drawing.Color]::FromArgb(255, 65, 77, 84))
Draw-Block $gg 350 430 210 200 ([System.Drawing.Color]::FromArgb(255, 40, 52, 60)) ([System.Drawing.Color]::FromArgb(255, 27, 37, 45)) ([System.Drawing.Color]::FromArgb(255, 67, 80, 86))
Draw-Block $gg 1260 470 250 160 ([System.Drawing.Color]::FromArgb(255, 38, 49, 58)) ([System.Drawing.Color]::FromArgb(255, 26, 35, 44)) ([System.Drawing.Color]::FromArgb(255, 65, 77, 84))
Draw-Window $gg 145 525 42 50
Draw-Window $gg 425 480 44 60
Draw-Window $gg 1350 520 42 50

# Main power station.
Draw-Block $gg 535 350 540 320 ([System.Drawing.Color]::FromArgb(255, 55, 74, 82)) ([System.Drawing.Color]::FromArgb(255, 30, 43, 50)) ([System.Drawing.Color]::FromArgb(255, 111, 120, 116))
Draw-Block $gg 690 190 230 160 ([System.Drawing.Color]::FromArgb(255, 62, 82, 89)) ([System.Drawing.Color]::FromArgb(255, 33, 49, 57)) ([System.Drawing.Color]::FromArgb(255, 133, 132, 116))
Draw-Block $gg 960 285 155 365 ([System.Drawing.Color]::FromArgb(255, 49, 68, 77)) ([System.Drawing.Color]::FromArgb(255, 27, 42, 50)) ([System.Drawing.Color]::FromArgb(255, 101, 111, 108))
Draw-Block $gg 470 500 110 170 ([System.Drawing.Color]::FromArgb(255, 45, 64, 72)) ([System.Drawing.Color]::FromArgb(255, 25, 40, 48)) ([System.Drawing.Color]::FromArgb(255, 88, 102, 103))
Draw-Window $gg 610 410 86 105
Draw-Window $gg 760 410 86 105
Draw-Window $gg 910 410 86 105
Draw-Window $gg 728 242 48 60
Draw-Window $gg 834 242 48 60
Draw-Window $gg 1004 360 48 70
Draw-Window $gg 1004 470 48 70

# Energy core and beam.
$beam = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(85, 64, 229, 255), 46)
$beamCore = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(205, 140, 246, 255), 12)
$gg.DrawLine($beam, 805, 145, 805, 360)
$gg.DrawLine($beamCore, 805, 145, 805, 360)
$beam.Dispose()
$beamCore.Dispose()
$ring = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(220, 71, 226, 242), 16)
$gg.DrawEllipse($ring, 720, 510, 170, 170)
$ring.Dispose()

# Utility corridors and substations.
Draw-Pipe $gg @(
    [System.Drawing.Point]::new(540, 610),
    [System.Drawing.Point]::new(360, 730),
    [System.Drawing.Point]::new(175, 730)
) 16
Draw-Pipe $gg @(
    [System.Drawing.Point]::new(1080, 610),
    [System.Drawing.Point]::new(1230, 735),
    [System.Drawing.Point]::new(1440, 735)
) 16
Draw-Block $gg 140 690 180 110 ([System.Drawing.Color]::FromArgb(255, 51, 70, 78)) ([System.Drawing.Color]::FromArgb(255, 29, 44, 51)) ([System.Drawing.Color]::FromArgb(255, 105, 112, 106))
Draw-Block $gg 1300 695 180 105 ([System.Drawing.Color]::FromArgb(255, 51, 70, 78)) ([System.Drawing.Color]::FromArgb(255, 29, 44, 51)) ([System.Drawing.Color]::FromArgb(255, 105, 112, 106))
Draw-Window $gg 195 725 38 42
Draw-Window $gg 1355 730 38 42

# Citizen silhouettes working around the station.
$citizen = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(255, 20, 27, 32))
foreach ($p in @(@(420, 690), @(1165, 690), @(580, 735), @(1080, 745))) {
    $gg.FillEllipse($citizen, $p[0], $p[1], 18, 18)
    $gg.FillRectangle($citizen, $p[0] + 4, $p[1] + 17, 10, 35)
    $gg.DrawLine([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(255, 20, 27, 32), 6), $p[0] + 8, $p[1] + 50, $p[0] + 2, $p[1] + 72)
    $gg.DrawLine([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(255, 20, 27, 32), 6), $p[0] + 8, $p[1] + 50, $p[0] + 15, $p[1] + 72)
}
$citizen.Dispose()
Save-Png $gallery (Join-Path $root "modrinth-gallery.png")
$gg.Dispose()

Write-Host "Created modrinth-icon.png and modrinth-gallery.png"
