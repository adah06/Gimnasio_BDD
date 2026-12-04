# Sistema de Gestión de Gimnasio – FitZone

Aplicación de escritorio en Java (Maven + Swing) para administrar sucursales, socios,
membresías, pagos, clases grupales, instructores y máquinas.

## Requisitos
- JDK y NetBeans (o cualquier IDE con soporte para Maven)
- MySQL 8

## 1. Crear la base de datos

**Linux / macOS (terminal), desde esta carpeta:**
```bash
mysql -u root -p < database/Gimnasio.sql
```

**Windows:**
```cmd
mysql -u root -p < database\Gimnasio.sql
```

```cmd
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p < database\Gimnasio.sql
```

**MySQL Workbench:** Server → Data Import → Import from Self-Contained File →
elige `database/Gimnasio.sql` → Start Import.

> Importar el archivo de nuevo borra las tablas y las vuelve a crear con los datos de ejemplo.

## 2. Configurar la conexión

Si tu MySQL usa otro usuario o contraseña, cámbialos en
`src/main/java/mx/gym/gimnasio/modelo/MySQLConnectionManager.java`.

## 3. Ejecutar
Abre la carpeta `Gimnasio` en NetBeans y presiona Run
