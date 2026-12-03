# Компілює навмисно хибні приклади й показує повідомлення компілятора.
# Спершу зберіть проєкт: mvn compile
$root = Split-Path $PSScriptRoot -Parent
$classes = Join-Path $root "target\classes"
$tmp = Join-Path $env:TEMP "pr02-errors"
New-Item -ItemType Directory -Force $tmp | Out-Null
foreach ($f in "access-model\SamePackageAccess.java", "access-app\OtherPackageAccess.java", "final\FinalProbe.java") {
    Write-Host "===== javac $f"
    javac "-J-Dstdout.encoding=UTF-8" "-J-Dstderr.encoding=UTF-8" -encoding UTF-8 -cp $classes -d $tmp (Join-Path $PSScriptRoot $f) 2>&1 | ForEach-Object { "$_" }
}
