-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 05 Jul 2025 pada 10.41
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `simojekapp`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `drivers`
--

CREATE TABLE `drivers` (
  `driver_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `jenis_kendaraan` varchar(50) DEFAULT NULL,
  `plat_kendaraan` varchar(20) DEFAULT NULL,
  `is_available` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `drivers`
--

INSERT INTO `drivers` (`driver_id`, `user_id`, `jenis_kendaraan`, `plat_kendaraan`, `is_available`) VALUES
(6, 2, 'Ojek Motor', 'BA 2683 IC', 1),
(7, 3, 'Ojek Motor', 'BA 3677 AAJ', 1),
(8, 4, 'Ojek Motor', 'BA 2556 HT', 1),
(9, 5, 'Ojek Motor', 'BA 6157 FV', 1),
(10, 6, 'Ojek Motor', 'BA 7722 WA', 1),
(11, 10, 'Ojek Mobil', 'BA 1823 QL', 1),
(12, 11, 'Ojek Mobil', 'BA 1508 GF', 1),
(13, 12, 'Ojek Mobil', 'BA 5211 CN', 1),
(14, 13, 'Ojek Mobil', 'BA 7488 RX', 1),
(15, 14, 'Ojek Mobil', 'BA 6032 KT', 1);

-- --------------------------------------------------------

--
-- Struktur dari tabel `orders`
--

CREATE TABLE `orders` (
  `order_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `driver_id` int(11) DEFAULT NULL,
  `lokasi_jemput` varchar(255) DEFAULT NULL,
  `lokasi_tujuan` varchar(255) DEFAULT NULL,
  `jarak_km` decimal(5,2) DEFAULT NULL,
  `harga` decimal(10,2) DEFAULT NULL,
  `status` varchar(30) DEFAULT '',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `orders`
--

INSERT INTO `orders` (`order_id`, `user_id`, `driver_id`, `lokasi_jemput`, `lokasi_tujuan`, `jarak_km`, `harga`, `status`, `created_at`) VALUES
(1, 9, 7, 'A', 'D', 4.00, 25000.00, 'selesai', '2025-06-17 03:59:23'),
(2, 9, 7, 'A', 'D', 4.00, 25000.00, 'selesai', '2025-06-17 03:59:32'),
(4, 9, 9, 'A', 'F', 9.00, 50000.00, 'selesai', '2025-06-17 04:04:01'),
(5, 9, 7, 'A', 'C', 2.00, 8000.00, 'selesai', '2025-06-17 04:12:07'),
(7, 16, 6, 'A', 'B', 3.00, 11000.00, 'selesai', '2025-06-17 04:18:22'),
(8, 16, 8, 'C', 'H', 6.00, 27000.00, 'selesai', '2025-06-17 04:22:09'),
(9, 16, 10, 'H', 'B', 7.00, 23000.00, 'selesai', '2025-06-17 10:56:50'),
(10, 16, 8, 'A', 'F', 9.00, 29000.00, 'selesai', '2025-06-17 11:06:01'),
(11, 9, 6, 'A', 'F', 9.00, 37830.00, 'selesai', '2025-06-18 01:45:16'),
(12, 9, 14, 'B', 'E', 6.00, 27540.00, 'selesai', '2025-06-19 03:29:03'),
(13, 9, 14, 'B', 'D', 4.00, 19380.00, 'menunggu', '2025-06-19 04:01:08'),
(14, 9, 14, 'B', 'D', 4.00, 19380.00, 'menunggu', '2025-06-19 04:01:17'),
(15, 9, 14, 'B', 'D', 4.00, 19380.00, 'menunggu', '2025-06-19 04:01:44'),
(16, 9, 14, 'B', 'D', 4.00, 19380.00, 'menunggu', '2025-06-19 04:04:54'),
(17, 9, 14, 'B', 'D', 4.00, 19380.00, 'menunggu', '2025-06-19 04:05:01'),
(18, 9, 7, 'A', 'G', 5.00, 17340.00, 'menunggu', '2025-06-19 04:06:40'),
(19, 9, 7, 'A', 'G', 5.00, 17340.00, 'menunggu', '2025-06-19 04:06:45'),
(20, 9, 7, 'A', 'G', 5.00, 17340.00, 'menunggu', '2025-06-19 04:06:49'),
(21, 9, 14, 'B', 'F', 9.00, 37830.00, 'menunggu', '2025-06-19 04:18:53'),
(22, 9, 10, 'A', 'E', 6.00, 20400.00, 'menunggu', '2025-06-19 04:22:44'),
(23, 9, 14, 'C', 'F', 8.00, 33950.00, 'menunggu', '2025-06-19 07:42:14'),
(24, 9, 12, 'A', 'B', 3.00, 15300.00, 'menunggu', '2025-06-19 07:43:22'),
(25, 9, 6, 'A', 'G', 5.00, 17340.00, 'menunggu', '2025-06-19 08:01:02'),
(26, 9, 6, 'D', 'H', 3.00, 11220.00, 'menunggu', '2025-06-19 12:31:14'),
(27, 9, 13, 'B', 'F', 9.00, 37830.00, 'menunggu', '2025-06-20 22:47:26'),
(28, 9, 11, 'B', 'F', 9.00, 37830.00, 'menunggu', '2025-06-23 03:33:17'),
(29, 21, 8, 'B', 'G', 5.00, 17340.00, 'menunggu', '2025-06-23 09:56:46'),
(30, 22, 8, 'B', 'F', 9.00, 28130.00, 'menunggu', '2025-06-23 10:31:51'),
(31, 9, 11, 'A', 'E', 6.00, 27540.00, 'menunggu', '2025-06-23 11:04:33'),
(32, 9, 7, 'B', 'E', 6.00, 20400.00, 'menunggu', '2025-06-24 01:30:26'),
(33, 9, 9, 'I', 'G', 2.00, 8160.00, 'menunggu', '2025-06-24 01:56:17'),
(34, 9, 14, 'D', 'B', 4.00, 19380.00, 'menunggu', '2025-06-24 02:00:02'),
(35, 9, 11, 'A', 'E', 6.00, 27540.00, 'menunggu', '2025-06-24 03:38:00'),
(36, 26, 12, 'F', 'B', 9.00, 37830.00, 'menunggu', '2025-06-26 03:08:23'),
(37, 27, 11, 'A', 'E', 6.00, 27540.00, 'menunggu', '2025-07-05 06:16:04'),
(38, 27, 6, 'C', 'E', 5.00, 17340.00, 'menunggu', '2025-07-05 07:26:17'),
(39, 27, 9, 'A', 'G', 6.00, 20400.00, 'menunggu', '2025-07-05 07:35:38'),
(40, 27, 8, 'A', 'D', 4.00, 14280.00, 'selesai', '2025-07-05 07:42:58'),
(41, 27, 6, 'E', 'A', 6.00, 20400.00, 'selesai', '2025-07-05 07:57:17'),
(42, 27, 11, 'A', 'B', 3.00, 15300.00, 'selesai', '2025-07-05 08:23:16');

-- --------------------------------------------------------

--
-- Struktur dari tabel `payments`
--

CREATE TABLE `payments` (
  `payment_id` int(11) NOT NULL,
  `order_id` int(11) DEFAULT NULL,
  `payment_method` enum('cash','e-wallet','transfer') DEFAULT NULL,
  `jumlah` decimal(10,2) DEFAULT NULL,
  `paid_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `payments`
--

INSERT INTO `payments` (`payment_id`, `order_id`, `payment_method`, `jumlah`, `paid_at`) VALUES
(1, 1, 'e-wallet', 25000.00, '2025-06-17 03:59:23'),
(2, 2, 'e-wallet', 25000.00, '2025-06-17 03:59:32'),
(3, 4, 'cash', 50000.00, '2025-06-17 04:04:01'),
(4, 5, 'transfer', 8000.00, '2025-06-17 04:12:07'),
(5, 7, 'e-wallet', 11000.00, '2025-06-17 04:18:22'),
(6, 8, 'cash', 27000.00, '2025-06-17 04:22:09'),
(7, 9, 'e-wallet', 23000.00, '2025-06-17 10:56:50'),
(8, 10, 'cash', 29000.00, '2025-06-17 11:06:01'),
(9, 11, NULL, 37830.00, '2025-06-18 01:45:16'),
(10, 12, NULL, 27540.00, '2025-06-19 03:29:03'),
(11, 21, 'e-wallet', 37830.00, '2025-06-19 04:18:53'),
(12, 22, 'e-wallet', 20400.00, '2025-06-19 04:22:44'),
(13, 23, 'e-wallet', 33950.00, '2025-06-19 07:42:14'),
(14, 24, 'cash', 15300.00, '2025-06-19 07:43:22'),
(15, 25, 'e-wallet', 17340.00, '2025-06-19 08:01:02'),
(16, 26, 'cash', 11220.00, '2025-06-19 12:31:14'),
(17, 27, 'cash', 37830.00, '2025-06-20 22:47:26'),
(18, 28, 'e-wallet', 37830.00, '2025-06-23 03:33:17'),
(19, 29, 'cash', 17340.00, '2025-06-23 09:56:46'),
(20, 30, 'cash', 28130.00, '2025-06-23 10:31:51'),
(21, 31, 'e-wallet', 27540.00, '2025-06-23 11:04:33'),
(22, 32, 'e-wallet', 20400.00, '2025-06-24 01:30:26'),
(23, 33, 'cash', 8160.00, '2025-06-24 01:56:17'),
(24, 34, 'cash', 19380.00, '2025-06-24 02:00:03'),
(25, 35, 'cash', 27540.00, '2025-06-24 03:38:00'),
(26, 36, 'cash', 37830.00, '2025-06-26 03:08:23'),
(27, 37, 'transfer', 27540.00, '2025-07-05 06:16:04'),
(28, 38, 'e-wallet', 17340.00, '2025-07-05 07:26:17'),
(29, 39, 'e-wallet', 20400.00, '2025-07-05 07:35:38'),
(30, 40, 'e-wallet', 14280.00, '2025-07-05 07:42:58'),
(31, 41, 'cash', 20400.00, '2025-07-05 07:57:17'),
(32, 42, 'cash', 15300.00, '2025-07-05 08:23:17');

-- --------------------------------------------------------

--
-- Struktur dari tabel `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `full_name` varchar(100) DEFAULT NULL,
  `username` varchar(50) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `role` enum('customer','driver','admin') DEFAULT 'customer',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `username`, `email`, `password`, `role`, `created_at`) VALUES
(1, 'Gadiza Fauzi', 'gadizafauzi', 'gadizafauzi@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'admin', '2025-06-04 06:35:25'),
(2, 'Salwa Aprilia', 'salwaaprilia', 'salwaaprilia@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-05 05:43:13'),
(3, 'Vanisa Firsy', 'vanisafirsy', 'vanisafirsy@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-05 05:43:48'),
(4, 'Muhammad Ihqfal', 'muhammadihqfal', 'muhammadihqfal@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-05 05:45:46'),
(5, 'GadizaF', 'gadiza', 'gadiza@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-05 05:47:18'),
(6, 'Fauziah Wulandari', 'fauziahwd', 'fauziahwd@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-05 05:47:47'),
(9, 'Himawari', 'himawari', 'himawari@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'customer', '2025-06-06 04:19:50'),
(10, 'Andre Arianto', 'andree', 'arn_andre@gmail.com', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', 'driver', '2025-06-10 04:32:16'),
(11, 'Fatihana', 'hana', 'fatihana@gmail.com', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', 'driver', '2025-06-12 00:59:37'),
(12, 'Dinda Khoireza', 'dindakhoii', 'dindakhoii@gmail.com', '512f216a2b24bd4ae4707e9b949321aca16eec4738e4eb9aee3fb0a36f8111fd', 'driver', '2025-06-12 09:52:35'),
(13, 'Roronoa Zoro', 'zoro', 'roronoa@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-13 03:40:23'),
(14, 'Syifa Warrah', 'syifa', 'syifa@gmail.com', 'ca76989f38588f194059f944c94f09a88fa72d2e9424169dbb7525066c1aa402', 'driver', '2025-06-15 05:08:59'),
(16, 'diza', 'gadizaa', 'gadizaa@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'customer', '2025-06-16 04:27:52'),
(18, 'Admin', 'admin', 'admin@gmail.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'admin', '2025-06-21 09:17:37'),
(21, 'ipal', 'ipal123', 'ipalgmail.com', '40c4fb06de9e77f3d03adc89b6d1c46e761367765a73d94769b21dafc0398489', 'customer', '2025-06-23 09:55:42'),
(22, 'aziz kopling', 'karbu', 'dadsfa@gmail.com', '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4', 'customer', '2025-06-23 10:26:15'),
(23, 'tartiwi', 'tiwi', 'tiwi@gmail.com', '541e984103d4099bb8383050c56d511e733d85e6ab889a1c363ced651762eee0', 'driver', '2025-06-23 10:34:37'),
(26, 'Upaa Sahid', 'Upa', 'sahidazulfa@gmail.com', '946d74457397ca4a71c0cfb4de7c4e6508d18468d3371cfe13cdc218ef3a3098', 'customer', '2025-06-26 03:06:28'),
(27, 'Muhammad Shadiq', 'Shadiq', 'shadiq132013@gmail.com', '5994471abb01112afcc18159f6cc74b4f511b99806da59b3caf5a9c173cacfc5', 'customer', '2025-07-05 06:14:45');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `drivers`
--
ALTER TABLE `drivers`
  ADD PRIMARY KEY (`driver_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indeks untuk tabel `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`order_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `driver_id` (`driver_id`);

--
-- Indeks untuk tabel `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`payment_id`),
  ADD KEY `order_id` (`order_id`);

--
-- Indeks untuk tabel `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `drivers`
--
ALTER TABLE `drivers`
  MODIFY `driver_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT untuk tabel `orders`
--
ALTER TABLE `orders`
  MODIFY `order_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=43;

--
-- AUTO_INCREMENT untuk tabel `payments`
--
ALTER TABLE `payments`
  MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=33;

--
-- AUTO_INCREMENT untuk tabel `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `drivers`
--
ALTER TABLE `drivers`
  ADD CONSTRAINT `drivers_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`);

--
-- Ketidakleluasaan untuk tabel `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`driver_id`) REFERENCES `drivers` (`driver_id`);

--
-- Ketidakleluasaan untuk tabel `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`order_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
