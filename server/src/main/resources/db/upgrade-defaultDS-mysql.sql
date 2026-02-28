ALTER TABLE `function_id_config` CHANGE COLUMN `function_status` `function_status` bigint NULL COMMENT '功能启用状态';

ALTER TABLE `white_list_management` ADD COLUMN `phone_number` varchar(255) NULL COMMENT '脱敏的号码';

ALTER TABLE `face_to_face_session` ADD COLUMN `session_type` varchar(255) NULL DEFAULT '0' COMMENT '会话类型';

ALTER TABLE `user_model_set` ADD COLUMN `is_personal_model` tinyint(1) NULL COMMENT '历史业务问题，此字段只给前端用，不作存储。';

CREATE TABLE `sms_template` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`type` varchar(255) NULL COMMENT '短信类型',
`template_id` varchar(255) NULL COMMENT '模版ID',
`template_content` varchar(4000) NULL COMMENT '模版内容',
PRIMARY KEY (`id`)
) COMMENT='短信模版表';

CREATE TABLE `sms_send_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`model_id` varchar(255) NULL COMMENT '模版ID',
`user_id` varchar(255) NULL COMMENT '用户ID',
`phone` varchar(255) NULL COMMENT '手机号码',
PRIMARY KEY (`id`)
) COMMENT='短信发送记录';

CREATE INDEX `entityIndex1_a44a2c2` ON `face_to_face_session`(`created_time`);

CREATE INDEX `entityIndex2_a44a2c2` ON `face_to_face_session`(`user_id`);

CREATE INDEX `entityIndex1_4c2bfd1` ON `session_content`(`created_time`);

CREATE INDEX `entityIndex2_4c2bfd1` ON `session_content`(`session_id`);

