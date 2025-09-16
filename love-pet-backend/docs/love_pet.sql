/*
 Navicat Premium Dump SQL

 Source Server         : localhost-mysql
 Source Server Type    : MySQL
 Source Server Version : 80037 (8.0.37)
 Source Host           : localhost:3306
 Source Schema         : love_pet

 Target Server Type    : MySQL
 Target Server Version : 80037 (8.0.37)
 File Encoding         : 65001

 Date: 06/06/2025 00:12:16
*/
-- 创建数据库
CREATE DATABASE IF NOT EXISTS love_pet CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE love_pet;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;
-- ----------------------------
-- Table structure for t_breed
-- ----------------------------
DROP TABLE IF EXISTS `t_breed`;
CREATE TABLE `t_breed`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '品种名称',
  `category_id` bigint NULL DEFAULT NULL COMMENT '所属分类ID（如猫、狗）',
  `size_id` bigint NULL DEFAULT NULL COMMENT '体型分类ID（如大型、中型、小型）',
  `temperament` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性格特征',
  `care_level` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '护理难度',
  `lifespan` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '平均寿命',
  `beginner` tinyint NULL DEFAULT 0 COMMENT '是否适合新手（0否 1是）',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品种图片URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '品种简介',
  `characteristics` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '主要特征',
  `care_tip` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '护理建议',
  `health_note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '健康说明',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '宠物品种百科表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_breed
-- ----------------------------
INSERT INTO `t_breed` VALUES (1, '英国短毛猫', 1, 3, '温和友善', '简单', '12-17年', 1, 'https://img95.699pic.com/photo/50155/2515.jpg_wh860.jpg', '性格温和，适应能力强，是很好的家庭伴侣猫。', '英国短毛猫拥有圆润的体型和厚实的被毛，性格温和稳重，不会过分粘人，独立性较强。它们适应能力很强，能够很好地适应各种生活环境。', '[\"每周梳毛2-3次，换毛期需要每天梳理\",\"定期清洁耳朵和眼部\",\"控制饮食，避免过度肥胖\",\"提供足够的运动空间\"]', '注意预防肥胖症和心脏病，定期体检很重要。', 0, '2025-06-05 21:03:50', '2025-06-05 21:31:03');
INSERT INTO `t_breed` VALUES (2, '金毛寻回犬', 2, 4, '友善活泼', '中等', '10-12年', 0, 'https://th.bing.com/th/id/OIP.94k8y3P8bLyqGT3CpzbrigAAAA?r=0&rs=1&pid=ImgDetMain', '性格友善，智商很高，是优秀的家庭犬和工作犬。', '金毛寻回犬性格温和友善，对人类特别是儿童非常有耐心。它们智商很高，学习能力强，容易训练。需要大量的运动和社交。', '[\"每天需要1-2小时的运动\",\"每周梳毛3-4次，换毛期每天梳理\",\"定期洗澡，保持清洁\",\"提供充足的社交机会\"]', '容易患髋关节发育不良和眼部疾病，需要定期检查。', 0, '2025-06-05 21:33:09', '2025-06-05 21:44:10');
INSERT INTO `t_breed` VALUES (3, '布偶猫', 1, 5, '温顺粘人', '简单', '12-15年', 1, 'https://th.bing.com/th/id/OIP.mhrJJv8g-a_HOJ5ehtwtUgHaEo?r=0&rs=1&pid=ImgDetMain', '拥有美丽的蓝眼睛和柔软的长毛，性格非常温顺', '布偶猫以其美丽的外表和温顺的性格而闻名。它们非常粘人，喜欢跟随主人，被称为\"小狗猫\"。拥有半长毛和迷人的蓝眼睛。', '[\"每天梳毛，防止毛发打结\",\"定期修剪指甲\",\"保持室内环境清洁\",\"提供高质量的猫粮\"]', '注意预防肥厚性心肌病和多囊肾病。', 0, '2025-06-05 21:35:30', '2025-06-05 21:37:02');
INSERT INTO `t_breed` VALUES (4, '泰迪犬', 2, 3, '活泼聪明', '中等', '12-15年', 1, 'https://th.bing.com/th/id/OIP.s0qjY90AIU7zJVIot3hOuAHaE7?r=0&rs=1&pid=ImgDetMain', '小巧可爱，智商很高，是很受欢迎的伴侣犬', '泰迪犬实际上是贵宾犬的一种美容造型。它们聪明活泼，学习能力强，不掉毛，适合对毛发过敏的家庭。', '[\"定期美容修剪\",\"每天梳毛保持造型\",\"适量运动，避免过度\",\"注意口腔卫生\"]', '容易患髌骨脱位和眼部疾病，需要定期检查。', 0, '2025-06-05 21:36:52', '2025-06-05 21:43:55');

-- ----------------------------
-- Table structure for t_carousel
-- ----------------------------
DROP TABLE IF EXISTS `t_carousel`;
CREATE TABLE `t_carousel`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `picture` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片URL',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '轮播图信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_carousel
-- ----------------------------
INSERT INTO `t_carousel` VALUES (1, '专业的宠物护理知识', '为您的爱宠提供最专业、最全面的护理指导', 'https://th.bing.com/th/id/OIP.BQPPAejzOxNqttS3UJMhGAHaE8?r=0&rs=1&pid=ImgDetMain', 0, '2025-06-05 15:07:46', '2025-06-05 18:58:18');
INSERT INTO `t_carousel` VALUES (2, '丰富的品种百科', '了解各种宠物品种的特点和护理要点', 'https://www.lieb.cn/zb_users/upload/2024/06/20240626144935_57107.jpeg', 0, '2025-06-05 15:17:22', '2025-06-05 18:58:52');
INSERT INTO `t_carousel` VALUES (3, '活跃的交流社区', '与千万宠物爱好者分享养宠心得', 'https://th.bing.com/th/id/OIP.TKWYq41SSzruqE7teNb9kgHaE7?r=0&rs=1&pid=ImgDetMain', 0, '2025-06-05 15:17:48', '2025-06-05 18:59:28');

-- ----------------------------
-- Table structure for t_category
-- ----------------------------
DROP TABLE IF EXISTS `t_category`;
CREATE TABLE `t_category`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类编码',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图标',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '分类描述',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类类型（文章article、帖子post、宠物pet）',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '通用分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_category
-- ----------------------------
INSERT INTO `t_category` VALUES (1, 'cat', '猫咪', '😸', NULL, 'pet', 0, '2025-06-05 19:26:20', '2025-06-05 19:26:20');
INSERT INTO `t_category` VALUES (2, 'dog', '狗狗', '🐶', NULL, 'pet', 0, '2025-06-05 19:26:51', '2025-06-05 19:26:51');
INSERT INTO `t_category` VALUES (3, 'small', '小型', NULL, '体重通常在10kg以下的宠物', 'size', 0, '2025-06-05 19:32:07', '2025-06-05 19:32:07');
INSERT INTO `t_category` VALUES (4, 'medium', '中型', NULL, '体重通常在10-25kg之间的宠物', 'size', 0, '2025-06-05 19:32:39', '2025-06-05 19:32:39');
INSERT INTO `t_category` VALUES (5, 'large', '大型', NULL, '体重通常在25kg以上的宠物', 'size', 0, '2025-06-05 19:32:49', '2025-06-05 19:32:49');
INSERT INTO `t_category` VALUES (6, 'prevention', '疾病预防', '🛡️', '预防宠物疾病的相关知识和方法', 'article', 0, '2025-06-05 19:38:01', '2025-06-05 19:38:01');
INSERT INTO `t_category` VALUES (7, 'treatment', '治疗护理', '💊', '宠物疾病治疗和护理相关内容', 'article', 0, '2025-06-05 19:38:28', '2025-06-05 19:38:28');
INSERT INTO `t_category` VALUES (8, 'emergency', '急救知识', '🚨', '宠物急救处理方法和注意事项', 'article', 0, '2025-06-05 19:38:53', '2025-06-05 19:38:53');
INSERT INTO `t_category` VALUES (9, 'checkup', '健康检查', '🔍', '宠物定期健康检查相关内容', 'article', 0, '2025-06-05 19:39:21', '2025-06-05 19:39:21');
INSERT INTO `t_category` VALUES (10, 'experience', '养宠经验', '📝', '分享养宠心得和经验', 'post', 0, '2025-06-05 19:43:13', '2025-06-05 19:43:13');
INSERT INTO `t_category` VALUES (11, 'question', '求助问答', '❓', '寻求帮助和解答疑问', 'post', 0, '2025-06-05 19:43:34', '2025-06-05 19:43:34');
INSERT INTO `t_category` VALUES (12, 'show', '萌宠展示', '📸', '展示可爱的宠物照片和视频', 'post', 0, '2025-06-05 19:43:50', '2025-06-05 19:43:50');
INSERT INTO `t_category` VALUES (13, 'health', '健康咨询', '🏥', '宠物健康相关的咨询和讨论', 'post', 0, '2025-06-05 19:44:06', '2025-06-05 19:44:06');
INSERT INTO `t_category` VALUES (14, 'training', '训练交流', '🎯', '宠物训练方法和技巧交流', 'post', 0, '2025-06-05 19:44:25', '2025-06-05 19:44:25');

-- ----------------------------
-- Table structure for t_category_item
-- ----------------------------
DROP TABLE IF EXISTS `t_category_item`;
CREATE TABLE `t_category_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `category_id` bigint NOT NULL COMMENT '分类ID，关联t_category表',
  `item_id` bigint NOT NULL COMMENT '项目ID（如帖子ID、文章ID等）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '分类与具体内容项的关联关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_category_item
-- ----------------------------
INSERT INTO `t_category_item` VALUES (1, 1, 1);
INSERT INTO `t_category_item` VALUES (2, 3, 1);
INSERT INTO `t_category_item` VALUES (3, 1, 2);
INSERT INTO `t_category_item` VALUES (4, 3, 2);
INSERT INTO `t_category_item` VALUES (5, 1, 3);
INSERT INTO `t_category_item` VALUES (6, 3, 3);
INSERT INTO `t_category_item` VALUES (9, 1, 5);
INSERT INTO `t_category_item` VALUES (10, 5, 5);
INSERT INTO `t_category_item` VALUES (11, 2, 6);
INSERT INTO `t_category_item` VALUES (12, 3, 6);

-- ----------------------------
-- Table structure for t_comment
-- ----------------------------
DROP TABLE IF EXISTS `t_comment`;
CREATE TABLE `t_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '评论用户ID',
  `post_id` bigint NOT NULL COMMENT '关联帖子ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '帖子评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_comment
-- ----------------------------

-- ----------------------------
-- Table structure for t_health_article
-- ----------------------------
DROP TABLE IF EXISTS `t_health_article`;
CREATE TABLE `t_health_article`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文章标题',
  `category_id` bigint NULL DEFAULT NULL COMMENT '分类ID',
  `summary` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '内容摘要',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片URL',
  `views` int NULL DEFAULT 0 COMMENT '浏览量',
  `read_time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '预计阅读时间（如：5分钟）',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文章内容',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '健康护理文章表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_health_article
-- ----------------------------

-- ----------------------------
-- Table structure for t_like
-- ----------------------------
DROP TABLE IF EXISTS `t_like`;
CREATE TABLE `t_like`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '点赞类型（pet、post）',
  `item_id` bigint NOT NULL COMMENT '被点赞的对象ID',
  `user_id` bigint NOT NULL COMMENT '点赞用户ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '点赞记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_like
-- ----------------------------

-- ----------------------------
-- Table structure for t_pet
-- ----------------------------
DROP TABLE IF EXISTS `t_pet`;
CREATE TABLE `t_pet`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '所属用户ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '宠物名字',
  `breed_id` bigint NULL DEFAULT NULL COMMENT '宠物品种ID',
  `age` int NULL DEFAULT NULL COMMENT '年龄（单位：年）',
  `gender` tinyint NULL DEFAULT NULL COMMENT '性别（0：女，1：男）',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '宠物头像URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '宠物简介',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '状态（approved：已审核，pending：待审核，rejected：已拒绝）',
  `views` int NULL DEFAULT 0 COMMENT '浏览量',
  `photos` text COMMENT '宠物照片列表（JSON格式存储）',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '宠物信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_pet
-- ----------------------------

-- ----------------------------
-- Table structure for t_picture
-- ----------------------------
DROP TABLE IF EXISTS `t_picture`;
CREATE TABLE `t_picture`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属类型（文章article、帖子post、宠物pet）',
  `item_id` bigint NOT NULL COMMENT '对应项ID',
  `url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片URL',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '图片资源表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_picture
-- ----------------------------

-- ----------------------------
-- Table structure for t_post
-- ----------------------------
DROP TABLE IF EXISTS `t_post`;
CREATE TABLE `t_post`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '发帖用户ID',
  `category_id` bigint NULL DEFAULT NULL COMMENT '帖子分类ID',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'public' COMMENT '状态（approved：已审核，pending：待审核，rejected：已拒绝）',
  `views` int NULL DEFAULT 0 COMMENT '浏览量',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '帖子内容',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户交流帖子表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_post
-- ----------------------------

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_account` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户账号',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `email` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱地址',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号码',
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像URL',
  `password` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'active' COMMENT '账号状态(active/forbidden)',
  `role` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'user' COMMENT '角色（user/admin）',
  `is_deleted` tinyint NULL DEFAULT 0 COMMENT '是否删除（0：未删除，1：已删除）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'admin', '管理员', 'hpojhg0@163.com', '16612341582', 'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/avatar01.jpg', 'a1b96396fb63f7cc8e7a79e2f5b49507', 'active', 'admin', 0, '2025-06-05 13:11:55', '2025-06-05 22:08:50');
INSERT INTO `t_user` VALUES (2, 'zhangsan', '张三', 'h87875a0@gmail.com', '16654789874', 'https://qimuovo-picgo.oss-cn-guangzhou.aliyuncs.com/note/avatar01.jpg', 'a1b96396fb63f7cc8e7a79e2f5b49507', 'active', 'user', 0, '2025-06-05 13:50:49', '2025-06-05 22:09:00');

SET FOREIGN_KEY_CHECKS = 1;