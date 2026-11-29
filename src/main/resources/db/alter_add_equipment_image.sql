-- 设备展示图片及扫码上传：线上数据库执行一次
ALTER TABLE `le_equipment`
    ADD COLUMN `image_url` VARCHAR(1024) NULL COMMENT '设备展示图片 OSS URL' AFTER `manufacturer`;
