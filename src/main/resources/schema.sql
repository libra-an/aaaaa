-- =============================================
-- Schema Cleanup Script
-- Mục đích: Xóa toàn bộ dữ liệu cũ trước khi insert dữ liệu mới
-- Lưu ý: Script này KHÔNG xóa cấu trúc bảng, chỉ xóa dữ liệu
-- =============================================

SET FOREIGN_KEY_CHECKS = 0;

-- Xóa dữ liệu từ các bảng (giữ nguyên cấu trúc)
-- Thứ tự xóa: Từ bảng con đến bảng cha để tránh lỗi foreign key

-- 1. Xóa bảng trung gian và bảng phụ thuộc nhiều khóa ngoại
TRUNCATE TABLE user_badges;
TRUNCATE TABLE user_tags;
TRUNCATE TABLE post_tags;
TRUNCATE TABLE post_media;
TRUNCATE TABLE reports;
TRUNCATE TABLE shares;
TRUNCATE TABLE notifications;
TRUNCATE TABLE likes;
TRUNCATE TABLE comments;
TRUNCATE TABLE followers;
TRUNCATE TABLE sessions;
TRUNCATE TABLE activity_logs;
TRUNCATE TABLE point_transactions;

-- 2. Xóa bảng chính
TRUNCATE TABLE posts;
TRUNCATE TABLE users;

-- 3. Xóa bảng tham chiếu
TRUNCATE TABLE specializations;
TRUNCATE TABLE tags;
TRUNCATE TABLE badges;
TRUNCATE TABLE majors;
TRUNCATE TABLE courses;
TRUNCATE TABLE campuses;

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================