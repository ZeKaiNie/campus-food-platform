CREATE DATABASE IF NOT EXISTS campus_food DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE campus_food;

CREATE TABLE IF NOT EXISTS user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(50),
    role VARCHAR(20) NOT NULL COMMENT 'STUDENT or ADMIN',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS dish (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    description TEXT,
    image_url VARCHAR(500),
    like_count INT DEFAULT 0,
    dislike_count INT DEFAULT 0,
    hot_score INT DEFAULT 0,
    canteen VARCHAR(50) NOT NULL COMMENT '器美食堂/令雅食堂/品正食堂',
    create_by BIGINT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS wish (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    like_count INT DEFAULT 0,
    create_by BIGINT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS vote (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dish_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    type VARCHAR(20) NOT NULL COMMENT 'LIKE or DISLIKE',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_dish_user (dish_id, user_id)
);

CREATE TABLE IF NOT EXISTS wish_like (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    wish_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_wish_user (wish_id, user_id)
);

INSERT INTO user (username, password, nickname, role) VALUES
('student', '$2b$12$MEpg17Yj2bFL.kcI3/FCGO4zuxG.ZwCgOHUBzcvgL1we1ofhUj0Om', '小明', 'STUDENT'),
('admin', '$2b$12$MEpg17Yj2bFL.kcI3/FCGO4zuxG.ZwCgOHUBzcvgL1we1ofhUj0Om', '王经理', 'ADMIN');

INSERT INTO dish (name, price, description, image_url, like_count, dislike_count, hot_score, canteen, create_by) VALUES
-- 器美食堂（位于教学楼附近，以川味为主）
('红烧肉', 15.00, '肥而不腻，入口即化，经典家常菜', 'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400', 45, 3, 87, '器美食堂', 2),
('麻婆豆腐', 8.00, '麻辣鲜香，豆腐嫩滑，川菜经典', 'https://images.unsplash.com/photo-1585032226656-759b368d7246?w=400', 28, 8, 48, '器美食堂', 2),
('水煮肉片', 18.00, '肉片嫩滑，麻辣鲜香，川味招牌', 'https://images.unsplash.com/photo-1512058564366-18510be2db19?w=400', 35, 5, 65, '器美食堂', 2),
('回锅肉', 14.00, '肥瘦相间，干香可口，下饭绝配', 'https://images.unsplash.com/photo-1527477396000-e27163b481c2?w=400', 40, 2, 78, '器美食堂', 2),
-- 令雅食堂（位于宿舍区，各地风味）
('宫保鸡丁', 12.00, '鲜香微辣，花生酥脆，下饭神器', 'https://images.unsplash.com/photo-1525351484163-7529414344d8?w=400', 38, 5, 71, '令雅食堂', 2),
('糖醋排骨', 18.00, '酸甜可口，色泽红亮，老少皆宜', 'https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400', 52, 2, 102, '令雅食堂', 2),
('番茄炒蛋', 6.00, '简单美味，营养均衡，最受欢迎', 'https://images.unsplash.com/photo-1482049016688-2d3e1b311543?w=400', 65, 1, 129, '令雅食堂', 2),
('可乐鸡翅', 16.00, '甜咸适口，鸡翅酥烂，年轻人最爱', 'https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400', 41, 4, 78, '令雅食堂', 2),
-- 品正食堂（位于图书馆旁，精品小炒）
('清蒸鲈鱼', 22.00, '鱼肉鲜嫩，清蒸保留原味，营养丰富', 'https://images.unsplash.com/photo-1512058564366-18510be2db19?w=400', 48, 1, 95, '品正食堂', 2),
('蒜蓉西兰花', 7.00, '清爽健康，蒜香浓郁，减脂首选', 'https://images.unsplash.com/photo-1540420773420-3366772e4994?w=400', 33, 2, 64, '品正食堂', 2),
('凉拌黄瓜', 4.00, '清爽解腻，开胃小菜，夏日必备', 'https://images.unsplash.com/photo-1540420773420-3366772e4994?w=400', 22, 2, 42, '品正食堂', 2),
('香菇滑鸡', 13.00, '鸡肉嫩滑，香菇鲜美，清淡养生', 'https://images.unsplash.com/photo-1525351484163-7529414344d8?w=400', 30, 3, 57, '品正食堂', 2);

INSERT INTO wish (title, description, like_count, create_by) VALUES
('韩式炸鸡', '希望食堂能推出韩式炸鸡，配上啤酒酱和蜂蜜芥末酱', 28, 1),
('酸菜鱼', '想念家乡的酸菜鱼，希望食堂能引进这道菜', 35, 1),
('寿司拼盘', '日本料理区可以做一些简单的寿司和饭团', 19, 1),
('牛肉拉面', '西北风味的牛肉拉面，汤头要浓，牛肉要厚', 42, 1),
('榴莲酥', '甜点区可以加入榴莲酥，满足榴莲爱好者的需求', 15, 1),
('小龙虾', '夏天到了，希望能有麻辣小龙虾，配啤酒绝了', 56, 1);
