/*
 Navicat Premium Dump SQL

 Source Server         : miaosha
 Source Server Type    : MySQL
 Source Server Version : 80044 (8.0.44)
 Source Host           : localhost:3306
 Source Schema         : miaosha

 Target Server Type    : MySQL
 Target Server Version : 80044 (8.0.44)
 File Encoding         : 65001

 Date: 17/12/2025 21:33:55
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for addresses
-- ----------------------------
DROP TABLE IF EXISTS `addresses`;
CREATE TABLE `addresses`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `default_address` bit(1) NOT NULL,
  `full_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `receiver_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `receiver_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `user_id` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FK1fa36y2oqhao3wgg2rw1pi459`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK1fa36y2oqhao3wgg2rw1pi459` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of addresses
-- ----------------------------
INSERT INTO `addresses` VALUES (1, b'1', '北京市朝阳区示例路2号', 'Alice', '13800000001', 1);
INSERT INTO `addresses` VALUES (2, b'1', '上海市浦东新区示例路 2 号', 'Bob', '13800000002', 2);
INSERT INTO `addresses` VALUES (3, b'1', '2', '1', '1', NULL);
INSERT INTO `addresses` VALUES (9, b'1', '3', '1', '2', 1);

-- ----------------------------
-- Table structure for cart_items
-- ----------------------------
DROP TABLE IF EXISTS `cart_items`;
CREATE TABLE `cart_items`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `product_id` bigint NULL DEFAULT NULL,
  `user_id` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FK1re40cjegsfvw58xrkdp6bac6`(`product_id` ASC) USING BTREE,
  INDEX `FK709eickf3kc0dujx3ub9i7btf`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK1re40cjegsfvw58xrkdp6bac6` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FK709eickf3kc0dujx3ub9i7btf` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart_items
-- ----------------------------
INSERT INTO `cart_items` VALUES (2, 3, 2, 1);
INSERT INTO `cart_items` VALUES (3, 5, 3, 1);
INSERT INTO `cart_items` VALUES (6, 1, 1, 2);
INSERT INTO `cart_items` VALUES (7, 1, 3, 2);
INSERT INTO `cart_items` VALUES (11, 10, 3, 3);
INSERT INTO `cart_items` VALUES (12, 5, 1, 3);

-- ----------------------------
-- Table structure for order_items
-- ----------------------------
DROP TABLE IF EXISTS `order_items`;
CREATE TABLE `order_items`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `price` decimal(10, 2) NOT NULL,
  `quantity` int NOT NULL,
  `order_id` bigint NULL DEFAULT NULL,
  `product_id` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKbioxgbv59vetrxe0ejfubep1w`(`order_id` ASC) USING BTREE,
  INDEX `FKocimc7dtr037rh4ls4l95nlfi`(`product_id` ASC) USING BTREE,
  CONSTRAINT `FKbioxgbv59vetrxe0ejfubep1w` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKocimc7dtr037rh4ls4l95nlfi` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_items
-- ----------------------------
INSERT INTO `order_items` VALUES (1, 4999.00, 1, 1, 1);
INSERT INTO `order_items` VALUES (2, 11999.00, 3, 1, 2);
INSERT INTO `order_items` VALUES (3, 1299.00, 4, 1, 3);
INSERT INTO `order_items` VALUES (4, 11999.00, 3, 2, 2);
INSERT INTO `order_items` VALUES (5, 1299.00, 2, 2, 3);
INSERT INTO `order_items` VALUES (6, 11999.00, 3, 3, 2);
INSERT INTO `order_items` VALUES (7, 1299.00, 2, 3, 3);
INSERT INTO `order_items` VALUES (8, 11999.00, 3, 4, 2);
INSERT INTO `order_items` VALUES (9, 1299.00, 2, 4, 3);
INSERT INTO `order_items` VALUES (10, 11999.00, 3, 5, 2);
INSERT INTO `order_items` VALUES (11, 1299.00, 2, 5, 3);
INSERT INTO `order_items` VALUES (12, 11999.00, 3, 6, 2);
INSERT INTO `order_items` VALUES (13, 1299.00, 2, 6, 3);
INSERT INTO `order_items` VALUES (14, 11999.00, 3, 7, 2);
INSERT INTO `order_items` VALUES (15, 1299.00, 2, 7, 3);
INSERT INTO `order_items` VALUES (16, 4999.00, 10, 8, 1);
INSERT INTO `order_items` VALUES (17, 1299.00, 10, 8, 3);
INSERT INTO `order_items` VALUES (18, 11999.00, 9, 8, 2);

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `total_amount` decimal(10, 2) NOT NULL,
  `address_id` bigint NULL DEFAULT NULL,
  `user_id` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `FKhlglkvf5i60dv6dn397ethgpt`(`address_id` ASC) USING BTREE,
  INDEX `FK32ql8ubntj5uh44ph9659tiih`(`user_id` ASC) USING BTREE,
  CONSTRAINT `FK32ql8ubntj5uh44ph9659tiih` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKhlglkvf5i60dv6dn397ethgpt` FOREIGN KEY (`address_id`) REFERENCES `addresses` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (1, '2025-12-17 12:03:09.328056', 'PAID', 46192.00, 1, 1);
INSERT INTO `orders` VALUES (2, '2025-12-17 12:35:37.879325', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (3, '2025-12-17 12:35:42.020422', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (4, '2025-12-17 12:35:42.183600', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (5, '2025-12-17 12:35:42.330094', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (6, '2025-12-17 12:35:42.471933', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (7, '2025-12-17 12:40:07.485359', 'PAID', 38595.00, 3, 3);
INSERT INTO `orders` VALUES (8, '2025-12-17 12:42:10.593848', 'PAID', 170971.00, 3, 3);

-- ----------------------------
-- Table structure for products
-- ----------------------------
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `end_time` datetime(6) NOT NULL,
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `miaosha_price` decimal(10, 2) NOT NULL,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `price` decimal(10, 2) NOT NULL,
  `start_time` datetime(6) NOT NULL,
  `stock` int NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of products
-- ----------------------------
INSERT INTO `products` VALUES (1, '苹果手机秒杀', '2025-12-18 19:20:08.000000', 'https://images.pexels.com/photos/788946/pexels-photo-788946.jpeg', 4999.00, 'iPhone 15', 5999.00, '2025-12-16 19:20:08.000000', 0);
INSERT INTO `products` VALUES (2, '苹果笔记本秒杀', '2025-12-18 19:20:08.000000', 'https://images.pexels.com/photos/18105/pexels-photo.jpg', 11999.00, 'MacBook Pro', 13999.00, '2025-12-16 19:20:08.000000', 0);
INSERT INTO `products` VALUES (3, '苹果耳机秒杀', '2025-12-18 19:20:08.000000', 'https://images.pexels.com/photos/788946/pexels-photo-788946.jpeg', 1299.00, 'AirPods Pro', 1999.00, '2025-12-16 19:20:08.000000', 1);

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `UKr43af9ap4edm43mmtq01oddj6`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, '123456', '13800000001', 'alice');
INSERT INTO `users` VALUES (2, '123456', '13800000002', 'bob');
INSERT INTO `users` VALUES (3, '123456', '123', 'a');

SET FOREIGN_KEY_CHECKS = 1;
