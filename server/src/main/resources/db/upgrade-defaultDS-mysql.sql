ALTER TABLE `sound_bridges_loginlog` ADD COLUMN `login_phone` varchar(255) NULL COMMENT '登录人手机号';

CREATE TABLE `session_content_a_i` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`content` varchar(4000) NULL COMMENT '内容',
`type` varchar(255) NULL COMMENT '消息类型',
`media_url` varchar(255) NULL COMMENT '媒体文件',
`is_user` tinyint(1) NULL COMMENT '是否当前用户',
`duration` varchar(255) NULL COMMENT '时间',
`size` varchar(255) NULL COMMENT '文件大小',
`user_id` varchar(255) NULL COMMENT '用户id',
`is_guiding` tinyint(1) NULL COMMENT '是否引导语',
`guide` varchar(255) NULL COMMENT '引导语',
`answer` varchar(255) NULL COMMENT '标准答案',
PRIMARY KEY (`id`)
) COMMENT='ai会话列表';

CREATE TABLE `ai_prompts_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`questions` varchar(255) NULL COMMENT '问题',
`prompts` varchar(255) NULL COMMENT '提示语',
PRIMARY KEY (`id`)
);

CREATE TABLE `self_directed_practice_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`type` varchar(255) NULL COMMENT '训练类型',
`name` varchar(4000) NULL COMMENT '名称',
`pinyin` varchar(4000) NULL COMMENT '拼音示意',
`feedback` varchar(4000) NULL COMMENT '系统反馈文案',
`pic_url` mediumtext NULL COMMENT '图片地址',
`score` bigint NULL COMMENT '得分',
`status` varchar(255) NULL COMMENT '状态',
`phrase_type` varchar(255) NULL COMMENT '词组类型',
PRIMARY KEY (`id`)
) COMMENT='自主练习配置表';

CREATE TABLE `new_call_identifier` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`ph` varchar(255) NULL COMMENT '手机号',
`call_identifier` varchar(255) NULL COMMENT '唯一标识',
`party` varchar(255) NULL COMMENT '类型',
PRIMARY KEY (`id`)
) COMMENT='记录';

CREATE TABLE `video_business_cards_setting` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`template_id` varchar(255) NULL COMMENT '关联视频名片配置表模板id',
`phone` varchar(255) NULL COMMENT '用户手机号加密',
`phone_str` varchar(255) NULL COMMENT '用户手机号脱敏',
`user_id` varchar(255) NULL COMMENT '用户的userId',
`display_name` varchar(255) NULL COMMENT '用户的昵称',
PRIMARY KEY (`id`)
) COMMENT='视频名片设置表';

CREATE TABLE `video_business_cards_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`template_id` varchar(255) NULL COMMENT '模板ID',
`template_content` varchar(4000) NULL COMMENT '模板内容',
`status` varchar(255) NULL COMMENT '模板状态',
`template_url` varchar(255) NULL COMMENT '模板图片url',
PRIMARY KEY (`id`)
) COMMENT='视频名片配置表';

CREATE TABLE `guaranteed_delivery_msg_setting` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`template_id` varchar(255) NULL COMMENT '关联必达模板配置表',
`phone` varchar(255) NULL COMMENT '用户手机号加密',
`phone_str` varchar(255) NULL COMMENT '用户手机号脱敏',
`user_id` varchar(255) NULL COMMENT '用户的userId',
`display_name` varchar(255) NULL COMMENT '用户的昵称',
PRIMARY KEY (`id`)
) COMMENT='必达消息设置表';

CREATE TABLE `guaranteed_delivery_msg_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`template_id` varchar(255) NULL COMMENT '模板id',
`template_content` varchar(4000) NULL COMMENT '模板内容',
`status` varchar(255) NULL COMMENT '模板状态',
PRIMARY KEY (`id`)
) COMMENT='必达消息模板配置表';

CREATE TABLE `new_call_subscriptions` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`phone_str` varchar(255) NULL COMMENT '手机号',
`open_time` datetime NULL COMMENT '开通时间',
`open_status_str` varchar(255) NULL COMMENT '开通状态',
PRIMARY KEY (`id`)
) COMMENT='新通话业务订购表';

CREATE TABLE `single_session_mapping` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`content_id` bigint NULL COMMENT '会话id',
`uuid` varchar(255) NULL,
PRIMARY KEY (`id`)
) COMMENT='会话内容关联表';

CREATE TABLE `session_content` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`content` varchar(4000) NULL COMMENT '内容',
`type` varchar(255) NULL COMMENT '消息类型',
`media_url` varchar(255) NULL COMMENT '媒体文件',
`is_user` tinyint(1) NULL COMMENT '是否当前用户',
`duration` varchar(255) NULL COMMENT '时间',
`edited_text` varchar(4000) NULL COMMENT '编辑过的文字',
`size` varchar(255) NULL COMMENT '文件大小',
`title` varchar(255) NULL,
PRIMARY KEY (`id`)
) COMMENT='会话具体内容';

