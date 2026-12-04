-- Base de datos del sistema de gimnasio FitZone
-- Importar con: mysql -u root -p < database/Gimnasio.sql

CREATE DATABASE IF NOT EXISTS `Gimnasio` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `Gimnasio`;

-- MySQL dump 10.13  Distrib 8.4.13, for Linux (x86_64)
--
-- Host: localhost    Database: Gimnasio
-- ------------------------------------------------------
-- Server version	8.4.13-0ubuntu0.26.04.2

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `Asistencia`
--

DROP TABLE IF EXISTS `Asistencia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Asistencia` (
  `id_asistencia` int NOT NULL AUTO_INCREMENT,
  `id_socio` int NOT NULL,
  `id_sucursal` int NOT NULL,
  `fecha_ingreso` date NOT NULL,
  `hora_ingreso` time NOT NULL,
  PRIMARY KEY (`id_asistencia`),
  KEY `fk_asistencia_socio` (`id_socio`),
  KEY `fk_asistencia_sucursal` (`id_sucursal`),
  CONSTRAINT `fk_asistencia_socio` FOREIGN KEY (`id_socio`) REFERENCES `Socio` (`id_socio`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_asistencia_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Asistencia`
--

LOCK TABLES `Asistencia` WRITE;
/*!40000 ALTER TABLE `Asistencia` DISABLE KEYS */;
INSERT INTO `Asistencia` VALUES (1,1,1,'2026-11-30','07:05:00'),(2,2,1,'2026-11-29','07:20:00'),(3,3,2,'2026-11-28','19:10:00'),(4,5,1,'2026-11-27','19:35:00'),(5,7,3,'2026-11-26','07:45:00'),(6,11,1,'2026-11-25','18:50:00'),(7,12,2,'2026-12-01','08:15:00'),(8,15,1,'2026-11-30','19:05:00'),(9,17,4,'2026-11-29','12:30:00'),(10,19,2,'2026-11-28','07:10:00'),(11,1,1,'2026-11-27','20:10:00'),(12,2,3,'2026-11-26','19:20:00'),(13,3,1,'2026-11-25','06:40:00'),(14,5,2,'2026-12-01','07:30:00'),(15,7,1,'2026-11-30','17:55:00'),(16,11,1,'2026-11-29','19:50:00'),(17,12,5,'2026-11-28','09:00:00'),(18,15,2,'2026-11-27','07:15:00'),(19,17,1,'2026-11-26','19:15:00'),(20,19,3,'2026-11-25','13:20:00');
/*!40000 ALTER TABLE `Asistencia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Beneficio`
--

DROP TABLE IF EXISTS `Beneficio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Beneficio` (
  `id_beneficio` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(80) NOT NULL,
  PRIMARY KEY (`id_beneficio`),
  UNIQUE KEY `uq_beneficio_nombre` (`nombre`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Beneficio`
--

LOCK TABLES `Beneficio` WRITE;
/*!40000 ALTER TABLE `Beneficio` DISABLE KEYS */;
INSERT INTO `Beneficio` VALUES (16,'Acceso 24 horas'),(6,'Acceso a todas las sucursales'),(17,'App de seguimiento'),(12,'Área de pesas libre'),(14,'Bebida isotónica diaria'),(2,'Casillero personal'),(18,'Clases de alberca'),(1,'Clases grupales ilimitadas'),(19,'Congelamiento sin costo'),(15,'Descuento en tienda'),(13,'Entrenador personal 1 sesión'),(4,'Estacionamiento'),(7,'Evaluación física mensual'),(9,'Invitado gratis 1 vez al mes'),(20,'Kit de bienvenida'),(8,'Plan nutricional'),(10,'Sauna'),(3,'Toallas'),(5,'Uso de regaderas'),(11,'Vapor');
/*!40000 ALTER TABLE `Beneficio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Catalogo_Planes`
--

DROP TABLE IF EXISTS `Catalogo_Planes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Catalogo_Planes` (
  `id_catalogoPlanes` int NOT NULL AUTO_INCREMENT,
  `id_plan_base` int DEFAULT NULL,
  `nombre` varchar(60) NOT NULL,
  `duracion_dias` int NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_catalogoPlanes`),
  UNIQUE KEY `uq_catalogo_nombre` (`nombre`),
  KEY `fk_catalogo_base` (`id_plan_base`),
  CONSTRAINT `fk_catalogo_base` FOREIGN KEY (`id_plan_base`) REFERENCES `Catalogo_Planes` (`id_catalogoPlanes`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `ck_catalogo_duracion` CHECK ((`duracion_dias` > 0)),
  CONSTRAINT `ck_catalogo_precio` CHECK ((`precio` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Catalogo_Planes`
--

LOCK TABLES `Catalogo_Planes` WRITE;
/*!40000 ALTER TABLE `Catalogo_Planes` DISABLE KEYS */;
INSERT INTO `Catalogo_Planes` VALUES (1,NULL,'Mensual básico',30,499.00),(2,1,'Trimestral premium',90,1499.00),(3,1,'Anual',365,4999.00),(4,1,'Semestral',180,2699.00),(5,1,'Mensual estudiante',30,399.00),(6,1,'Mensual premium',30,699.00),(7,1,'Trimestral básico',90,1299.00),(8,3,'Anual premium',365,6499.00),(9,1,'Familiar mensual',30,1199.00),(10,1,'Pareja mensual',30,899.00),(11,1,'Corporativo mensual',30,449.00),(12,3,'Corporativo anual',365,4599.00),(13,1,'Senior mensual',30,349.00),(14,NULL,'Fin de semana',30,299.00),(15,NULL,'Pase diario',1,80.00),(16,NULL,'Pase semanal',7,250.00),(17,NULL,'Solo clases grupales',30,549.00),(18,1,'Solo pesas',30,429.00),(19,1,'Bimestral',60,949.00),(20,3,'Anual estudiante',365,3999.00);
/*!40000 ALTER TABLE `Catalogo_Planes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Clase`
--

DROP TABLE IF EXISTS `Clase`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Clase` (
  `id_clase` int NOT NULL AUTO_INCREMENT,
  `id_sucursal` int NOT NULL,
  `id_disciplina` int NOT NULL,
  `id_instructor` int NOT NULL,
  `dia_semana` varchar(15) NOT NULL,
  `hora_inicio` time NOT NULL,
  `hora_fin` time NOT NULL,
  `cupo_maximo` int NOT NULL,
  PRIMARY KEY (`id_clase`),
  KEY `fk_clase_sucursal` (`id_sucursal`),
  KEY `fk_clase_disciplina` (`id_disciplina`),
  KEY `fk_clase_instructor` (`id_instructor`),
  CONSTRAINT `fk_clase_disciplina` FOREIGN KEY (`id_disciplina`) REFERENCES `Disciplina` (`id_disciplina`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_clase_instructor` FOREIGN KEY (`id_instructor`) REFERENCES `Instructor` (`id_instructor`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_clase_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `ck_clase_cupo` CHECK ((`cupo_maximo` > 0)),
  CONSTRAINT `ck_clase_horas` CHECK ((`hora_fin` > `hora_inicio`))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Clase`
--

LOCK TABLES `Clase` WRITE;
/*!40000 ALTER TABLE `Clase` DISABLE KEYS */;
INSERT INTO `Clase` VALUES (1,1,1,1,'Lunes','07:00:00','08:00:00',20),(2,2,2,2,'Martes','08:00:00','09:00:00',25),(3,3,3,3,'Miércoles','19:00:00','20:00:00',12),(4,4,4,4,'Jueves','18:00:00','19:00:00',18),(5,5,5,5,'Viernes','07:00:00','07:45:00',15),(6,6,6,6,'Sábado','20:00:00','21:00:00',20),(7,7,7,7,'Lunes','09:00:00','10:00:00',25),(8,8,8,8,'Martes','19:00:00','19:50:00',12),(9,9,9,9,'Miércoles','06:00:00','07:00:00',18),(10,10,10,10,'Jueves','17:00:00','18:00:00',15),(11,1,11,11,'Viernes','07:00:00','08:00:00',20),(12,2,12,12,'Sábado','08:00:00','09:00:00',25),(13,3,13,13,'Lunes','19:00:00','20:00:00',12),(14,4,14,14,'Martes','18:00:00','19:00:00',18),(15,5,15,15,'Miércoles','07:00:00','07:45:00',15),(16,6,16,16,'Jueves','20:00:00','21:00:00',20),(17,7,17,17,'Viernes','09:00:00','10:00:00',25),(18,8,18,18,'Sábado','19:00:00','19:50:00',12),(19,9,19,19,'Lunes','06:00:00','07:00:00',18),(20,10,20,20,'Martes','17:00:00','18:00:00',15);
/*!40000 ALTER TABLE `Clase` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Contacto_Emergencia`
--

DROP TABLE IF EXISTS `Contacto_Emergencia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Contacto_Emergencia` (
  `id_socio` int NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `nombre` varchar(120) NOT NULL,
  PRIMARY KEY (`id_socio`,`telefono`),
  CONSTRAINT `fk_contacto_socio` FOREIGN KEY (`id_socio`) REFERENCES `Socio` (`id_socio`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Contacto_Emergencia`
--

LOCK TABLES `Contacto_Emergencia` WRITE;
/*!40000 ALTER TABLE `Contacto_Emergencia` DISABLE KEYS */;
INSERT INTO `Contacto_Emergencia` VALUES (1,'5547390041','María López (familiar)'),(2,'3347397172','José Martínez (familiar)'),(3,'8147404303','Rosa Jiménez (familiar)'),(4,'2227411434','Juan Romero (familiar)'),(5,'9997418565','Carmen Ruiz (familiar)'),(6,'4427425696','Luis Torres (familiar)'),(7,'2287432827','Teresa Sánchez (familiar)'),(8,'9517439958','Miguel Ramírez (familiar)'),(9,'4437447089','Leticia Domínguez (familiar)'),(10,'7227454220','Roberto Castillo (familiar)'),(11,'5547461351','Silvia Morales (familiar)'),(12,'3347468482','Alejandro Hernández (familiar)'),(13,'8147475613','Martha Ortiz (familiar)'),(14,'2227482744','Ernesto Flores (familiar)'),(15,'9997489875','Beatriz Medina (familiar)'),(16,'4427497006','Raúl Aguilar (familiar)'),(17,'2287504137','Irma Reyes (familiar)'),(18,'9517511268','Alberto Santos (familiar)'),(19,'4437518399','Gloria Vargas (familiar)'),(20,'7227525530','Enrique Navarro (familiar)');
/*!40000 ALTER TABLE `Contacto_Emergencia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Disciplina`
--

DROP TABLE IF EXISTS `Disciplina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Disciplina` (
  `id_disciplina` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(60) NOT NULL,
  PRIMARY KEY (`id_disciplina`),
  UNIQUE KEY `uq_disciplina_nombre` (`nombre`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Disciplina`
--

LOCK TABLES `Disciplina` WRITE;
/*!40000 ALTER TABLE `Disciplina` DISABLE KEYS */;
INSERT INTO `Disciplina` VALUES (12,'Aeróbics'),(19,'Aqua aeróbics'),(18,'Barre'),(10,'Body Combat'),(9,'Body Pump'),(6,'Box'),(17,'Calistenia'),(16,'Cardio Dance'),(4,'CrossFit'),(7,'Entrenamiento funcional'),(8,'HIIT'),(13,'Kickboxing'),(5,'Pilates'),(20,'Power Yoga'),(2,'Spinning'),(11,'Step'),(15,'Stretching'),(14,'TRX'),(1,'Yoga'),(3,'Zumba');
/*!40000 ALTER TABLE `Disciplina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Disponibilidad_Equipo`
--

DROP TABLE IF EXISTS `Disponibilidad_Equipo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Disponibilidad_Equipo` (
  `id_disp_equipo` int NOT NULL AUTO_INCREMENT,
  `id_sucursal` int NOT NULL,
  `num_inventario` int NOT NULL,
  `dia_semana` varchar(15) NOT NULL,
  `hora_inicio` time NOT NULL,
  `hora_fin` time NOT NULL,
  `cantidad_total` int NOT NULL,
  `cantidad_ocupada` int NOT NULL,
  PRIMARY KEY (`id_disp_equipo`),
  KEY `fk_dispeq_maquina` (`id_sucursal`,`num_inventario`),
  CONSTRAINT `fk_dispeq_maquina` FOREIGN KEY (`id_sucursal`, `num_inventario`) REFERENCES `Maquina` (`id_sucursal`, `num_inventario`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `ck_dispeq_horas` CHECK ((`hora_fin` > `hora_inicio`)),
  CONSTRAINT `ck_dispeq_ocupada` CHECK (((`cantidad_ocupada` >= 0) and (`cantidad_ocupada` <= `cantidad_total`))),
  CONSTRAINT `ck_dispeq_total` CHECK ((`cantidad_total` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Disponibilidad_Equipo`
--

LOCK TABLES `Disponibilidad_Equipo` WRITE;
/*!40000 ALTER TABLE `Disponibilidad_Equipo` DISABLE KEYS */;
INSERT INTO `Disponibilidad_Equipo` VALUES (1,1,12,'Lunes','07:00:00','08:00:00',8,5),(2,1,13,'Martes','08:00:00','09:00:00',10,9),(3,1,14,'Miércoles','19:00:00','20:00:00',4,4),(4,1,15,'Jueves','18:00:00','19:00:00',6,1),(5,2,12,'Viernes','07:00:00','07:45:00',5,2),(6,2,21,'Sábado','20:00:00','21:00:00',8,5),(7,2,22,'Lunes','09:00:00','10:00:00',10,9),(8,3,38,'Martes','19:00:00','19:50:00',4,4),(9,4,39,'Miércoles','06:00:00','07:00:00',6,1),(10,5,40,'Jueves','17:00:00','18:00:00',5,2),(11,6,41,'Viernes','07:00:00','08:00:00',8,5),(12,7,42,'Sábado','08:00:00','09:00:00',10,9),(13,8,43,'Lunes','19:00:00','20:00:00',4,4),(14,9,44,'Martes','18:00:00','19:00:00',6,1),(15,10,45,'Miércoles','07:00:00','07:45:00',5,2),(16,11,46,'Jueves','20:00:00','21:00:00',8,5),(17,12,47,'Viernes','09:00:00','10:00:00',10,9),(18,13,48,'Sábado','19:00:00','19:50:00',4,4),(19,14,49,'Lunes','06:00:00','07:00:00',6,1),(20,15,50,'Martes','17:00:00','18:00:00',5,2);
/*!40000 ALTER TABLE `Disponibilidad_Equipo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Disponibilidad_Instructor`
--

DROP TABLE IF EXISTS `Disponibilidad_Instructor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Disponibilidad_Instructor` (
  `id_disp_instructor` int NOT NULL AUTO_INCREMENT,
  `id_instructor` int NOT NULL,
  `id_disciplina` int NOT NULL,
  `id_horario_semanal` int NOT NULL,
  `disponible` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id_disp_instructor`),
  KEY `fk_dispins_instructor` (`id_instructor`),
  KEY `fk_dispins_disciplina` (`id_disciplina`),
  KEY `fk_dispins_horario` (`id_horario_semanal`),
  CONSTRAINT `fk_dispins_disciplina` FOREIGN KEY (`id_disciplina`) REFERENCES `Disciplina` (`id_disciplina`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_dispins_horario` FOREIGN KEY (`id_horario_semanal`) REFERENCES `Horario_Semanal` (`id_horario_semanal`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_dispins_instructor` FOREIGN KEY (`id_instructor`) REFERENCES `Instructor` (`id_instructor`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Disponibilidad_Instructor`
--

LOCK TABLES `Disponibilidad_Instructor` WRITE;
/*!40000 ALTER TABLE `Disponibilidad_Instructor` DISABLE KEYS */;
INSERT INTO `Disponibilidad_Instructor` VALUES (1,1,1,1,1),(2,2,2,2,1),(3,3,3,3,1),(4,4,4,4,0),(5,5,5,5,1),(6,6,6,6,1),(7,7,7,7,1),(8,8,8,8,0),(9,9,9,9,1),(10,10,10,10,1),(11,11,11,11,1),(12,12,12,12,0),(13,13,13,13,1),(14,14,14,14,1),(15,15,15,15,1),(16,16,16,16,0),(17,17,17,17,1),(18,18,18,18,1),(19,19,19,19,1),(20,20,20,20,0);
/*!40000 ALTER TABLE `Disponibilidad_Instructor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Empresa`
--

DROP TABLE IF EXISTS `Empresa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Empresa` (
  `id_empresa` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(120) NOT NULL,
  `año_inicio` int NOT NULL,
  PRIMARY KEY (`id_empresa`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Empresa`
--

LOCK TABLES `Empresa` WRITE;
/*!40000 ALTER TABLE `Empresa` DISABLE KEYS */;
INSERT INTO `Empresa` VALUES (1,'FitZone S.A. de C.V.',2015),(2,'FitZone Noroeste',2016),(3,'FitZone Norte',2017),(4,'FitZone Noreste',2018),(5,'FitZone Pacífico',2019),(6,'FitZone Sureste',2020),(7,'FitZone Sur',2021),(8,'FitZone Centro-Norte',2014),(9,'FitZone Baja California',2015),(10,'FitZone Bajío',2016),(11,'FitZone Occidente',2017),(12,'FitZone Golfo',2018),(13,'FitZone Centro',2019),(14,'FitZone Península',2020),(15,'FitZone Valle de México',2021),(16,'FitZone Huasteca',2014),(17,'FitZone Istmo',2015),(18,'FitZone Express',2016),(19,'FitZone Premium',2017),(20,'FitZone Franquicias',2018);
/*!40000 ALTER TABLE `Empresa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Encargado`
--

DROP TABLE IF EXISTS `Encargado`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Encargado` (
  `id_encargado` int NOT NULL AUTO_INCREMENT,
  `id_sucursal` int NOT NULL,
  `nombre_completo` varchar(120) NOT NULL,
  `datos_contacto` varchar(120) NOT NULL,
  PRIMARY KEY (`id_encargado`),
  UNIQUE KEY `uq_encargado_sucursal` (`id_sucursal`),
  CONSTRAINT `fk_encargado_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Encargado`
--

LOCK TABLES `Encargado` WRITE;
/*!40000 ALTER TABLE `Encargado` DISABLE KEYS */;
INSERT INTO `Encargado` VALUES (1,1,'Laura Méndez Ortiz','5596546917 / encargado1@fitzone.mx'),(2,2,'Ricardo Salas Pérez','3396550624 / encargado2@fitzone.mx'),(3,3,'Mónica Herrera Cruz','8196554331 / encargado3@fitzone.mx'),(4,4,'Jorge Lara Domínguez','2226558038 / encargado4@fitzone.mx'),(5,5,'Patricia Vega Ruiz','9996561745 / encargado5@fitzone.mx'),(6,6,'Héctor Morales Gil','4426565452 / encargado6@fitzone.mx'),(7,7,'Daniela Ríos Lagunes','2286569159 / encargado7@fitzone.mx'),(8,8,'Fernando Castro Luna','9516572866 / encargado8@fitzone.mx'),(9,9,'Adriana Peña Solís','4436576573 / encargado9@fitzone.mx'),(10,10,'Omar Gutiérrez Mora','7226580280 / encargado10@fitzone.mx'),(11,11,'Verónica Flores Aguilar','4446583987 / encargado11@fitzone.mx'),(12,12,'Arturo Navarro León','4496587694 / encargado12@fitzone.mx'),(13,13,'Claudia Ramos Ochoa','6626591401 / encargado13@fitzone.mx'),(14,14,'Sergio Campos Rivera','6146595108 / encargado14@fitzone.mx'),(15,15,'Gabriela Torres Baez','8446598815 / encargado15@fitzone.mx'),(16,16,'Manuel Ortega Sosa','6676602522 / encargado16@fitzone.mx'),(17,17,'Rosa Delgado Cano','9936606229 / encargado17@fitzone.mx'),(18,18,'Iván Mejía Fuentes','9616609936 / encargado18@fitzone.mx'),(19,19,'Elena Cortés Ibarra','4926613643 / encargado19@fitzone.mx'),(20,20,'Pablo Reyes Andrade','6866617350 / encargado20@fitzone.mx');
/*!40000 ALTER TABLE `Encargado` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Horario_MayorAfluencia`
--

DROP TABLE IF EXISTS `Horario_MayorAfluencia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Horario_MayorAfluencia` (
  `id_mayor_afluencia` int NOT NULL AUTO_INCREMENT,
  `id_horario_semanal` int NOT NULL,
  `id_sucursal` int NOT NULL,
  `fecha` date NOT NULL,
  `nivel_afluencia` varchar(30) NOT NULL,
  `asistencias_promedio` int DEFAULT NULL,
  `observaciones` varchar(150) DEFAULT NULL,
  PRIMARY KEY (`id_mayor_afluencia`),
  UNIQUE KEY `uq_afluencia_horario` (`id_horario_semanal`),
  KEY `fk_afluencia_sucursal` (`id_sucursal`),
  CONSTRAINT `fk_afluencia_horario` FOREIGN KEY (`id_horario_semanal`) REFERENCES `Horario_Semanal` (`id_horario_semanal`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_afluencia_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `ck_afluencia_promedio` CHECK ((`asistencias_promedio` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Horario_MayorAfluencia`
--

LOCK TABLES `Horario_MayorAfluencia` WRITE;
/*!40000 ALTER TABLE `Horario_MayorAfluencia` DISABLE KEYS */;
INSERT INTO `Horario_MayorAfluencia` VALUES (1,1,1,'2026-12-01','alto',46,'Pico de ingreso'),(2,2,2,'2026-11-30','medio',30,NULL),(3,3,3,'2026-11-29','alto',48,'Pico de ingreso'),(4,4,4,'2026-11-28','alto',49,'Pico de ingreso'),(5,5,5,'2026-11-27','alto',45,'Pico de ingreso'),(6,6,6,'2026-11-26','medio',29,NULL),(7,7,7,'2026-11-25','bajo',14,NULL),(8,8,8,'2026-11-24','alto',48,'Pico de ingreso'),(9,9,9,'2026-11-23','bajo',16,NULL),(10,10,10,'2026-11-22','medio',28,NULL),(11,11,1,'2026-11-21','alto',46,'Pico de ingreso'),(12,12,2,'2026-11-20','medio',30,NULL),(13,13,3,'2026-11-19','alto',48,'Pico de ingreso'),(14,14,4,'2026-11-18','alto',49,'Pico de ingreso'),(15,15,5,'2026-11-17','alto',45,'Pico de ingreso'),(16,16,6,'2026-11-16','medio',29,NULL),(17,17,7,'2026-11-15','bajo',14,NULL),(18,18,8,'2026-11-14','alto',48,'Pico de ingreso'),(19,19,9,'2026-11-13','bajo',16,NULL),(20,20,10,'2026-11-12','medio',28,NULL);
/*!40000 ALTER TABLE `Horario_MayorAfluencia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Horario_Semanal`
--

DROP TABLE IF EXISTS `Horario_Semanal`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Horario_Semanal` (
  `id_horario_semanal` int NOT NULL AUTO_INCREMENT,
  `id_sucursal` int NOT NULL,
  `id_clase` int DEFAULT NULL,
  `id_instructor` int NOT NULL,
  `dia_semana` varchar(15) NOT NULL,
  `hora_inicio` time NOT NULL,
  `hora_fin` time NOT NULL,
  PRIMARY KEY (`id_horario_semanal`),
  KEY `fk_horario_sucursal` (`id_sucursal`),
  KEY `fk_horario_clase` (`id_clase`),
  KEY `fk_horario_instructor` (`id_instructor`),
  CONSTRAINT `fk_horario_clase` FOREIGN KEY (`id_clase`) REFERENCES `Clase` (`id_clase`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_horario_instructor` FOREIGN KEY (`id_instructor`) REFERENCES `Instructor` (`id_instructor`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_horario_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `ck_horario_horas` CHECK ((`hora_fin` > `hora_inicio`))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Horario_Semanal`
--

LOCK TABLES `Horario_Semanal` WRITE;
/*!40000 ALTER TABLE `Horario_Semanal` DISABLE KEYS */;
INSERT INTO `Horario_Semanal` VALUES (1,1,1,1,'Lunes','07:00:00','08:00:00'),(2,2,2,2,'Martes','08:00:00','09:00:00'),(3,3,3,3,'Miércoles','19:00:00','20:00:00'),(4,4,4,4,'Jueves','18:00:00','19:00:00'),(5,5,5,5,'Viernes','07:00:00','07:45:00'),(6,6,6,6,'Sábado','20:00:00','21:00:00'),(7,7,7,7,'Lunes','09:00:00','10:00:00'),(8,8,8,8,'Martes','19:00:00','19:50:00'),(9,9,9,9,'Miércoles','06:00:00','07:00:00'),(10,10,10,10,'Jueves','17:00:00','18:00:00'),(11,1,11,11,'Viernes','07:00:00','08:00:00'),(12,2,12,12,'Sábado','08:00:00','09:00:00'),(13,3,13,13,'Lunes','19:00:00','20:00:00'),(14,4,14,14,'Martes','18:00:00','19:00:00'),(15,5,15,15,'Miércoles','07:00:00','07:45:00'),(16,6,16,16,'Jueves','20:00:00','21:00:00'),(17,7,17,17,'Viernes','09:00:00','10:00:00'),(18,8,18,18,'Sábado','19:00:00','19:50:00'),(19,9,19,19,'Lunes','06:00:00','07:00:00'),(20,10,20,20,'Martes','17:00:00','18:00:00');
/*!40000 ALTER TABLE `Horario_Semanal` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Inscripcion_Sesion`
--

DROP TABLE IF EXISTS `Inscripcion_Sesion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Inscripcion_Sesion` (
  `id_socio` int NOT NULL,
  `id_sesion` int NOT NULL,
  `fecha_inscripcion` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_socio`,`id_sesion`),
  KEY `fk_inscripcion_sesion` (`id_sesion`),
  CONSTRAINT `fk_inscripcion_sesion` FOREIGN KEY (`id_sesion`) REFERENCES `Sesion` (`id_sesion`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_inscripcion_socio` FOREIGN KEY (`id_socio`) REFERENCES `Socio` (`id_socio`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Inscripcion_Sesion`
--

LOCK TABLES `Inscripcion_Sesion` WRITE;
/*!40000 ALTER TABLE `Inscripcion_Sesion` DISABLE KEYS */;
INSERT INTO `Inscripcion_Sesion` VALUES (1,1,'2026-11-14 10:00:00'),(1,11,'2026-11-04 10:00:00'),(2,2,'2026-11-08 10:00:00'),(2,12,'2026-11-19 10:00:00'),(3,3,'2026-11-23 10:00:00'),(3,13,'2026-11-14 10:00:00'),(5,4,'2026-11-10 10:00:00'),(5,14,'2026-11-08 10:00:00'),(7,5,'2026-11-04 10:00:00'),(7,15,'2026-11-23 10:00:00'),(11,6,'2026-11-19 10:00:00'),(11,16,'2026-11-10 10:00:00'),(12,7,'2026-11-14 10:00:00'),(12,17,'2026-11-04 10:00:00'),(15,8,'2026-11-08 10:00:00'),(15,18,'2026-11-19 10:00:00'),(17,9,'2026-11-23 10:00:00'),(17,19,'2026-11-14 10:00:00'),(19,10,'2026-11-10 10:00:00'),(19,20,'2026-11-08 10:00:00');
/*!40000 ALTER TABLE `Inscripcion_Sesion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Instructor`
--

DROP TABLE IF EXISTS `Instructor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Instructor` (
  `id_instructor` int NOT NULL AUTO_INCREMENT,
  `id_sucursal_base` int NOT NULL,
  `nombre_completo` varchar(120) NOT NULL,
  `id_encargado` int NOT NULL,
  PRIMARY KEY (`id_instructor`),
  KEY `fk_instructor_sucursal` (`id_sucursal_base`),
  KEY `fk_instructor_encargado` (`id_encargado`),
  CONSTRAINT `fk_instructor_encargado` FOREIGN KEY (`id_encargado`) REFERENCES `Encargado` (`id_encargado`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_instructor_sucursal` FOREIGN KEY (`id_sucursal_base`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Instructor`
--

LOCK TABLES `Instructor` WRITE;
/*!40000 ALTER TABLE `Instructor` DISABLE KEYS */;
INSERT INTO `Instructor` VALUES (1,1,'Andrea Solano Vázquez',1),(2,2,'Carlos Mendoza Ríos',2),(3,3,'Diana Paredes Luna',3),(4,4,'Eduardo Lagunes Cruz',4),(5,5,'Fabiola Rosas Mena',5),(6,6,'Gerardo Pineda Ruiz',6),(7,7,'Hilda Barrios Sosa',7),(8,8,'Ismael Cuevas Ortiz',8),(9,9,'Julieta Hernández Mora',9),(10,10,'Kevin Zárate Díaz',10),(11,1,'Lorena Aguirre Pérez',1),(12,2,'Mario Escobar León',2),(13,3,'Nadia Galván Torres',3),(14,4,'Octavio Rangel Gil',4),(15,5,'Paola Montiel Cano',5),(16,6,'Raúl Benítez Soto',6),(17,7,'Sofía Ochoa Lara',7),(18,8,'Tomás Valdez Ríos',8),(19,9,'Ulises Carmona Vega',9),(20,10,'Valeria Prieto Salas',10);
/*!40000 ALTER TABLE `Instructor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Instructor_Disciplina`
--

DROP TABLE IF EXISTS `Instructor_Disciplina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Instructor_Disciplina` (
  `id_instructor` int NOT NULL,
  `id_disciplina` int NOT NULL,
  PRIMARY KEY (`id_instructor`,`id_disciplina`),
  KEY `fk_insdis_disciplina` (`id_disciplina`),
  CONSTRAINT `fk_insdis_disciplina` FOREIGN KEY (`id_disciplina`) REFERENCES `Disciplina` (`id_disciplina`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_insdis_instructor` FOREIGN KEY (`id_instructor`) REFERENCES `Instructor` (`id_instructor`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Instructor_Disciplina`
--

LOCK TABLES `Instructor_Disciplina` WRITE;
/*!40000 ALTER TABLE `Instructor_Disciplina` DISABLE KEYS */;
INSERT INTO `Instructor_Disciplina` VALUES (1,1),(2,2),(3,3),(4,4),(5,5),(6,6),(7,7),(8,8),(9,9),(10,10),(11,11),(12,12),(13,13),(14,14),(15,15),(16,16),(17,17),(18,18),(19,19),(20,20);
/*!40000 ALTER TABLE `Instructor_Disciplina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Maquina`
--

DROP TABLE IF EXISTS `Maquina`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Maquina` (
  `id_sucursal` int NOT NULL,
  `num_inventario` int NOT NULL,
  `tipo` varchar(60) NOT NULL,
  `marca` varchar(60) NOT NULL,
  `fecha_adquisicion` date NOT NULL,
  `estado` enum('operativo','mantenimiento','fuera') NOT NULL DEFAULT 'operativo',
  `fecha_ultimo_mantenimiento` date DEFAULT NULL,
  PRIMARY KEY (`id_sucursal`,`num_inventario`),
  CONSTRAINT `fk_maquina_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Maquina`
--

LOCK TABLES `Maquina` WRITE;
/*!40000 ALTER TABLE `Maquina` DISABLE KEYS */;
INSERT INTO `Maquina` VALUES (1,12,'Caminadora','Life Fitness','2022-02-10','operativo','2026-10-18'),(1,13,'Bicicleta fija','Schwinn','2023-03-10','mantenimiento','2026-08-29'),(1,14,'Elíptica','Precor','2024-04-10','operativo','2026-07-25'),(1,15,'Remo','Concept2','2025-05-10','fuera','2026-05-16'),(2,12,'Prensa de piernas','Hammer Strength','2021-06-10','operativo','2026-10-03'),(2,21,'Banco plano','Rogue','2022-07-10','operativo',NULL),(2,22,'Multiestación','Technogym','2023-08-10','mantenimiento','2026-11-17'),(3,38,'Escaladora','StairMaster','2024-09-10','operativo','2026-09-01'),(4,39,'Rack de sentadillas','Rogue','2025-10-10','fuera','2026-07-05'),(5,40,'Polea alta','Matrix','2021-11-10','operativo','2026-11-12'),(6,41,'Caminadora','Life Fitness','2022-12-10','operativo','2026-10-18'),(7,42,'Bicicleta fija','Schwinn','2023-01-10','mantenimiento','2026-08-29'),(8,43,'Elíptica','Precor','2024-02-10','operativo','2026-07-25'),(9,44,'Remo','Concept2','2025-03-10','fuera','2026-05-16'),(10,45,'Prensa de piernas','Hammer Strength','2021-04-10','operativo','2026-10-03'),(11,46,'Banco plano','Rogue','2022-05-10','operativo','2025-10-28'),(12,47,'Multiestación','Technogym','2023-06-10','mantenimiento',NULL),(13,48,'Escaladora','StairMaster','2024-07-10','operativo','2026-09-01'),(14,49,'Rack de sentadillas','Rogue','2025-08-10','fuera','2026-07-05'),(15,50,'Polea alta','Matrix','2021-09-10','operativo','2026-11-12');
/*!40000 ALTER TABLE `Maquina` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Membresia`
--

DROP TABLE IF EXISTS `Membresia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Membresia` (
  `id_membresia` int NOT NULL AUTO_INCREMENT,
  `id_socio` int NOT NULL,
  `id_catalogoPlanes` int NOT NULL,
  `fecha_inicio` date NOT NULL,
  `fecha_vencimiento` date NOT NULL,
  `estado` enum('activa','vencida','congelada','cancelada') NOT NULL DEFAULT 'activa',
  PRIMARY KEY (`id_membresia`),
  KEY `fk_membresia_socio` (`id_socio`),
  KEY `fk_membresia_catalogo` (`id_catalogoPlanes`),
  CONSTRAINT `fk_membresia_catalogo` FOREIGN KEY (`id_catalogoPlanes`) REFERENCES `Catalogo_Planes` (`id_catalogoPlanes`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_membresia_socio` FOREIGN KEY (`id_socio`) REFERENCES `Socio` (`id_socio`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `ck_membresia_fechas` CHECK ((`fecha_vencimiento` >= `fecha_inicio`))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Membresia`
--

LOCK TABLES `Membresia` WRITE;
/*!40000 ALTER TABLE `Membresia` DISABLE KEYS */;
INSERT INTO `Membresia` VALUES (1,1,1,'2026-11-22','2026-12-22','activa'),(2,2,2,'2026-10-23','2027-01-21','activa'),(3,3,3,'2026-08-24','2027-08-24','activa'),(4,4,1,'2026-09-23','2026-10-23','vencida'),(5,5,5,'2026-11-27','2026-12-27','activa'),(6,6,6,'2026-05-16','2026-06-15','vencida'),(7,7,1,'2026-11-17','2026-12-17','activa'),(8,8,2,'2026-08-04','2026-11-02','vencida'),(9,9,4,'2026-11-12','2027-05-11','congelada'),(10,10,1,'2026-10-18','2026-11-17','vencida'),(11,11,3,'2026-11-02','2027-11-02','activa'),(12,12,6,'2026-11-07','2026-12-07','activa'),(13,13,1,'2026-09-03','2026-10-03','vencida'),(14,14,5,'2026-11-24','2026-12-24','cancelada'),(15,15,2,'2026-10-03','2027-01-01','activa'),(16,16,1,'2026-10-28','2026-11-27','vencida'),(17,17,19,'2026-11-20','2027-01-19','activa'),(18,18,7,'2026-07-05','2026-10-03','vencida'),(19,19,1,'2026-11-29','2026-12-29','activa'),(20,20,10,'2026-10-13','2026-11-12','vencida');
/*!40000 ALTER TABLE `Membresia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Pago`
--

DROP TABLE IF EXISTS `Pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Pago` (
  `id_pago` int NOT NULL AUTO_INCREMENT,
  `id_socio` int NOT NULL,
  `id_membresia` int NOT NULL,
  `id_empresa` int NOT NULL,
  `fecha_pago` date NOT NULL,
  `monto` decimal(10,2) NOT NULL,
  `metodo_pago` varchar(40) NOT NULL,
  `periodo_cubierto` varchar(60) NOT NULL,
  PRIMARY KEY (`id_pago`),
  KEY `fk_pago_socio` (`id_socio`),
  KEY `fk_pago_membresia` (`id_membresia`),
  KEY `fk_pago_empresa` (`id_empresa`),
  CONSTRAINT `fk_pago_empresa` FOREIGN KEY (`id_empresa`) REFERENCES `Empresa` (`id_empresa`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_pago_membresia` FOREIGN KEY (`id_membresia`) REFERENCES `Membresia` (`id_membresia`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_pago_socio` FOREIGN KEY (`id_socio`) REFERENCES `Socio` (`id_socio`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `ck_pago_monto` CHECK ((`monto` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Pago`
--

LOCK TABLES `Pago` WRITE;
/*!40000 ALTER TABLE `Pago` DISABLE KEYS */;
INSERT INTO `Pago` VALUES (1,1,1,1,'2026-11-22',499.00,'Tarjeta de débito','2026-11-22 a 2026-12-22'),(2,2,2,1,'2026-10-23',1499.00,'Tarjeta de crédito','2026-10-23 a 2027-01-21'),(3,3,3,1,'2026-08-24',4999.00,'Transferencia','2026-08-24 a 2027-08-24'),(4,4,4,1,'2026-09-23',499.00,'Efectivo','2026-09-23 a 2026-10-23'),(5,5,5,1,'2026-11-27',399.00,'Tarjeta de débito','2026-11-27 a 2026-12-27'),(6,6,6,1,'2026-05-16',699.00,'Tarjeta de crédito','2026-05-16 a 2026-06-15'),(7,7,7,1,'2026-11-17',499.00,'Transferencia','2026-11-17 a 2026-12-17'),(8,8,8,1,'2026-08-04',1499.00,'Efectivo','2026-08-04 a 2026-11-02'),(9,9,9,1,'2026-11-12',2699.00,'Tarjeta de débito','2026-11-12 a 2027-05-11'),(10,10,10,1,'2026-10-18',499.00,'Tarjeta de crédito','2026-10-18 a 2026-11-17'),(11,11,11,1,'2026-11-02',4999.00,'Transferencia','2026-11-02 a 2027-11-02'),(12,12,12,1,'2026-11-07',699.00,'Efectivo','2026-11-07 a 2026-12-07'),(13,13,13,1,'2026-09-03',499.00,'Tarjeta de débito','2026-09-03 a 2026-10-03'),(14,14,14,1,'2026-11-24',399.00,'Tarjeta de crédito','2026-11-24 a 2026-12-24'),(15,15,15,1,'2026-10-03',1499.00,'Transferencia','2026-10-03 a 2027-01-01'),(16,16,16,1,'2026-10-28',499.00,'Efectivo','2026-10-28 a 2026-11-27'),(17,17,17,1,'2026-11-20',949.00,'Tarjeta de débito','2026-11-20 a 2027-01-19'),(18,18,18,1,'2026-07-05',1299.00,'Tarjeta de crédito','2026-07-05 a 2026-10-03'),(19,19,19,1,'2026-11-29',499.00,'Transferencia','2026-11-29 a 2026-12-29'),(20,20,20,1,'2026-10-13',899.00,'Efectivo','2026-10-13 a 2026-11-12');
/*!40000 ALTER TABLE `Pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Plan_Beneficio`
--

DROP TABLE IF EXISTS `Plan_Beneficio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Plan_Beneficio` (
  `id_catalogoPlanes` int NOT NULL,
  `id_beneficio` int NOT NULL,
  PRIMARY KEY (`id_catalogoPlanes`,`id_beneficio`),
  KEY `fk_planben_beneficio` (`id_beneficio`),
  CONSTRAINT `fk_planben_beneficio` FOREIGN KEY (`id_beneficio`) REFERENCES `Beneficio` (`id_beneficio`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_planben_catalogo` FOREIGN KEY (`id_catalogoPlanes`) REFERENCES `Catalogo_Planes` (`id_catalogoPlanes`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Plan_Beneficio`
--

LOCK TABLES `Plan_Beneficio` WRITE;
/*!40000 ALTER TABLE `Plan_Beneficio` DISABLE KEYS */;
INSERT INTO `Plan_Beneficio` VALUES (2,1),(3,1),(6,1),(17,1),(2,2),(3,2),(2,3),(6,3),(3,4),(1,5),(2,5),(3,6),(9,9),(8,10),(8,11),(1,12),(18,12),(8,16),(5,17),(3,19);
/*!40000 ALTER TABLE `Plan_Beneficio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Sesion`
--

DROP TABLE IF EXISTS `Sesion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Sesion` (
  `id_sesion` int NOT NULL AUTO_INCREMENT,
  `id_clase` int NOT NULL,
  `fecha_sesion` date NOT NULL,
  PRIMARY KEY (`id_sesion`),
  KEY `fk_sesion_clase` (`id_clase`),
  CONSTRAINT `fk_sesion_clase` FOREIGN KEY (`id_clase`) REFERENCES `Clase` (`id_clase`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Sesion`
--

LOCK TABLES `Sesion` WRITE;
/*!40000 ALTER TABLE `Sesion` DISABLE KEYS */;
INSERT INTO `Sesion` VALUES (1,1,'2026-11-16'),(2,2,'2026-11-10'),(3,3,'2026-11-25'),(4,4,'2026-11-12'),(5,5,'2026-11-06'),(6,6,'2026-11-21'),(7,7,'2026-11-16'),(8,8,'2026-11-10'),(9,9,'2026-11-25'),(10,10,'2026-11-12'),(11,11,'2026-11-06'),(12,12,'2026-11-21'),(13,13,'2026-11-16'),(14,14,'2026-11-10'),(15,15,'2026-11-25'),(16,16,'2026-11-12'),(17,17,'2026-11-06'),(18,18,'2026-11-21'),(19,19,'2026-11-16'),(20,20,'2026-11-10');
/*!40000 ALTER TABLE `Sesion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Socio`
--

DROP TABLE IF EXISTS `Socio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Socio` (
  `id_socio` int NOT NULL AUTO_INCREMENT,
  `nombre_completo` varchar(120) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `calle` varchar(100) NOT NULL,
  `colonia` varchar(80) NOT NULL,
  `ciudad` varchar(80) NOT NULL,
  `codigo_postal` varchar(10) NOT NULL,
  `correo_electronico` varchar(120) NOT NULL,
  PRIMARY KEY (`id_socio`),
  UNIQUE KEY `uq_socio_correo` (`correo_electronico`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Socio`
--

LOCK TABLES `Socio` WRITE;
/*!40000 ALTER TABLE `Socio` DISABLE KEYS */;
INSERT INTO `Socio` VALUES (1,'Ana Karen López Díaz','1976-02-02','Calle Roble 7','Las Ánimas','Ciudad de México','06700','analope1@correo.com'),(2,'Bruno Martínez Rivera','1977-03-03','Calle Cedro 14','Rafael Lucio','Guadalajara','44160','brunomart2@correo.com'),(3,'Carla Jiménez Soto','1978-04-04','Calle Encino 21','Del Maestro','Monterrey','64000','carlajime3@correo.com'),(4,'David Romero Cruz','1979-05-05','Calle Olmo 28','Reforma','Puebla','72160','davidrome4@correo.com'),(5,'Estefanía Ruiz Luna','1980-06-06','Calle Pino 35','Centro','Mérida','97070','estefaniaruiz5@correo.com'),(6,'Francisco Torres Gil','1981-07-07','Calle Roble 42','Las Ánimas','Querétaro','76000','franciscotorr6@correo.com'),(7,'Guadalupe Sánchez Mora','1982-08-08','Calle Cedro 49','Rafael Lucio','Xalapa','91000','guadalupesanc7@correo.com'),(8,'Hugo Ramírez León','1983-09-09','Calle Encino 56','Del Maestro','Oaxaca de Juárez','68050','hugorami8@correo.com'),(9,'Itzel Domínguez Paz','1984-10-10','Calle Olmo 63','Reforma','Morelia','58260','itzeldomi9@correo.com'),(10,'Javier Castillo Ruiz','1985-11-11','Calle Pino 70','Centro','Toluca','50000','javiercast10@correo.com'),(11,'Karla Morales Vega','1986-12-12','Calle Roble 77','Las Ánimas','Ciudad de México','06700','karlamora11@correo.com'),(12,'Luis Ángel Hernández Ríos','1987-01-13','Calle Cedro 84','Rafael Lucio','Guadalajara','44160','luishern12@correo.com'),(13,'Mariana Ortiz Lara','1988-02-14','Calle Encino 91','Del Maestro','Monterrey','64000','marianaorti13@correo.com'),(14,'Néstor Flores Cano','1989-03-15','Calle Olmo 98','Reforma','Puebla','72160','nestorflor14@correo.com'),(15,'Olga Medina Peña','1990-04-16','Calle Pino 105','Centro','Mérida','97070','olgamedi15@correo.com'),(16,'Pedro Aguilar Sosa','1991-05-17','Calle Roble 112','Las Ánimas','Querétaro','76000','pedroagui16@correo.com'),(17,'Quetzalli Reyes Mena','1992-06-18','Calle Cedro 119','Rafael Lucio','Xalapa','91000','quetzallireye17@correo.com'),(18,'Rodrigo Santos Ibarra','1993-07-19','Calle Encino 126','Del Maestro','Oaxaca de Juárez','68050','rodrigosant18@correo.com'),(19,'Sandra Vargas Ochoa','1994-08-20','Calle Olmo 133','Reforma','Morelia','58260','sandravarg19@correo.com'),(20,'Tadeo Navarro Salas','1995-09-21','Calle Pino 140','Centro','Toluca','50000','tadeonava20@correo.com');
/*!40000 ALTER TABLE `Socio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Sucursal_Catalogo`
--

DROP TABLE IF EXISTS `Sucursal_Catalogo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Sucursal_Catalogo` (
  `id_sucursal` int NOT NULL,
  `id_catalogoPlanes` int NOT NULL,
  PRIMARY KEY (`id_sucursal`,`id_catalogoPlanes`),
  KEY `fk_succat_catalogo` (`id_catalogoPlanes`),
  CONSTRAINT `fk_succat_catalogo` FOREIGN KEY (`id_catalogoPlanes`) REFERENCES `Catalogo_Planes` (`id_catalogoPlanes`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_succat_sucursal` FOREIGN KEY (`id_sucursal`) REFERENCES `Sucursales` (`id_sucursal`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Sucursal_Catalogo`
--

LOCK TABLES `Sucursal_Catalogo` WRITE;
/*!40000 ALTER TABLE `Sucursal_Catalogo` DISABLE KEYS */;
INSERT INTO `Sucursal_Catalogo` VALUES (1,1),(2,1),(3,1),(4,1),(5,1),(6,1),(7,1),(8,1),(9,1),(11,1),(1,2),(2,2),(10,2),(1,3),(2,3),(5,3),(12,3),(4,5),(3,6),(1,8);
/*!40000 ALTER TABLE `Sucursal_Catalogo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Sucursales`
--

DROP TABLE IF EXISTS `Sucursales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Sucursales` (
  `id_sucursal` int NOT NULL AUTO_INCREMENT,
  `id_empresa` int NOT NULL,
  `calle` varchar(100) NOT NULL,
  `colonia` varchar(80) NOT NULL,
  `ciudad` varchar(80) NOT NULL,
  `codigo_postal` varchar(10) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `horario_atencion` varchar(100) NOT NULL,
  PRIMARY KEY (`id_sucursal`),
  KEY `fk_sucursales_empresa` (`id_empresa`),
  CONSTRAINT `fk_sucursales_empresa` FOREIGN KEY (`id_empresa`) REFERENCES `Empresa` (`id_empresa`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Sucursales`
--

LOCK TABLES `Sucursales` WRITE;
/*!40000 ALTER TABLE `Sucursales` DISABLE KEYS */;
INSERT INTO `Sucursales` VALUES (1,1,'Av. Álvaro Obregón 120','Roma Norte','Ciudad de México','06700','5581235678','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(2,1,'Av. Chapultepec 845','Americana','Guadalajara','44160','3381236789','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(3,1,'Av. Constitución 3500','Centro','Monterrey','64000','8181237900','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(4,1,'Av. Juárez 2915','La Paz','Puebla','72160','2221239011','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(5,1,'Calle 60 No. 210','García Ginerés','Mérida','97070','9991240122','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(6,1,'Av. Corregidora 102','Centro Histórico','Querétaro','76000','4421241233','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(7,1,'Av. Ávila Camacho 88','Centro','Xalapa','91000','2281242344','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(8,1,'Av. Independencia 615','Reforma','Oaxaca de Juárez','68050','9511243455','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(9,1,'Av. Madero Poniente 702','Chapultepec Norte','Morelia','58260','4431244566','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(10,1,'Paseo Tollocan 410','Centro','Toluca','50000','7221245677','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(11,1,'Av. Venustiano Carranza 1033','Tequisquiapan','San Luis Potosí','78250','4441246788','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(12,1,'Av. Madero 150','Centro','Aguascalientes','20000','4491247899','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(13,2,'Blvd. Kino 309','Centro Norte','Hermosillo','83000','6621249010','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(14,3,'Av. Universidad 2300','San Felipe','Chihuahua','31000','6141250121','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(15,4,'Blvd. V. Carranza 4120','República','Saltillo','25000','8441251232','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(16,5,'Blvd. Francisco I. Madero 120','Centro','Culiacán','80000','6671252343','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(17,6,'Paseo Tabasco 1203','Tabasco 2000','Villahermosa','86035','9931253454','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(18,7,'Av. Central Poniente 777','Moctezuma','Tuxtla Gutiérrez','29000','9611254565','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(19,8,'Av. Hidalgo 501','Centro','Zacatecas','98000','4921255676','Lun-Vie 06:00-22:00, Sáb 07:00-15:00'),(20,9,'Calz. Independencia 1998','Centro Cívico','Mexicali','21000','6861256787','Lun-Vie 06:00-22:00, Sáb 07:00-15:00');
/*!40000 ALTER TABLE `Sucursales` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-02 19:15:31
