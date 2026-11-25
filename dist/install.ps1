$adb = Join-Path $env:LOCALAPPDATA 'Android\Sdk\platform-tools\adb.exe'
$files = @('base.apk', 'split_config.arm64_v8a.apk', 'split_config.xxhdpi.apk')
$total = ($files | ForEach-Object { (Get-Item $_).Length } | Measure-Object -Sum).Sum

& $adb shell 'pm uninstall com.qazaqtour.qazaqtour' | Out-Null
foreach ($f in $files) {
    & $adb push $f ("/data/local/tmp/$f") | Out-Null
}

$reply = & $adb shell "pm install-create -r -S $total"
if ($reply -notmatch '\[(\d+)\]') { throw "install-create failed: $reply" }
$sid = $Matches[1]

foreach ($f in $files) {
    $size = (Get-Item $f).Length
    $r = & $adb shell "pm install-write -S $size $sid $f /data/local/tmp/$f"
    if ($r -notmatch 'Success') { throw "install-write failed for $f`: $r" }
}

& $adb shell "pm install-commit $sid"

