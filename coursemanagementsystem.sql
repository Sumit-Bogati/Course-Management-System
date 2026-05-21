-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 11, 2024 at 03:36 PM
-- Server version: 10.4.27-MariaDB
-- PHP Version: 8.2.0

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `coursemanagementsystem`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `username`, `password`, `email`) VALUES
(1, 'admin', 'admin123', 'admin@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `course`
--

CREATE TABLE `course` (
  `ID` int(11) NOT NULL,
  `courseName` varchar(255) NOT NULL,
  `No_Of_Years` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `course`
--

INSERT INTO `course` (`ID`, `courseName`, `No_Of_Years`) VALUES
(1, 'BIT', 3),
(2, 'BIBM', 4),
(3, 'IMBA', 2);

-- --------------------------------------------------------

--
-- Table structure for table `module`
--

CREATE TABLE `module` (
  `id` int(11) NOT NULL,
  `CourseID` int(11) NOT NULL,
  `Module1` varchar(255) DEFAULT NULL,
  `Module2` varchar(255) DEFAULT NULL,
  `Module3` varchar(255) DEFAULT NULL,
  `year` int(11) DEFAULT NULL,
  `semester` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `module`
--

INSERT INTO `module` (`id`, `CourseID`, `Module1`, `Module2`, `Module3`, `year`, `semester`) VALUES
(1, 1, 'Computational Mathematics', 'Fundamentals of Computing', 'Internet Software Architecture', 1, '1'),
(2, 1, 'Introduction to Games Technology for Serious Applications', 'Introduction to Object-Oriented Programming', 'Introductory Programming And Problem Solving', 1, '2'),
(3, 2, '21st Century Management', 'Preparing for Success at University', '', 1, '1'),
(4, 2, 'Principles of Business', 'Project Based Learning', '', 1, '2'),
(5, 3, 'Strategic Global Marketing', 'Financial Decision Making', '', 1, '1'),
(6, 3, 'The Masters Research Project', 'The Masters Professional Project', '', 1, '2'),
(7, 4, 'AI', 'OODP', NULL, 1, '1');

-- --------------------------------------------------------

--
-- Table structure for table `result`
--

CREATE TABLE `result` (
  `StudentId` int(11) NOT NULL,
  `Percentage` double NOT NULL,
  `StudentName` varchar(255) NOT NULL,
  `Grade` varchar(10) NOT NULL,
  `ModuleName` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `result`
--

INSERT INTO `result` (`StudentId`, `Percentage`, `StudentName`, `Grade`, `ModuleName`) VALUES
(1, 95, 'Sumit', 'A+', 'Computational Mathematics'),
(1, 85, 'Sumit', 'A', 'Fundamentals of Computing'),
(1, 39, 'Sumit', 'D', 'Introductory Programming And Problem Solving'),
(2, 90, 'Angel', 'A', 'Principles of Business');

-- --------------------------------------------------------

--
-- Table structure for table `student`
--

CREATE TABLE `student` (
  `id` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `course` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `student`
--

INSERT INTO `student` (`id`, `username`, `password`, `email`, `course`) VALUES
(1, 'Sumit', 'herald123', 'sumit@gmail.com', 'BIT'),
(2, 'Angel', 'herald123', 'Angel@gmail.com', 'BIBM'),
(3, 'Sanskar Khatri', 'herald123', 'Sanskar@gmail.com', 'IMBA'),
(4, 'Saugat Khadka', 'Saugat123', 'SaugatKhadka@gmail.com', 'IMBA'),
(5, 'Srijal Shakya', 'herald123', 'Srijal@gmail.com', 'BIT');

-- --------------------------------------------------------

--
-- Table structure for table `teacher`
--

CREATE TABLE `teacher` (
  `ID` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `AssignedModule` varchar(5000) DEFAULT NULL,
  `email` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `teacher`
--

INSERT INTO `teacher` (`ID`, `username`, `password`, `AssignedModule`, `email`) VALUES
(1, 'Ujjwol', 'Ujjwol123', '', 'ujjwol@gmail.com'),
(2, 'Saugat', 'teacher123', '', 'saugat@gmail.com'),
(3, 'Pukar', 'teacher123', 'Computational Mathematics', 'pukar@gmail.com');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `course`
--
ALTER TABLE `course`
  ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `module`
--
ALTER TABLE `module`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `student`
--
ALTER TABLE `student`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `teacher`
--
ALTER TABLE `teacher`
  ADD PRIMARY KEY (`ID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `course`
--
ALTER TABLE `course`
  MODIFY `ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `module`
--
ALTER TABLE `module`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `student`
--
ALTER TABLE `student`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `teacher`
--
ALTER TABLE `teacher`
  MODIFY `ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
