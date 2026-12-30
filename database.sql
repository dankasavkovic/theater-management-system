/*
SQLyog Community v13.3.1 (64 bit)
MySQL - 10.4.32-MariaDB : Database - seminarski
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`seminarski` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `seminarski`;

/*Table structure for table `donacija` */

DROP TABLE IF EXISTS `donacija`;

CREATE TABLE `donacija` (
  `idRadnika` bigint(20) NOT NULL,
  `idSponzora` bigint(20) NOT NULL,
  `iznos` bigint(20) NOT NULL,
  `datum` date NOT NULL,
  PRIMARY KEY (`idRadnika`,`idSponzora`),
  KEY `idSponzora` (`idSponzora`),
  CONSTRAINT `donacija_ibfk_1` FOREIGN KEY (`idRadnika`) REFERENCES `radnikpozorista` (`idRadnika`) ON DELETE CASCADE,
  CONSTRAINT `donacija_ibfk_2` FOREIGN KEY (`idSponzora`) REFERENCES `sponzor` (`idSponzora`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `donacija` */

insert  into `donacija`(`idRadnika`,`idSponzora`,`iznos`,`datum`) values 
(5,1,2000000,'2026-07-26'),
(10,6,100000,'2026-08-18');

/*Table structure for table `gledalac` */

DROP TABLE IF EXISTS `gledalac`;

CREATE TABLE `gledalac` (
  `idGledaoca` bigint(20) NOT NULL AUTO_INCREMENT,
  `ime` varchar(30) NOT NULL,
  `prezime` varchar(30) NOT NULL,
  `telefon` varchar(30) NOT NULL,
  `idMesta` bigint(20) NOT NULL,
  PRIMARY KEY (`idGledaoca`),
  KEY `idMesta` (`idMesta`),
  CONSTRAINT `idMesta` FOREIGN KEY (`idMesta`) REFERENCES `mesto` (`idMesta`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `gledalac` */

insert  into `gledalac`(`idGledaoca`,`ime`,`prezime`,`telefon`,`idMesta`) values 
(1,'Petar','Petrovic','011121121',1),
(3,'Milica','Nikic','022123123',2),
(4,'Tara','Jankovic','032647838',3),
(5,'Nikola','Radic','033939488',2);

/*Table structure for table `mesto` */

DROP TABLE IF EXISTS `mesto`;

CREATE TABLE `mesto` (
  `idMesta` bigint(20) NOT NULL AUTO_INCREMENT,
  `brojMesta` bigint(20) NOT NULL,
  `tipMesta` bigint(20) NOT NULL,
  PRIMARY KEY (`idMesta`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `mesto` */

insert  into `mesto`(`idMesta`,`brojMesta`,`tipMesta`) values 
(1,1,0),
(2,2,0),
(3,3,0);

/*Table structure for table `predstava` */

DROP TABLE IF EXISTS `predstava`;

CREATE TABLE `predstava` (
  `idPredstave` bigint(20) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(30) NOT NULL,
  `zanr` varchar(30) NOT NULL,
  `trajanje` bigint(20) NOT NULL,
  `cenaKarte` bigint(20) NOT NULL,
  PRIMARY KEY (`idPredstave`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `predstava` */

insert  into `predstava`(`idPredstave`,`naziv`,`zanr`,`trajanje`,`cenaKarte`) values 
(1,'Balkan ekspres','komedija',135,1000),
(2,'Cigani lete u nebo','mjuzikl',150,1500),
(3,'Zona Zamfirova','mjuzikl',175,1200);

/*Table structure for table `racun` */

DROP TABLE IF EXISTS `racun`;

CREATE TABLE `racun` (
  `idRacuna` bigint(20) NOT NULL AUTO_INCREMENT,
  `datum` date NOT NULL,
  `ukupanIznos` bigint(20) NOT NULL,
  `idRadnika` bigint(20) NOT NULL,
  `idGledaoca` bigint(20) NOT NULL,
  PRIMARY KEY (`idRacuna`),
  KEY `idGledaoca` (`idGledaoca`),
  KEY `racun_ibfk_1` (`idRadnika`),
  CONSTRAINT `racun_ibfk_1` FOREIGN KEY (`idRadnika`) REFERENCES `radnikpozorista` (`idRadnika`) ON DELETE CASCADE,
  CONSTRAINT `racun_ibfk_2` FOREIGN KEY (`idGledaoca`) REFERENCES `gledalac` (`idGledaoca`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `racun` */

insert  into `racun`(`idRacuna`,`datum`,`ukupanIznos`,`idRadnika`,`idGledaoca`) values 
(14,'2026-08-28',1000,5,1),
(15,'2026-08-28',4500,5,4),
(16,'2026-08-23',5400,10,3),
(17,'2026-08-12',1500,10,4),
(18,'2026-08-28',2200,10,5),
(19,'2026-08-25',3000,10,4),
(20,'2026-08-31',4000,10,3),
(21,'2026-08-03',3000,7,5);

/*Table structure for table `radnikpozorista` */

DROP TABLE IF EXISTS `radnikpozorista`;

CREATE TABLE `radnikpozorista` (
  `idRadnika` bigint(20) NOT NULL AUTO_INCREMENT,
  `ime` varchar(15) NOT NULL,
  `prezime` varchar(15) NOT NULL,
  `korisnickoIme` varchar(30) NOT NULL,
  `lozinka` varchar(15) NOT NULL,
  PRIMARY KEY (`idRadnika`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `radnikpozorista` */

insert  into `radnikpozorista`(`idRadnika`,`ime`,`prezime`,`korisnickoIme`,`lozinka`) values 
(5,'Milica','Maric','mm@gmail.com','milica'),
(6,'Nemanja','Nenadovic','nn@gmail.com','nemanja'),
(7,'Jelena','Mitrovic','jm@gmail.com','jelena'),
(10,'Danka','Savkovic','ds@gmail.com','danka'),
(13,'Nikolina','Maric','nm@gmail.com','nikolina');

/*Table structure for table `sponzor` */

DROP TABLE IF EXISTS `sponzor`;

CREATE TABLE `sponzor` (
  `idSponzora` bigint(20) NOT NULL AUTO_INCREMENT,
  `naziv` varchar(30) NOT NULL,
  `tip` varchar(30) NOT NULL,
  `kontaktTelefon` varchar(30) NOT NULL,
  PRIMARY KEY (`idSponzora`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `sponzor` */

insert  into `sponzor`(`idSponzora`,`naziv`,`tip`,`kontaktTelefon`) values 
(1,'Erste Banka','zlatni','060123123'),
(2,'Knjaz Milos','srebreni','067123123'),
(3,'Mona','zlatni','065123123'),
(4,'OTP banka','generalni','011011101'),
(5,'FON','generalni','011010873'),
(6,'Coca Cola','srebreni','011829983'),
(7,'Coca Cola','generalni',''),
(8,'Nelt','zlatni','011352871'),
(9,'HalkBank','srebreni','0800100111');

/*Table structure for table `stavkaracuna` */

DROP TABLE IF EXISTS `stavkaracuna`;

CREATE TABLE `stavkaracuna` (
  `idRacuna` bigint(20) NOT NULL,
  `rbStavke` bigint(20) NOT NULL,
  `osnovnaCena` bigint(20) NOT NULL,
  `kolicina` bigint(20) NOT NULL,
  `iznos` bigint(20) NOT NULL,
  `idPredstave` bigint(20) NOT NULL,
  PRIMARY KEY (`idRacuna`,`rbStavke`),
  KEY `idPredstave` (`idPredstave`),
  CONSTRAINT `fk_stavkaracuna_racun` FOREIGN KEY (`idRacuna`) REFERENCES `racun` (`idRacuna`) ON DELETE CASCADE,
  CONSTRAINT `stavkaracuna_ibfk_1` FOREIGN KEY (`idPredstave`) REFERENCES `predstava` (`idPredstave`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stavkaracuna` */

insert  into `stavkaracuna`(`idRacuna`,`rbStavke`,`osnovnaCena`,`kolicina`,`iznos`,`idPredstave`) values 
(14,1,1000,1,1000,1),
(15,1,1500,2,3000,2),
(15,2,1500,1,1500,2),
(16,1,1000,3,3000,1),
(16,2,1200,2,2400,3),
(17,1,1500,1,1500,2),
(18,1,1200,1,1200,3),
(18,2,1000,1,1000,1),
(19,1,1500,2,3000,2),
(20,1,1000,1,1000,1),
(20,2,1500,2,3000,2),
(21,1,1500,2,3000,2);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
