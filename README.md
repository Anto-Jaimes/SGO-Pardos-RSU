# SGO-Pardos RSU — Prototipo Java

Prototipo del **Sistema de Gestión Operativa, Control de Mermas y Responsabilidad Social Universitaria (SGO-Pardos RSU)** para **Pardos Chicken**, desarrollado en Java aplicando los patrones de arquitectura **N-Capas**, **MVC**, **DAO** y conexión **JDBC** para Microsoft SQL Server 2019, junto con controles de accesibilidad **WCAG 2.1 Nivel AA**.

## Integrantes (Grupo 03 — UTP)
- Jaimes Daza, Julibeth Antonela (`U24224354`)
- Loa Rojas, Jahn Pahol (`U24244017`)
- Chavez Bernuy, Josef (`U24204986`)

## Estructura del Proyecto
```text
SGO-Pardos-RSU/
├── dist/
│   └── ProyectoFinal_Grupo3_Prototipo.jar   # Ejecutable listo para usar
├── manifest.txt
└── src/main/java/pe/edu/utp/pardos/
    ├── MainApplication.java
    ├── config/          # DatabaseConnectionFactory (Singleton JDBC SQL Server)
    ├── controller/      # ComandaController (MVC)
    ├── dao/             # Interfaces IComandaDAO, ILoteInsumoDAO, IActaDonacionDAO
    ├── dao/impl/        # Implementaciones JDBC transaccionales (ACID)
    ├── gui/             # VentanaPrincipal (Swing + Accesibilidad WCAG 2.1 AA)
    ├── model/entity/    # Comanda, DetalleComanda, LoteInsumo, ActaDonacion
    ├── service/impl/    # ComandaServiceImpl, DonacionRSUServiceImpl
    └── view/            # FrmComandaMozoView
```

## Ejecución Rápida
Requiere **Java 21+** (o recompilar con JDK 17+):

```bash
java -jar dist/ProyectoFinal_Grupo3_Prototipo.jar
```

## Compilación desde el Código Fuente
```bash
mkdir bin
javac -encoding UTF-8 -d bin $(find src/main/java -name "*.java")
jar cfm dist/ProyectoFinal_Grupo3_Prototipo.jar manifest.txt -C bin .
```

En Windows PowerShell:
```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$files = Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d bin $files
jar cfm dist\ProyectoFinal_Grupo3_Prototipo.jar manifest.txt -C bin .
```
