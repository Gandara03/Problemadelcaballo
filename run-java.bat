@echo off
echo ========================================
echo Compilando y ejecutando Progra3_TPO
echo ========================================

echo.
echo Limpiando archivos compilados anteriores...
if exist "target" rmdir /s /q target
mkdir target

echo.
echo Compilando el proyecto con javac...
javac -d target -cp "src/main/java" src/main/java/org/example/util/Main.java src/main/java/org/example/model/*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: La compilacion fallo!
    pause
    exit /b 1
)

echo.
echo Ejecutando el programa...
java -cp target org.example.util.Main

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: La ejecucion fallo!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Programa ejecutado exitosamente!
echo ========================================
pause 