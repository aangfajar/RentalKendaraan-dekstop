/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - rentalkendaraan
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`rentalkendaraan` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `rentalkendaraan`;

/*Table structure for table `admin` */

DROP TABLE IF EXISTS `admin`;

CREATE TABLE `admin` (
  `id_admin` int(11) NOT NULL AUTO_INCREMENT,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`id_admin`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `admin` */

insert  into `admin`(`id_admin`,`email`,`password`) values 
(1,'aangfajar','admin');

/*Table structure for table `customer` */

DROP TABLE IF EXISTS `customer`;

CREATE TABLE `customer` (
  `id_customer` int(11) NOT NULL AUTO_INCREMENT,
  `nama` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `nomor_telp` varchar(15) NOT NULL,
  `password` varchar(255) NOT NULL,
  `total_sewa` int(11) DEFAULT 0,
  PRIMARY KEY (`id_customer`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `customer` */

insert  into `customer`(`id_customer`,`nama`,`email`,`nomor_telp`,`password`,`total_sewa`) values 
(1,'aanggantengsih','aangfajar4@gmail.com','085850274328','aangfajar',1),
(2,'aby','aby','085384728478','aby',0),
(3,'aangfajargantengbanget','aangfajar','08582637348','aangfajar',1);

/*Table structure for table `kendaraan` */

DROP TABLE IF EXISTS `kendaraan`;

CREATE TABLE `kendaraan` (
  `id_kendaraan` int(11) NOT NULL AUTO_INCREMENT,
  `nomor_plat` varchar(15) NOT NULL,
  `merk` varchar(50) NOT NULL,
  `model` varchar(50) NOT NULL,
  `tahun` int(11) NOT NULL,
  `harga_per_hari` decimal(10,2) NOT NULL,
  `status` enum('Tersedia','Tersewa') DEFAULT 'Tersedia',
  PRIMARY KEY (`id_kendaraan`),
  UNIQUE KEY `nomor_plat` (`nomor_plat`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `kendaraan` */

insert  into `kendaraan`(`id_kendaraan`,`nomor_plat`,`merk`,`model`,`tahun`,`harga_per_hari`,`status`) values 
(1,'K001','Toyota','Supra',2020,400000.00,'Tersewa'),
(2,'K002','Honda','Mobilio',2023,200000.00,'Tersedia'),
(3,'K003','Toyota','Avanza',2019,300000.00,'Tersewa'),
(4,'K004','	Suzuki','	Ertiga Hybrid',2018,500000.00,'Tersedia'),
(5,'K005','	Mitsubishi','	Xpander Cross',2019,600000.00,'Tersedia'),
(6,'K006','	Hyundai','	Stargazer Prime',2022,200000.00,'Tersedia'),
(7,'K007','	Nissan','	Serena Highway Star',2021,500000.00,'Tersedia'),
(8,'K008','Toyota','Supra',2020,400000.00,'Tersedia'),
(9,'K009','Honda','Mobilio',2023,200000.00,'Tersedia'),
(10,'K010','Toyota','Avanza',2019,300000.00,'Tersedia'),
(11,'K011','Daihatsu','	Terios R',2020,400000.00,'Tersedia'),
(12,'K012','	Mazda','	CX-5 Kuro Edition',2024,500000.00,'Tersedia'),
(13,'K013','	Subaru','	Outback Wilderness',2023,800000.00,'Tersedia'),
(14,'K014','	Lexus','	RX 500h F SPORT',2022,700000.00,'Tersedia'),
(15,'K015','	Tesla','	Model Y Long Range',2024,900000.00,'Tersedia'),
(16,'K016','Toyota','Inova reborn',2023,800000.00,'Tersedia');

/*Table structure for table `pembayaran` */

DROP TABLE IF EXISTS `pembayaran`;

CREATE TABLE `pembayaran` (
  `id_pembayaran` int(11) NOT NULL AUTO_INCREMENT,
  `id_penyewaan` int(11) DEFAULT NULL,
  `total_harga` int(11) NOT NULL,
  `jumlah_bayar` int(11) NOT NULL,
  `metode_pembayaran` enum('BCA','BRI','BNI') NOT NULL DEFAULT 'BCA',
  PRIMARY KEY (`id_pembayaran`),
  KEY `id_penyewaan` (`id_penyewaan`),
  CONSTRAINT `pembayaran_ibfk_1` FOREIGN KEY (`id_penyewaan`) REFERENCES `penyewaan` (`id_penyewaan`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pembayaran` */

insert  into `pembayaran`(`id_pembayaran`,`id_penyewaan`,`total_harga`,`jumlah_bayar`,`metode_pembayaran`) values 
(1,2,500000,500000,'BCA'),
(2,3,600000,600000,'BCA'),
(3,7,600000,600000,'BCA'),
(5,6,1200000,1200000,'BCA');

/*Table structure for table `penyewaan` */

DROP TABLE IF EXISTS `penyewaan`;

CREATE TABLE `penyewaan` (
  `id_penyewaan` int(11) NOT NULL AUTO_INCREMENT,
  `id_customer` int(11) NOT NULL,
  `id_kendaraan` int(11) NOT NULL,
  `tanggal_sewa` date NOT NULL,
  `tanggal_kembali` date NOT NULL,
  `paket` enum('Dengan Sopir','Tanpa Sopir') NOT NULL DEFAULT 'Tanpa Sopir',
  `total_harga` int(11) NOT NULL,
  `filter` enum('1','0') NOT NULL DEFAULT '0',
  PRIMARY KEY (`id_penyewaan`),
  KEY `id_customer` (`id_customer`),
  KEY `id_kendaraan` (`id_kendaraan`),
  CONSTRAINT `penyewaan_ibfk_1` FOREIGN KEY (`id_customer`) REFERENCES `customer` (`id_customer`),
  CONSTRAINT `penyewaan_ibfk_2` FOREIGN KEY (`id_kendaraan`) REFERENCES `kendaraan` (`id_kendaraan`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `penyewaan` */

insert  into `penyewaan`(`id_penyewaan`,`id_customer`,`id_kendaraan`,`tanggal_sewa`,`tanggal_kembali`,`paket`,`total_harga`,`filter`) values 
(1,1,1,'2025-01-14','2025-01-15','Dengan Sopir',500000,'1'),
(2,2,1,'2025-01-14','2025-01-15','Dengan Sopir',500000,'1'),
(3,1,2,'2025-01-14','2025-01-16','Dengan Sopir',600000,'0'),
(5,1,2,'2025-01-14','2025-01-17','Dengan Sopir',1500000,'1'),
(6,1,3,'2025-01-14','2025-01-17','Dengan Sopir',1200000,'1'),
(7,3,2,'2025-01-14','2025-01-16','Dengan Sopir',600000,'0'),
(8,1,2,'2025-01-16','2025-01-18','Dengan Sopir',600000,'1');

/*Table structure for table `pesanananda` */

DROP TABLE IF EXISTS `pesanananda`;

CREATE TABLE `pesanananda` (
  `id_pesanan` int(11) NOT NULL AUTO_INCREMENT,
  `id_penyewaan` int(11) NOT NULL,
  `nomor_plat` varchar(15) NOT NULL,
  `model` varchar(50) NOT NULL,
  `tanggal_sewa` date NOT NULL,
  `tanggal_kembali` date NOT NULL,
  `status_sewa` enum('On Road','Selesai','Belum Bayar') NOT NULL DEFAULT 'Belum Bayar',
  PRIMARY KEY (`id_pesanan`),
  KEY `id_penyewaan` (`id_penyewaan`),
  CONSTRAINT `pesanananda_ibfk_2` FOREIGN KEY (`id_penyewaan`) REFERENCES `penyewaan` (`id_penyewaan`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pesanananda` */

insert  into `pesanananda`(`id_pesanan`,`id_penyewaan`,`nomor_plat`,`model`,`tanggal_sewa`,`tanggal_kembali`,`status_sewa`) values 
(2,2,'K001','Supra','2025-01-14','2025-01-15','On Road'),
(3,3,'K002','Mobilio','2025-01-14','2025-01-16','Selesai'),
(6,6,'K003','Avanza','2025-01-14','2025-01-17','On Road'),
(7,7,'K002','Mobilio','2025-01-14','2025-01-16','Selesai'),
(8,8,'K002','Mobilio','2025-01-16','2025-01-18','Belum Bayar');

/*Table structure for table `riwayatpesanan` */

DROP TABLE IF EXISTS `riwayatpesanan`;

CREATE TABLE `riwayatpesanan` (
  `id_riwayat` int(11) NOT NULL AUTO_INCREMENT,
  `id_penyewaan` int(11) DEFAULT NULL,
  `id_pembayaran` int(11) DEFAULT NULL,
  `nomor_plat` varchar(10) DEFAULT NULL,
  `model` varchar(50) DEFAULT NULL,
  `tanggal_sewa` date DEFAULT NULL,
  `tanggal_kembali` date DEFAULT NULL,
  `total_harga` int(11) DEFAULT NULL,
  `paket` varchar(50) DEFAULT NULL,
  `metode_pembayaran` enum('BCA','BRI','BNI') DEFAULT NULL,
  PRIMARY KEY (`id_riwayat`),
  KEY `id_penyewaan` (`id_penyewaan`),
  KEY `id_pembayaran` (`id_pembayaran`),
  CONSTRAINT `riwayatpesanan_ibfk_2` FOREIGN KEY (`id_penyewaan`) REFERENCES `penyewaan` (`id_penyewaan`),
  CONSTRAINT `riwayatpesanan_ibfk_3` FOREIGN KEY (`id_pembayaran`) REFERENCES `pembayaran` (`id_pembayaran`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `riwayatpesanan` */

insert  into `riwayatpesanan`(`id_riwayat`,`id_penyewaan`,`id_pembayaran`,`nomor_plat`,`model`,`tanggal_sewa`,`tanggal_kembali`,`total_harga`,`paket`,`metode_pembayaran`) values 
(1,3,2,'K002','Mobilio','2025-01-14','2025-01-16',600000,'Dengan Sopir','BCA'),
(2,7,3,'K002','Mobilio','2025-01-14','2025-01-16',600000,'Dengan Sopir','BCA');

/* Trigger structure for table `pembayaran` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_status_kendaraan_tersewa` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_status_kendaraan_tersewa` AFTER INSERT ON `pembayaran` FOR EACH ROW 
BEGIN
    UPDATE Kendaraan
    SET status = 'Tersewa'
    WHERE id_kendaraan = (
        SELECT id_kendaraan
        FROM Penyewaan
        WHERE id_penyewaan = NEW.id_penyewaan
    );
END */$$


DELIMITER ;

/* Trigger structure for table `pembayaran` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_tabel_pesanananda_after_pembayaran` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_tabel_pesanananda_after_pembayaran` AFTER INSERT ON `pembayaran` FOR EACH ROW 
BEGIN
    UPDATE PesananAnda
    SET status_sewa = 'On Road'
    WHERE id_penyewaan = NEW.id_penyewaan;
END */$$


DELIMITER ;

/* Trigger structure for table `penyewaan` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_tabel_pesanananda_after_penyewaan` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_tabel_pesanananda_after_penyewaan` AFTER INSERT ON `penyewaan` FOR EACH ROW 
BEGIN
    INSERT INTO PesananAnda (id_penyewaan, nomor_plat, model, tanggal_sewa, tanggal_kembali, status_sewa)
    SELECT 
        NEW.id_penyewaan,
        k.nomor_plat,
        k.model,
        NEW.tanggal_sewa,
        NEW.tanggal_kembali,
        'Belum Bayar'
    FROM Kendaraan k
    WHERE k.id_kendaraan = NEW.id_kendaraan;
END */$$


DELIMITER ;

/* Trigger structure for table `pesanananda` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_status_kendaraan_tersedia` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_status_kendaraan_tersedia` AFTER UPDATE ON `pesanananda` FOR EACH ROW 
BEGIN
    IF NEW.status_sewa = 'Selesai' THEN
        UPDATE Kendaraan
        SET status = 'Tersedia'
        WHERE id_kendaraan = (
            SELECT id_kendaraan
            FROM Penyewaan
            WHERE id_penyewaan = NEW.id_penyewaan
        );
    END IF;
END */$$


DELIMITER ;

/* Trigger structure for table `pesanananda` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_total_sewa_customer` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_total_sewa_customer` AFTER UPDATE ON `pesanananda` FOR EACH ROW 
BEGIN
    IF NEW.status_sewa = 'Selesai' THEN
        UPDATE Customer
        SET total_sewa = (
            SELECT COUNT(*)
            FROM PesananAnda pa
            JOIN Penyewaan p ON pa.id_penyewaan = p.id_penyewaan
            WHERE p.id_customer = (
                SELECT id_customer
                FROM Penyewaan
                WHERE id_penyewaan = NEW.id_penyewaan
            )
            AND pa.status_sewa = 'Selesai'
        )
        WHERE id_customer = (
            SELECT id_customer
            FROM Penyewaan
            WHERE id_penyewaan = NEW.id_penyewaan
        );
    END IF;
END */$$


DELIMITER ;

/* Trigger structure for table `pesanananda` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `update_tabel_riwayat` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `update_tabel_riwayat` AFTER UPDATE ON `pesanananda` FOR EACH ROW 
BEGIN
    IF NEW.status_sewa = 'Selesai' AND OLD.status_sewa != 'Selesai' THEN
        INSERT INTO RiwayatPesanan (id_penyewaan, id_pembayaran, nomor_plat, model, tanggal_sewa, tanggal_kembali, total_harga, paket, metode_pembayaran)
        SELECT 
            p.id_penyewaan,
            py.id_pembayaran,
            k.nomor_plat,
            k.model,
            p.tanggal_sewa,
            p.tanggal_kembali,
            py.total_harga,
            p.paket,
            py.metode_pembayaran
        FROM Penyewaan p
        JOIN Kendaraan k ON p.id_kendaraan = k.id_kendaraan
        JOIN Pembayaran py ON p.id_penyewaan = py.id_penyewaan
        WHERE p.id_penyewaan = NEW.id_penyewaan;
    END IF;
END */$$


DELIMITER ;

/* Procedure structure for procedure `proc_checkAdminLogin` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_checkAdminLogin` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_checkAdminLogin`(
    IN p_email VARCHAR(100),
    IN p_password VARCHAR(255)
)
BEGIN
    SELECT COUNT(*) 
    FROM vwdataadmin 
    WHERE email = p_email AND PASSWORD = p_password;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_checkCustomerLogin` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_checkCustomerLogin` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_checkCustomerLogin`(
    IN p_email VARCHAR(100),
    IN p_password VARCHAR(255)
)
BEGIN
    SELECT COUNT(*) 
    FROM vwdatacustomer 
    WHERE email = p_email AND PASSWORD = p_password;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_deleteKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_deleteKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_deleteKendaraan`(
    in p_id_kendaraan INT
    )
BEGIN
	DELETE FROM kendaraan
	WHERE id_kendaraan = p_id_kendaraan;
    END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_deletePenyewaan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_deletePenyewaan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_deletePenyewaan`(
    IN p_id_penyewaan INT
)
BEGIN
    DELETE FROM penyewaan
    WHERE id_penyewaan = p_id_penyewaan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_deletePesanan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_deletePesanan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_deletePesanan`(
    IN p_id_penyewaan INT
)
BEGIN
    DELETE FROM pesanananda
    WHERE id_penyewaan = p_id_penyewaan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_deletePesananCepetCepetan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_deletePesananCepetCepetan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_deletePesananCepetCepetan`(
    IN p_id_kendaraan INT,
    IN p_id_customer INT
)
BEGIN
    DELETE pesanananda
    FROM pesanananda
    JOIN penyewaan ON pesanananda.id_penyewaan = penyewaan.id_penyewaan
    WHERE penyewaan.id_kendaraan = p_id_kendaraan
      AND pesanananda.status_sewa = 'Belum Bayar'
      AND penyewaan.id_customer <> p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getAdminEmailById` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getAdminEmailById` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getAdminEmailById`(
    IN p_id_admin INT
)
BEGIN
    SELECT email
    FROM vwdataadmin
    WHERE id_admin = p_id_admin;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getAdminIdByEmailPassword` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getAdminIdByEmailPassword` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getAdminIdByEmailPassword`(
    IN p_email VARCHAR(100),
    IN p_password VARCHAR(255)
)
BEGIN
    SELECT id_admin
    FROM vwdataadmin
    WHERE email = p_email AND PASSWORD = p_password;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getAllDaftarKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getAllDaftarKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getAllDaftarKendaraan`()
BEGIN
    SELECT * 
    FROM vwdaftarkendaraan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getCustomerEmailById` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getCustomerEmailById` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getCustomerEmailById`(
    IN p_id_customer INT
)
BEGIN
    SELECT email
    FROM vwdatacustomer
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getCustomerIdByEmailPassword` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getCustomerIdByEmailPassword` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getCustomerIdByEmailPassword`(
    IN p_email VARCHAR(100),
    IN p_password VARCHAR(255)
)
BEGIN
    SELECT id_customer
    FROM vwdatacustomer
    WHERE email = p_email AND PASSWORD = p_password;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getCustomerNameById` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getCustomerNameById` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getCustomerNameById`(
    IN p_id_customer INT
)
BEGIN
    SELECT nama
    FROM vwdatacustomer
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getCustomerNoTelpById` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getCustomerNoTelpById` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getCustomerNoTelpById`(
    IN p_id_customer INT
)
BEGIN
    SELECT nomor_telp
    FROM vwdatacustomer
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getDaftarKendaraanTersedia` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getDaftarKendaraanTersedia` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getDaftarKendaraanTersedia`()
BEGIN
    SELECT * 
    FROM vwdaftarkendaraantersedia;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getDaftarPelanggan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getDaftarPelanggan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getDaftarPelanggan`()
BEGIN
    SELECT * 
    FROM vwdaftarpelanggan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getIdPenyewaan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getIdPenyewaan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getIdPenyewaan`(
    IN p_id_customer INT,
    IN p_id_kendaraan INT,
    IN p_tanggal_sewa DATE,
    IN p_tanggal_kembali DATE,
    IN p_paket ENUM('Tanpa Sopir', 'Dengan Sopir')
)
BEGIN
    SELECT id_penyewaan 
    FROM Penyewaan 
    WHERE id_customer = p_id_customer 
    AND id_kendaraan = p_id_kendaraan 
    AND tanggal_sewa = p_tanggal_sewa 
    AND tanggal_kembali = p_tanggal_kembali 
    AND paket = p_paket;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getJumlahCustomerAktif` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getJumlahCustomerAktif` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getJumlahCustomerAktif`()
BEGIN
    SELECT * 
    FROM vwjumlahcustomeraktif;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getJumlahKendaraanTersedia` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getJumlahKendaraanTersedia` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getJumlahKendaraanTersedia`()
BEGIN
    SELECT * 
    FROM vwjumlahkendaraantersedia;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getJumlahKendaraanTersewa` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getJumlahKendaraanTersewa` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getJumlahKendaraanTersewa`()
BEGIN
    SELECT * 
    FROM vwjumlahkendaraantersewa;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getPesananAnda` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getPesananAnda` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getPesananAnda`(
    IN p_id_customer INT
)
BEGIN
    SELECT * 
    FROM vwpesanananda
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getPesananAndaBelumBayar` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getPesananAndaBelumBayar` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getPesananAndaBelumBayar`(
    IN p_id_customer INT
)
BEGIN
    SELECT * 
    FROM vwpesananandabelumbayar
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getPesananAndaOnRoad` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getPesananAndaOnRoad` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getPesananAndaOnRoad`(
    IN p_id_customer INT
)
BEGIN
    SELECT * 
    FROM vwpesananandaonroad
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getPesananAndaSelesai` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getPesananAndaSelesai` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getPesananAndaSelesai`(
    IN p_id_customer INT
)
BEGIN
    SELECT * 
    FROM vwpesananandaselesai
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getRiwayatPesanan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getRiwayatPesanan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getRiwayatPesanan`(
    IN p_id_customer INT
)
BEGIN
    SELECT * 
    FROM vwriwayatpesanan
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getRiwayatTransaksi` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getRiwayatTransaksi` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getRiwayatTransaksi`()
BEGIN
    SELECT * 
    FROM vwriwayattransaksi;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getRiwayatTransaksiBelumBayar` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getRiwayatTransaksiBelumBayar` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getRiwayatTransaksiBelumBayar`()
BEGIN
    SELECT * 
    FROM vwriwayattransaksibelumbayar;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getRiwayatTransaksiOnRoad` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getRiwayatTransaksiOnRoad` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getRiwayatTransaksiOnRoad`()
BEGIN
    SELECT * 
    FROM vwriwayattransaksionroad;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_getRiwayatTransaksiSelesai` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_getRiwayatTransaksiSelesai` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_getRiwayatTransaksiSelesai`()
BEGIN
    SELECT * 
    FROM vwriwayattransaksiselesai;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_InsertCustomer` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_InsertCustomer` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_InsertCustomer`(
    IN p_nama VARCHAR(100),
    IN p_email VARCHAR(100),
    IN p_nomor_telp VARCHAR(15),
    IN p_password VARCHAR(255)
)
BEGIN
    INSERT INTO customer (nama, email, nomor_telp, PASSWORD)
    VALUES (p_nama, p_email, p_nomor_telp, p_password);
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_insertKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_insertKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_insertKendaraan`(
    IN p_nomor_plat VARCHAR(20),
    IN p_merk VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_tahun YEAR,
    IN p_harga_per_hari DECIMAL(10, 2),
    IN p_status ENUM('Tersedia', 'Tersewa')
)
BEGIN
    INSERT INTO kendaraan (nomor_plat, merk, model, tahun, harga_per_hari, STATUS)
    VALUES (p_nomor_plat, p_merk, p_model, p_tahun, p_harga_per_hari, p_status);
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_insertPembayaran` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_insertPembayaran` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_insertPembayaran`(
    IN p_id_penyewaan INT,
    IN p_total_harga DECIMAL(10, 2),
    IN p_jumlah_bayar DECIMAL(10, 2),
    IN p_metode_pembayaran ENUM('BCA', 'BNI', 'BRI')
)
BEGIN
    INSERT INTO pembayaran (id_penyewaan, total_harga, jumlah_bayar, metode_pembayaran)
    VALUES (p_id_penyewaan, p_total_harga, p_jumlah_bayar, p_metode_pembayaran);
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_InsertPenyewaan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_InsertPenyewaan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_InsertPenyewaan`(
    IN p_id_customer INT,
    IN p_id_kendaraan INT,
    IN p_tanggal_sewa DATE,
    IN p_tanggal_kembali DATE,
    IN p_paket ENUM('Tanpa Sopir', 'Dengan Sopir'),
    in p_total_harga int,
    in p_filter enum('0','1')
)
BEGIN
    INSERT INTO penyewaan (id_customer, id_kendaraan, tanggal_sewa, tanggal_kembali, paket, total_harga,filter)
    VALUES (p_id_customer, p_id_kendaraan, p_tanggal_sewa, p_tanggal_kembali, p_paket, p_total_harga, p_filter);
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_pesananAndaSelesai` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_pesananAndaSelesai` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_pesananAndaSelesai`(
    IN p_id_penyewaan INT
)
BEGIN
    UPDATE pesanananda
    SET status_sewa = 'Selesai'
    WHERE id_penyewaan = p_id_penyewaan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchDaftarKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchDaftarKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchDaftarKendaraan`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwdaftarkendaraan
    WHERE 
        nomor_plat LIKE CONCAT('%', p_keyword, '%')
        OR merk LIKE CONCAT('%', p_keyword, '%')
        OR model LIKE CONCAT('%', p_keyword, '%')
        OR tahun LIKE CONCAT('%', p_keyword, '%')
        OR harga_per_hari LIKE CONCAT('%', p_keyword, '%')
        OR STATUS LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchDaftarKendaraanTersedia` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchDaftarKendaraanTersedia` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchDaftarKendaraanTersedia`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwdaftarkendaraantersedia
    WHERE 
        nomor_plat LIKE CONCAT('%', p_keyword, '%')
        OR merk LIKE CONCAT('%', p_keyword, '%')
        OR model LIKE CONCAT('%', p_keyword, '%')
        OR tahun LIKE CONCAT('%', p_keyword, '%')
        OR harga_per_hari LIKE CONCAT('%', p_keyword, '%')
        OR STATUS LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchDaftarPelanggan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchDaftarPelanggan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchDaftarPelanggan`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwdaftarpelanggan
    WHERE nama LIKE CONCAT('%', p_keyword, '%') 
       OR email LIKE CONCAT('%', p_keyword, '%') 
       OR nomor_telp LIKE CONCAT('%', p_keyword, '%') 
       OR total_sewa LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchRiwayatTransaksi` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchRiwayatTransaksi` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchRiwayatTransaksi`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwriwayattransaksi
    WHERE nama LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_kembali LIKE CONCAT('%', p_keyword, '%') 
       OR status_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR model LIKE CONCAT('%', p_keyword, '%') 
       OR total_harga LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchRiwayatTransaksiBelumBayar` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchRiwayatTransaksiBelumBayar` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchRiwayatTransaksiBelumBayar`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwriwayattransaksibelumbayar
    WHERE nama LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_kembali LIKE CONCAT('%', p_keyword, '%') 
       OR status_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR model LIKE CONCAT('%', p_keyword, '%') 
       OR total_harga LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchRiwayatTransaksiOnRoad` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchRiwayatTransaksiOnRoad` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchRiwayatTransaksiOnRoad`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwriwayattransaksionroad
    WHERE nama LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_kembali LIKE CONCAT('%', p_keyword, '%') 
       OR status_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR model LIKE CONCAT('%', p_keyword, '%') 
       OR total_harga LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_searchRiwayatTransaksiSelesai` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_searchRiwayatTransaksiSelesai` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_searchRiwayatTransaksiSelesai`(
    IN p_keyword VARCHAR(255)
)
BEGIN
    SELECT * 
    FROM vwriwayattransaksiselesai
    WHERE nama LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR tanggal_kembali LIKE CONCAT('%', p_keyword, '%') 
       OR status_sewa LIKE CONCAT('%', p_keyword, '%') 
       OR model LIKE CONCAT('%', p_keyword, '%') 
       OR total_harga LIKE CONCAT('%', p_keyword, '%');
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_updateCustomer` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_updateCustomer` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_updateCustomer`(
    IN p_id_customer INT,
    IN p_nama VARCHAR(100),
    IN p_email VARCHAR(100),
    IN p_nomor_telp VARCHAR(15)
)
BEGIN
    UPDATE customer
    SET 
        nama = p_nama,
        email = p_email,
        nomor_telp = p_nomor_telp
    WHERE id_customer = p_id_customer;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_updateFilterPenyewaan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_updateFilterPenyewaan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_updateFilterPenyewaan`(
    IN p_id_penyewaan INT
)
BEGIN
    UPDATE penyewaan
    SET FILTER = '0'
    WHERE id_penyewaan = p_id_penyewaan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_updateKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_updateKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_updateKendaraan`(
    IN p_id_kendaraan INT,
    IN p_nomor_plat VARCHAR(15),
    IN p_merk VARCHAR(50),
    IN p_model VARCHAR(50),
    IN p_tahun INT,
    IN p_harga_per_hari DECIMAL(10, 2)
)
BEGIN
    UPDATE kendaraan
    SET 
        nomor_plat = p_nomor_plat,
        merk = p_merk,
        model = p_model,
        tahun = p_tahun,
        harga_per_hari = p_harga_per_hari
    WHERE id_kendaraan = p_id_kendaraan;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_verifyPenyewaan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_verifyPenyewaan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_verifyPenyewaan`(    
    IN p_id_customer INT,
    IN p_id_kendaraan INT,
    IN p_tanggal_sewa DATE,
    IN p_tanggal_kembali DATE,
    IN p_paket ENUM('Tanpa Sopir', 'Dengan Sopir'),
    in p_filter enum('0','1')
)
BEGIN
    SELECT COUNT(*) 
    FROM Penyewaan 
    WHERE id_customer = p_id_customer 
    AND id_kendaraan = p_id_kendaraan 
    AND tanggal_sewa = p_tanggal_sewa 
    AND tanggal_kembali = p_tanggal_kembali 
    AND paket = p_paket
    and filter = p_filter;
END */$$
DELIMITER ;

/* Procedure structure for procedure `proc_verifyTambahKendaraan` */

/*!50003 DROP PROCEDURE IF EXISTS  `proc_verifyTambahKendaraan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `proc_verifyTambahKendaraan`(
    IN p_nomor_plat VARCHAR(15)
)
BEGIN
    SELECT COUNT(*)
    FROM kendaraan
    WHERE nomor_plat = p_nomor_plat;
END */$$
DELIMITER ;

/*Table structure for table `vwdaftarkendaraan` */

DROP TABLE IF EXISTS `vwdaftarkendaraan`;

/*!50001 DROP VIEW IF EXISTS `vwdaftarkendaraan` */;
/*!50001 DROP TABLE IF EXISTS `vwdaftarkendaraan` */;

/*!50001 CREATE TABLE  `vwdaftarkendaraan`(
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `merk` varchar(50) ,
 `model` varchar(50) ,
 `tahun` int(11) ,
 `harga_per_hari` decimal(10,2) ,
 `status` enum('Tersedia','Tersewa') 
)*/;

/*Table structure for table `vwdaftarkendaraantersedia` */

DROP TABLE IF EXISTS `vwdaftarkendaraantersedia`;

/*!50001 DROP VIEW IF EXISTS `vwdaftarkendaraantersedia` */;
/*!50001 DROP TABLE IF EXISTS `vwdaftarkendaraantersedia` */;

/*!50001 CREATE TABLE  `vwdaftarkendaraantersedia`(
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `merk` varchar(50) ,
 `model` varchar(50) ,
 `tahun` int(11) ,
 `harga_per_hari` decimal(10,2) ,
 `status` enum('Tersedia','Tersewa') 
)*/;

/*Table structure for table `vwdaftarpelanggan` */

DROP TABLE IF EXISTS `vwdaftarpelanggan`;

/*!50001 DROP VIEW IF EXISTS `vwdaftarpelanggan` */;
/*!50001 DROP TABLE IF EXISTS `vwdaftarpelanggan` */;

/*!50001 CREATE TABLE  `vwdaftarpelanggan`(
 `id_customer` int(11) ,
 `nama` varchar(100) ,
 `email` varchar(100) ,
 `nomor_telp` varchar(15) ,
 `total_sewa` int(11) 
)*/;

/*Table structure for table `vwdataadmin` */

DROP TABLE IF EXISTS `vwdataadmin`;

/*!50001 DROP VIEW IF EXISTS `vwdataadmin` */;
/*!50001 DROP TABLE IF EXISTS `vwdataadmin` */;

/*!50001 CREATE TABLE  `vwdataadmin`(
 `id_admin` int(11) ,
 `email` varchar(100) ,
 `password` varchar(255) 
)*/;

/*Table structure for table `vwdatacustomer` */

DROP TABLE IF EXISTS `vwdatacustomer`;

/*!50001 DROP VIEW IF EXISTS `vwdatacustomer` */;
/*!50001 DROP TABLE IF EXISTS `vwdatacustomer` */;

/*!50001 CREATE TABLE  `vwdatacustomer`(
 `id_customer` int(11) ,
 `nama` varchar(100) ,
 `email` varchar(100) ,
 `nomor_telp` varchar(15) ,
 `password` varchar(255) ,
 `total_sewa` int(11) 
)*/;

/*Table structure for table `vwjumlahcustomeraktif` */

DROP TABLE IF EXISTS `vwjumlahcustomeraktif`;

/*!50001 DROP VIEW IF EXISTS `vwjumlahcustomeraktif` */;
/*!50001 DROP TABLE IF EXISTS `vwjumlahcustomeraktif` */;

/*!50001 CREATE TABLE  `vwjumlahcustomeraktif`(
 `jumlah_customer_aktif` bigint(21) 
)*/;

/*Table structure for table `vwjumlahkendaraantersedia` */

DROP TABLE IF EXISTS `vwjumlahkendaraantersedia`;

/*!50001 DROP VIEW IF EXISTS `vwjumlahkendaraantersedia` */;
/*!50001 DROP TABLE IF EXISTS `vwjumlahkendaraantersedia` */;

/*!50001 CREATE TABLE  `vwjumlahkendaraantersedia`(
 `jumlah_kendaraan_tersedia` bigint(21) 
)*/;

/*Table structure for table `vwjumlahkendaraantersewa` */

DROP TABLE IF EXISTS `vwjumlahkendaraantersewa`;

/*!50001 DROP VIEW IF EXISTS `vwjumlahkendaraantersewa` */;
/*!50001 DROP TABLE IF EXISTS `vwjumlahkendaraantersewa` */;

/*!50001 CREATE TABLE  `vwjumlahkendaraantersewa`(
 `jumlah_kendaraan_tersewa` bigint(21) 
)*/;

/*Table structure for table `vwpesanananda` */

DROP TABLE IF EXISTS `vwpesanananda`;

/*!50001 DROP VIEW IF EXISTS `vwpesanananda` */;
/*!50001 DROP TABLE IF EXISTS `vwpesanananda` */;

/*!50001 CREATE TABLE  `vwpesanananda`(
 `id_customer` int(11) ,
 `id_penyewaan` int(11) ,
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `model` varchar(50) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `total_harga` int(11) ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') 
)*/;

/*Table structure for table `vwpesananandabelumbayar` */

DROP TABLE IF EXISTS `vwpesananandabelumbayar`;

/*!50001 DROP VIEW IF EXISTS `vwpesananandabelumbayar` */;
/*!50001 DROP TABLE IF EXISTS `vwpesananandabelumbayar` */;

/*!50001 CREATE TABLE  `vwpesananandabelumbayar`(
 `id_customer` int(11) ,
 `id_penyewaan` int(11) ,
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `model` varchar(50) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `total_harga` int(11) ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') 
)*/;

/*Table structure for table `vwpesananandaonroad` */

DROP TABLE IF EXISTS `vwpesananandaonroad`;

/*!50001 DROP VIEW IF EXISTS `vwpesananandaonroad` */;
/*!50001 DROP TABLE IF EXISTS `vwpesananandaonroad` */;

/*!50001 CREATE TABLE  `vwpesananandaonroad`(
 `id_customer` int(11) ,
 `id_penyewaan` int(11) ,
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `model` varchar(50) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `total_harga` int(11) ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') 
)*/;

/*Table structure for table `vwpesananandaselesai` */

DROP TABLE IF EXISTS `vwpesananandaselesai`;

/*!50001 DROP VIEW IF EXISTS `vwpesananandaselesai` */;
/*!50001 DROP TABLE IF EXISTS `vwpesananandaselesai` */;

/*!50001 CREATE TABLE  `vwpesananandaselesai`(
 `id_customer` int(11) ,
 `id_penyewaan` int(11) ,
 `id_kendaraan` int(11) ,
 `nomor_plat` varchar(15) ,
 `model` varchar(50) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `total_harga` int(11) ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') 
)*/;

/*Table structure for table `vwriwayatpesanan` */

DROP TABLE IF EXISTS `vwriwayatpesanan`;

/*!50001 DROP VIEW IF EXISTS `vwriwayatpesanan` */;
/*!50001 DROP TABLE IF EXISTS `vwriwayatpesanan` */;

/*!50001 CREATE TABLE  `vwriwayatpesanan`(
 `id_customer` int(11) ,
 `nomor_plat` varchar(10) ,
 `model` varchar(50) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `total_harga` int(11) ,
 `paket` varchar(50) ,
 `metode_pembayaran` enum('BCA','BRI','BNI') 
)*/;

/*Table structure for table `vwriwayattransaksi` */

DROP TABLE IF EXISTS `vwriwayattransaksi`;

/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksi` */;
/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksi` */;

/*!50001 CREATE TABLE  `vwriwayattransaksi`(
 `id_penyewaan` int(11) ,
 `nama` varchar(100) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') ,
 `model` varchar(50) ,
 `total_harga` int(11) 
)*/;

/*Table structure for table `vwriwayattransaksibelumbayar` */

DROP TABLE IF EXISTS `vwriwayattransaksibelumbayar`;

/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksibelumbayar` */;
/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksibelumbayar` */;

/*!50001 CREATE TABLE  `vwriwayattransaksibelumbayar`(
 `id_penyewaan` int(11) ,
 `nama` varchar(100) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') ,
 `model` varchar(50) ,
 `total_harga` int(11) 
)*/;

/*Table structure for table `vwriwayattransaksionroad` */

DROP TABLE IF EXISTS `vwriwayattransaksionroad`;

/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksionroad` */;
/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksionroad` */;

/*!50001 CREATE TABLE  `vwriwayattransaksionroad`(
 `id_penyewaan` int(11) ,
 `nama` varchar(100) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') ,
 `model` varchar(50) ,
 `total_harga` int(11) 
)*/;

/*Table structure for table `vwriwayattransaksiselesai` */

DROP TABLE IF EXISTS `vwriwayattransaksiselesai`;

/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksiselesai` */;
/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksiselesai` */;

/*!50001 CREATE TABLE  `vwriwayattransaksiselesai`(
 `id_penyewaan` int(11) ,
 `nama` varchar(100) ,
 `tanggal_sewa` date ,
 `tanggal_kembali` date ,
 `status_sewa` enum('On Road','Selesai','Belum Bayar') ,
 `model` varchar(50) ,
 `total_harga` int(11) 
)*/;

/*View structure for view vwdaftarkendaraan */

/*!50001 DROP TABLE IF EXISTS `vwdaftarkendaraan` */;
/*!50001 DROP VIEW IF EXISTS `vwdaftarkendaraan` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwdaftarkendaraan` AS select `kendaraan`.`id_kendaraan` AS `id_kendaraan`,`kendaraan`.`nomor_plat` AS `nomor_plat`,`kendaraan`.`merk` AS `merk`,`kendaraan`.`model` AS `model`,`kendaraan`.`tahun` AS `tahun`,`kendaraan`.`harga_per_hari` AS `harga_per_hari`,`kendaraan`.`status` AS `status` from `kendaraan` */;

/*View structure for view vwdaftarkendaraantersedia */

/*!50001 DROP TABLE IF EXISTS `vwdaftarkendaraantersedia` */;
/*!50001 DROP VIEW IF EXISTS `vwdaftarkendaraantersedia` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwdaftarkendaraantersedia` AS select `k`.`id_kendaraan` AS `id_kendaraan`,`k`.`nomor_plat` AS `nomor_plat`,`k`.`merk` AS `merk`,`k`.`model` AS `model`,`k`.`tahun` AS `tahun`,`k`.`harga_per_hari` AS `harga_per_hari`,`k`.`status` AS `status` from `kendaraan` `k` where `k`.`status` = 'Tersedia' */;

/*View structure for view vwdaftarpelanggan */

/*!50001 DROP TABLE IF EXISTS `vwdaftarpelanggan` */;
/*!50001 DROP VIEW IF EXISTS `vwdaftarpelanggan` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwdaftarpelanggan` AS select `customer`.`id_customer` AS `id_customer`,`customer`.`nama` AS `nama`,`customer`.`email` AS `email`,`customer`.`nomor_telp` AS `nomor_telp`,`customer`.`total_sewa` AS `total_sewa` from `customer` */;

/*View structure for view vwdataadmin */

/*!50001 DROP TABLE IF EXISTS `vwdataadmin` */;
/*!50001 DROP VIEW IF EXISTS `vwdataadmin` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwdataadmin` AS (select `admin`.`id_admin` AS `id_admin`,`admin`.`email` AS `email`,`admin`.`password` AS `password` from `admin`) */;

/*View structure for view vwdatacustomer */

/*!50001 DROP TABLE IF EXISTS `vwdatacustomer` */;
/*!50001 DROP VIEW IF EXISTS `vwdatacustomer` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwdatacustomer` AS select `customer`.`id_customer` AS `id_customer`,`customer`.`nama` AS `nama`,`customer`.`email` AS `email`,`customer`.`nomor_telp` AS `nomor_telp`,`customer`.`password` AS `password`,`customer`.`total_sewa` AS `total_sewa` from `customer` */;

/*View structure for view vwjumlahcustomeraktif */

/*!50001 DROP TABLE IF EXISTS `vwjumlahcustomeraktif` */;
/*!50001 DROP VIEW IF EXISTS `vwjumlahcustomeraktif` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwjumlahcustomeraktif` AS select count(distinct `p`.`id_customer`) AS `jumlah_customer_aktif` from (`penyewaan` `p` join `pesanananda` `pa` on(`p`.`id_penyewaan` = `pa`.`id_penyewaan`)) where `pa`.`status_sewa` = 'On Road' */;

/*View structure for view vwjumlahkendaraantersedia */

/*!50001 DROP TABLE IF EXISTS `vwjumlahkendaraantersedia` */;
/*!50001 DROP VIEW IF EXISTS `vwjumlahkendaraantersedia` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwjumlahkendaraantersedia` AS select count(0) AS `jumlah_kendaraan_tersedia` from `kendaraan` where `kendaraan`.`status` = 'Tersedia' */;

/*View structure for view vwjumlahkendaraantersewa */

/*!50001 DROP TABLE IF EXISTS `vwjumlahkendaraantersewa` */;
/*!50001 DROP VIEW IF EXISTS `vwjumlahkendaraantersewa` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwjumlahkendaraantersewa` AS select count(0) AS `jumlah_kendaraan_tersewa` from `kendaraan` where `kendaraan`.`status` = 'Tersewa' */;

/*View structure for view vwpesanananda */

/*!50001 DROP TABLE IF EXISTS `vwpesanananda` */;
/*!50001 DROP VIEW IF EXISTS `vwpesanananda` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwpesanananda` AS select `p`.`id_customer` AS `id_customer`,`p`.`id_penyewaan` AS `id_penyewaan`,`p`.`id_kendaraan` AS `id_kendaraan`,`k`.`nomor_plat` AS `nomor_plat`,`k`.`model` AS `model`,`pa`.`tanggal_sewa` AS `tanggal_sewa`,`pa`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`total_harga` AS `total_harga`,`pa`.`status_sewa` AS `status_sewa` from ((`pesanananda` `pa` join `penyewaan` `p` on(`pa`.`id_penyewaan` = `p`.`id_penyewaan`)) join `kendaraan` `k` on(`p`.`id_kendaraan` = `k`.`id_kendaraan`)) */;

/*View structure for view vwpesananandabelumbayar */

/*!50001 DROP TABLE IF EXISTS `vwpesananandabelumbayar` */;
/*!50001 DROP VIEW IF EXISTS `vwpesananandabelumbayar` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwpesananandabelumbayar` AS select `p`.`id_customer` AS `id_customer`,`p`.`id_penyewaan` AS `id_penyewaan`,`p`.`id_kendaraan` AS `id_kendaraan`,`k`.`nomor_plat` AS `nomor_plat`,`k`.`model` AS `model`,`pa`.`tanggal_sewa` AS `tanggal_sewa`,`pa`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`total_harga` AS `total_harga`,`pa`.`status_sewa` AS `status_sewa` from ((`pesanananda` `pa` join `penyewaan` `p` on(`pa`.`id_penyewaan` = `p`.`id_penyewaan`)) join `kendaraan` `k` on(`p`.`id_kendaraan` = `k`.`id_kendaraan`)) where `pa`.`status_sewa` = 'Belum Bayar' */;

/*View structure for view vwpesananandaonroad */

/*!50001 DROP TABLE IF EXISTS `vwpesananandaonroad` */;
/*!50001 DROP VIEW IF EXISTS `vwpesananandaonroad` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwpesananandaonroad` AS select `p`.`id_customer` AS `id_customer`,`p`.`id_penyewaan` AS `id_penyewaan`,`p`.`id_kendaraan` AS `id_kendaraan`,`k`.`nomor_plat` AS `nomor_plat`,`k`.`model` AS `model`,`pa`.`tanggal_sewa` AS `tanggal_sewa`,`pa`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`total_harga` AS `total_harga`,`pa`.`status_sewa` AS `status_sewa` from ((`pesanananda` `pa` join `penyewaan` `p` on(`pa`.`id_penyewaan` = `p`.`id_penyewaan`)) join `kendaraan` `k` on(`p`.`id_kendaraan` = `k`.`id_kendaraan`)) where `pa`.`status_sewa` = 'On Road' */;

/*View structure for view vwpesananandaselesai */

/*!50001 DROP TABLE IF EXISTS `vwpesananandaselesai` */;
/*!50001 DROP VIEW IF EXISTS `vwpesananandaselesai` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwpesananandaselesai` AS select `p`.`id_customer` AS `id_customer`,`p`.`id_penyewaan` AS `id_penyewaan`,`p`.`id_kendaraan` AS `id_kendaraan`,`k`.`nomor_plat` AS `nomor_plat`,`k`.`model` AS `model`,`pa`.`tanggal_sewa` AS `tanggal_sewa`,`pa`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`total_harga` AS `total_harga`,`pa`.`status_sewa` AS `status_sewa` from ((`pesanananda` `pa` join `penyewaan` `p` on(`pa`.`id_penyewaan` = `p`.`id_penyewaan`)) join `kendaraan` `k` on(`p`.`id_kendaraan` = `k`.`id_kendaraan`)) where `pa`.`status_sewa` = 'Selesai' */;

/*View structure for view vwriwayatpesanan */

/*!50001 DROP TABLE IF EXISTS `vwriwayatpesanan` */;
/*!50001 DROP VIEW IF EXISTS `vwriwayatpesanan` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwriwayatpesanan` AS select `p`.`id_customer` AS `id_customer`,`rp`.`nomor_plat` AS `nomor_plat`,`rp`.`model` AS `model`,`rp`.`tanggal_sewa` AS `tanggal_sewa`,`rp`.`tanggal_kembali` AS `tanggal_kembali`,`rp`.`total_harga` AS `total_harga`,`rp`.`paket` AS `paket`,`rp`.`metode_pembayaran` AS `metode_pembayaran` from (`riwayatpesanan` `rp` join `penyewaan` `p` on(`rp`.`id_penyewaan` = `p`.`id_penyewaan`)) */;

/*View structure for view vwriwayattransaksi */

/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksi` */;
/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksi` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwriwayattransaksi` AS select `p`.`id_penyewaan` AS `id_penyewaan`,`c`.`nama` AS `nama`,`p`.`tanggal_sewa` AS `tanggal_sewa`,`p`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`status_sewa` AS `status_sewa`,`p`.`model` AS `model`,`py`.`total_harga` AS `total_harga` from ((`pesanananda` `p` join `penyewaan` `py` on(`p`.`id_penyewaan` = `py`.`id_penyewaan`)) join `customer` `c` on(`py`.`id_customer` = `c`.`id_customer`)) */;

/*View structure for view vwriwayattransaksibelumbayar */

/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksibelumbayar` */;
/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksibelumbayar` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwriwayattransaksibelumbayar` AS select `p`.`id_penyewaan` AS `id_penyewaan`,`c`.`nama` AS `nama`,`p`.`tanggal_sewa` AS `tanggal_sewa`,`p`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`status_sewa` AS `status_sewa`,`p`.`model` AS `model`,`py`.`total_harga` AS `total_harga` from ((`pesanananda` `p` join `penyewaan` `py` on(`p`.`id_penyewaan` = `py`.`id_penyewaan`)) join `customer` `c` on(`py`.`id_customer` = `c`.`id_customer`)) where `p`.`status_sewa` = 'Belum Bayar' */;

/*View structure for view vwriwayattransaksionroad */

/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksionroad` */;
/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksionroad` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwriwayattransaksionroad` AS select `p`.`id_penyewaan` AS `id_penyewaan`,`c`.`nama` AS `nama`,`p`.`tanggal_sewa` AS `tanggal_sewa`,`p`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`status_sewa` AS `status_sewa`,`p`.`model` AS `model`,`py`.`total_harga` AS `total_harga` from ((`pesanananda` `p` join `penyewaan` `py` on(`p`.`id_penyewaan` = `py`.`id_penyewaan`)) join `customer` `c` on(`py`.`id_customer` = `c`.`id_customer`)) where `p`.`status_sewa` = 'On Road' */;

/*View structure for view vwriwayattransaksiselesai */

/*!50001 DROP TABLE IF EXISTS `vwriwayattransaksiselesai` */;
/*!50001 DROP VIEW IF EXISTS `vwriwayattransaksiselesai` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `vwriwayattransaksiselesai` AS select `p`.`id_penyewaan` AS `id_penyewaan`,`c`.`nama` AS `nama`,`p`.`tanggal_sewa` AS `tanggal_sewa`,`p`.`tanggal_kembali` AS `tanggal_kembali`,`p`.`status_sewa` AS `status_sewa`,`p`.`model` AS `model`,`py`.`total_harga` AS `total_harga` from ((`pesanananda` `p` join `penyewaan` `py` on(`p`.`id_penyewaan` = `py`.`id_penyewaan`)) join `customer` `c` on(`py`.`id_customer` = `c`.`id_customer`)) where `p`.`status_sewa` = 'Selesai' */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
