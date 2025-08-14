Write-Host "========================================" -ForegroundColor Green
Write-Host "Compilando y ejecutando Progra3_TPO" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green

Write-Host ""
Write-Host "Limpiando compilaciones anteriores..." -ForegroundColor Yellow
mvn clean

Write-Host ""
Write-Host "Compilando el proyecto..." -ForegroundColor Yellow
mvn compile

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "ERROR: La compilacion fallo!" -ForegroundColor Red
    Read-Host "Presiona Enter para continuar"
    exit 1
}

Write-Host ""
Write-Host "Ejecutando el programa..." -ForegroundColor Yellow
mvn exec:java -Dexec.mainClass="org.example.util.Main"

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "ERROR: La ejecucion fallo!" -ForegroundColor Red
    Read-Host "Presiona Enter para continuar"
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Programa ejecutado exitosamente!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Read-Host "Presiona Enter para continuar" 