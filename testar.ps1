$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
foreach ($pasta in Get-ChildItem -Directory | Where-Object { $_.Name -match '^\d{2}-' }) {
    Write-Host "=== $($pasta.Name) ==="
    $saida = Join-Path $pasta.FullName 'out'
    New-Item -ItemType Directory -Force $saida | Out-Null
    $fontes = @(Get-ChildItem $pasta.FullName -Filter '*.java' | ForEach-Object { $_.FullName })
    & javac -encoding UTF-8 -d $saida @fontes
    if ($LASTEXITCODE -ne 0) { throw "Falha na compilacao" }
    $classe = if (Test-Path (Join-Path $pasta.FullName 'Teste.java')) { 'Teste' } else { 'Main' }
    & java -cp $saida $classe
    if ($LASTEXITCODE -ne 0) { throw "Falha no teste" }
}
Write-Host 'Todos os exercicios passaram.'
