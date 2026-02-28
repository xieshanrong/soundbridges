/* 实体表 */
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


CREATE TABLE `white_list_management` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`phone` varchar(255) NULL COMMENT '加密的号码',
`function_config_id` bigint NULL,
`status` varchar(255) NULL COMMENT '启用状态',
`phone_number` varchar(255) NULL COMMENT '脱敏的号码',
PRIMARY KEY (`id`)
) COMMENT='试验田白名单管理';


CREATE TABLE `function_id_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`function_id` varchar(255) NULL COMMENT '功能ID',
`function_name` varchar(255) NULL COMMENT '功能名称',
`function_status` bigint NULL COMMENT '功能启用状态',
PRIMARY KEY (`id`)
) COMMENT='功能ID配置';


CREATE TABLE `blessing_shard_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`template_id` bigint NULL COMMENT '模版ID',
PRIMARY KEY (`id`)
) COMMENT='祝福语分享记录表';


CREATE TABLE `sound_general_model` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`task_id` varchar(255) NULL COMMENT '任务id',
`model_id` varchar(255) NULL COMMENT '模型id',
`name` varchar(255) NULL COMMENT '模型名称',
`finish_time` varchar(255) NULL COMMENT '结束时间',
`wer` varchar(255) NULL COMMENT '准确率',
PRIMARY KEY (`id`)
) COMMENT='通用模型表';


CREATE TABLE `sound_training_data` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`upload_id` bigint NULL COMMENT '记录表id',
`content_id` varchar(255) NULL COMMENT '内容ID',
`userid` varchar(255) NULL COMMENT '用户ID',
PRIMARY KEY (`id`)
) COMMENT='通用模型训练数据';


CREATE TABLE `user_enrollment_failure_list` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`activity_id` bigint NULL COMMENT '活动 ID',
`user_name` varchar(255) NULL COMMENT '用户真实姓名',
`user_phone` varchar(255) NULL COMMENT '用户手机号',
`user_id_number` varchar(255) NULL COMMENT '用户身份证号',
`dense_user_id_number` varchar(255) NULL COMMENT '脱敏用户身份证',
`dense_user_name` varchar(255) NULL COMMENT '脱敏用户名',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机号码',
PRIMARY KEY (`id`)
) COMMENT='用户报名白名单失败记录表';


CREATE TABLE `user_enrollment_whitelist` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`phone` varchar(255) NULL COMMENT '手机号',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机号',
`dense_user_name` varchar(255) NULL COMMENT '脱敏姓名',
`user_name` varchar(255) NULL COMMENT '姓名',
PRIMARY KEY (`id`)
) COMMENT='用户报名白名单记录表';


CREATE TABLE `activity_statistics` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`statistic_date` date NULL COMMENT '统计日期',
`statistics_begin_time` datetime NULL COMMENT '统计数据起始时间',
`statistics_end_time` datetime NULL COMMENT '统计数据结束时间',
`activity_participant_num` bigint NULL COMMENT '参与活动用户数',
`completed_num20` bigint NULL COMMENT '跟读20句-完成用户数',
`rewards_issued_count8` bigint NULL COMMENT '下发20句-8元奖励次数',
`completed_num70` bigint NULL COMMENT '跟读70句-完成用户数',
`rewards_issued_count20` bigint NULL COMMENT '下发70句-20元奖励次数',
`completed_num170` bigint NULL COMMENT '跟读170句-完成用户数',
`rewards_issued_count40` bigint NULL COMMENT '下发170句-40元奖励次数',
`model_training_start_num` bigint NULL COMMENT '开始训练模型人数',
`model_training_completed_num` bigint NULL COMMENT '模型训练完成人数',
`task_onlock_num2` bigint NULL COMMENT '解锁任务二用户数',
`task_completed_num2` bigint NULL COMMENT '完成任务二用户数',
`task_reward_issued_count2` bigint NULL COMMENT '下发任务二奖励金数量',
`blessing_generation_user_num` bigint NULL COMMENT '祝福语总生成人数',
`blessing_generation_count` bigint NULL COMMENT '祝福语总生成次数',
`blessing_share_user_num` bigint NULL COMMENT '祝福语分享人数（去重）',
`blessing_share_count` bigint NULL COMMENT '祝福语总分享次数',
`blessing_check_count` bigint NULL COMMENT '祝福语总查看次数',
`inviter_user_num` bigint NULL COMMENT '发出邀请的用户数',
`invitation_sent_count` bigint NULL COMMENT '用户发出邀请的次数',
`inviter_registered_num` bigint NULL COMMENT '通过邀请卡片进来注册成功的新用户总数',
`inviter_unfinished_num` bigint NULL COMMENT '被邀请人处于「未完成」状态的数量',
`inviter_finished_num` bigint NULL COMMENT '被邀请人处于「已完成」状态的数量',
`inviter_reward_count10` bigint NULL COMMENT '邀请人-10元奖励下发数量',
`activity_statistics_type` varchar(255) NULL COMMENT '活动统计类型',
`blessing_temp_generate_count1` bigint NULL COMMENT '祝福语-模版1生成次数',
`blessing_temp_share_count1` bigint NULL COMMENT '祝福语-模版1分享次数',
`blessing_temp_generate_count2` bigint NULL COMMENT '祝福语-模版2生成次数',
`blessing_temp_share_count2` bigint NULL COMMENT '祝福语-模版2分享次数',
`blessing_temp_generate_count3` bigint NULL COMMENT '祝福语-模版3生成次数',
`blessing_temp_share_count3` bigint NULL COMMENT '祝福语-模版3分享次数',
`blessing_temp_generate_coun4` bigint NULL COMMENT '祝福语-模版4生成次数',
`blessing_temp_share_count4` bigint NULL COMMENT '祝福语-模版4分享次数',
`blessing_temp_generate_count5` bigint NULL COMMENT '祝福语-模版5生成次数',
`blessing_temp_share_count5` bigint NULL COMMENT '祝福语-模版5分享次数',
`blessing_temp_generate_count6` bigint NULL COMMENT '祝福语-模版6生成次数',
`blessing_temp_share_count6` bigint NULL COMMENT '祝福语-模版6分享次数',
`blessing_temp_generate_count7` bigint NULL COMMENT '祝福语-模版7生成次数',
`blessing_temp_share_count7` bigint NULL COMMENT '祝福语-模版7分享次数',
`blessing_temp_generate_count8` bigint NULL COMMENT '祝福语-模版8生成次数',
`blessing_temp_share_count8` bigint NULL COMMENT '祝福语-模版8分享次数',
PRIMARY KEY (`id`)
) COMMENT='活动统计表--含曝光、参与、奖励、留存等指标';


CREATE TABLE `sound_task_detail_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`activity_id` bigint NULL COMMENT '活动ID',
`task_id` bigint NULL COMMENT '任务项配置ID',
`task_text` text NULL COMMENT '任务文本',
`task_code` varchar(255) NULL COMMENT '任务编码',
`status` varchar(255) NULL COMMENT '状态',
`sort_order` bigint NULL COMMENT '顺序',
`type` varchar(255) NULL COMMENT '类型，0-任务配置，1-活动规则，2-常见问题',
`group_title` varchar(255) NULL COMMENT '分组标题',
PRIMARY KEY (`id`)
) COMMENT='活动任务配置详情表';


CREATE TABLE `user_cancel_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NOT NULL COMMENT '注销用户Id',
`user_name` varchar(255) NULL COMMENT '注销用户名',
`phone` varchar(255) NOT NULL COMMENT '用户手机号',
`register_time` datetime NULL COMMENT '首次注册时间',
`cancel_time` datetime NOT NULL COMMENT '注销时间',
`cancel_source` varchar(255) NULL COMMENT '注销渠道',
`cancel_reason` varchar(255) NULL COMMENT '注销原因',
`is_re_register` varchar(255) NOT NULL DEFAULT '0' COMMENT '是否已重注册',
`re_rregister_user_id` varchar(255) NULL COMMENT '重注册后的新用户ID',
PRIMARY KEY (`id`)
) COMMENT='用户注销记录表';


CREATE TABLE `registration` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`userid` varchar(255) NULL COMMENT '用户id',
`dense_number` varchar(255) NULL COMMENT '脱敏信息',
`user_number` varchar(255) NULL COMMENT '用户号',
PRIMARY KEY (`id`)
) COMMENT='注册表';


CREATE TABLE `asr_multi_model_data` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`uuid` varchar(255) NULL,
`text` varchar(4000) NULL COMMENT '文本',
`status` varchar(255) NULL COMMENT '状态',
PRIMARY KEY (`id`)
) COMMENT='asr模型回调信息记录表';


CREATE TABLE `invite_sound_reward` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`task_id` bigint NULL COMMENT '任务配置详情表ID',
`receive_status` varchar(255) NULL COMMENT '领取状态：0-待领 1-已领 2-已过期',
`reward_time` datetime NULL COMMENT '领取时间',
`expire_time` datetime NULL COMMENT '过期时间',
`amount` bigint NULL DEFAULT 0 COMMENT '金额',
`material_config_id` varchar(255) NULL COMMENT '活动材料配置id',
`ir_id` bigint NULL COMMENT '关联受邀记录id',
`ra_task_id` varchar(255) NULL COMMENT '招募系统任务id',
`ra_material_config_id` varchar(255) NULL COMMENT '招募系统节点id',
PRIMARY KEY (`id`)
) COMMENT='奖励金表';


CREATE TABLE `inviter_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`inviter_user_id` varchar(255) NULL COMMENT '邀请人用户id(发起人)',
`invitee_user_id` varchar(255) NULL COMMENT '受邀人用户id',
`code` varchar(255) NULL COMMENT '邀请码',
`is_anth_claim` tinyint(1) NULL DEFAULT 0 COMMENT '是否认证领奖(受邀人认证通过并领奖)',
`phase_one_results` tinyint(1) NULL COMMENT '阶段一结果(20字跟读)-生成奖励',
`phase_one_claim` tinyint(1) NULL COMMENT '阶段一领取(20字跟读)-领取奖励',
`phase_two_results` tinyint(1) NULL COMMENT '阶段二结果(70字跟读)',
`phase_two_claim` tinyint(1) NULL COMMENT '阶段二领取(70字跟读)',
`phase_three_results` tinyint(1) NULL COMMENT '阶段三结果(170字跟读)',
`phase_three_claim` tinyint(1) NULL COMMENT '阶段三领取(170字跟读)',
`phase_one_id` varchar(255) NULL COMMENT '新春活动阶段一id',
`phase_two_id` varchar(255) NULL COMMENT '新春活动阶段二id',
`phase_three_id` varchar(255) NULL COMMENT '新春活动阶段三id',
`task_id` bigint NULL COMMENT '任务id',
`phase_four_results` tinyint(1) NULL COMMENT '分享结果',
`phase_four_id_claim` tinyint(1) NULL COMMENT '分享领取',
`phase_task_id` bigint NULL COMMENT '分享任务id',
`is_upper_limit` tinyint(1) NULL DEFAULT 0 COMMENT '是否目标上限人员',
PRIMARY KEY (`id`)
) COMMENT='受邀人记录表';


CREATE TABLE `invitation_code_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '生成用户id',
`code` varchar(255) NULL COMMENT '邀请码',
`is_effective` tinyint(1) NULL COMMENT '是否有效',
PRIMARY KEY (`id`)
) COMMENT='邀请码记录表--用于招募志愿者，生成用户记录邀请码';


CREATE TABLE `banner_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`name` varchar(255) NULL COMMENT 'banner名称',
`image_url` varchar(255) NULL COMMENT '图片地址',
`jump_path` varchar(255) NULL COMMENT '跳转路径',
`enable_rule` varchar(255) NULL COMMENT '是否开启规则说明：0-关闭 1-开启',
`rule_content` varchar(255) NULL COMMENT '规则内容',
`enable_promotion` varchar(255) NULL COMMENT '是否开启banner宣传说明：0-关闭 1-开启',
`promotion_content` varchar(255) NULL COMMENT '宣传内容',
`is_active` varchar(255) NULL COMMENT '是否生效：0-失效 1-生效',
`position` varchar(255) NULL COMMENT 'banner图坐标',
`sort_order` bigint NULL COMMENT '排序值',
`enable_whitelist` varchar(255) NULL COMMENT '是否开启白名单：0-关闭 1-开启',
PRIMARY KEY (`id`)
) COMMENT='banner配置表';


CREATE TABLE `feed_back` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`question_type` varchar(255) NULL COMMENT '问题类型',
`opinion` mediumtext NULL COMMENT '反馈意见',
`img` mediumtext NULL COMMENT '图片地址',
PRIMARY KEY (`id`)
) COMMENT='意见反馈表';


CREATE TABLE `sys_dict_item` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id记录操作人',
`dict_group_id` bigint NOT NULL COMMENT '字典分组表id',
`dict_code` varchar(255) NOT NULL COMMENT '字典标识（分组内唯一）',
`dict_value` varchar(255) NOT NULL COMMENT '字典',
`dict_remark` varchar(255) NULL COMMENT '字典说明',
`sort` bigint NULL COMMENT '排序',
PRIMARY KEY (`id`)
) COMMENT='数据字典项表
--用于保存系统配置实际字典数据';


CREATE TABLE `sys_dict_group` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id:记录操作人',
`dict_group_code` varchar(255) NULL COMMENT '字典分组编码',
`dict_group_name` varchar(255) NULL COMMENT '字典分组名称',
`dict_group_remark` varchar(255) NULL COMMENT '字典分组说明',
`dict_group_type` varchar(255) NOT NULL DEFAULT '1' COMMENT '字典分组类型，默认：字典',
PRIMARY KEY (`id`)
) COMMENT='数据字典表
-用于保存系统内系统配置功能
-字典配置内容';


CREATE TABLE `sound_activity_whitelist` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`activity_id` bigint NULL COMMENT '活动id',
`phone_number` varchar(255) NULL COMMENT '手机号码',
PRIMARY KEY (`id`)
) COMMENT='活动白名单表';


CREATE TABLE `sound_notification_personnel_list` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`contact_number` varchar(255) NULL COMMENT '联系号码',
PRIMARY KEY (`id`)
) COMMENT='通知人员表';


CREATE TABLE `sms_verification` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`code` varchar(255) NULL COMMENT '验证码',
`user_id` varchar(255) NULL COMMENT '用户ID',
`status` varchar(255) NULL COMMENT '验证状态，0-待验证 1-已验证 2-已失效',
`send_status` varchar(255) NULL COMMENT '发送状态，0-发送中 1-发送成功 2-发送失败',
`expire_time` datetime NULL COMMENT '过期时间',
`verified_time` datetime NULL COMMENT '验证时间',
`send_time` datetime NULL COMMENT '发送时间',
`type` varchar(255) NULL COMMENT '验证码类型，5g-5g消息；sms-sms',
PRIMARY KEY (`id`)
) COMMENT='验证码表';


CREATE TABLE `review_interactions` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`review_id` bigint NULL COMMENT '回复内容id',
`user_id` varchar(255) NULL COMMENT '用户id',
`reaction` varchar(255) NULL DEFAULT '3' COMMENT '互动类型',
`has_commented` varchar(255) NULL DEFAULT '1' COMMENT '是否已评论,0-已评论，1-未评论',
`comment_text` varchar(255) NULL COMMENT '评论内容',
`feedback_type` varchar(255) NULL COMMENT '反馈类型',
PRIMARY KEY (`id`)
) COMMENT='评分内容互动表';


CREATE TABLE `activity_resource_collection_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '领取用户id',
`activity_resource_id` bigint NULL COMMENT '领取活动资源id',
`claim_status` varchar(255) NULL COMMENT '领取状态，-2:请求接口异常，-1：请求接口失败，5：成功，4：办理失败',
`result_time` datetime NULL COMMENT '结果获取时间(回调或查询)',
`task_id` bigint NULL COMMENT '活动任务id',
`task_stage_id` bigint NULL COMMENT '活动任务环节id',
`channel_no` varchar(255) NULL COMMENT '流水号',
`order_no` varchar(255) NULL COMMENT '订单号',
`sound_reward_id` bigint NULL COMMENT '奖励记录id',
`status_msg` varchar(255) NULL COMMENT '异常信息',
`status` varchar(255) NULL COMMENT '接口办理状态 ：-1:异常，0:失败,1:成功',
`request_parameter` varchar(4000) NULL COMMENT '请求参数',
`response_parameter` varchar(4000) NULL COMMENT '响应参数',
`type` varchar(255) NULL COMMENT '活动类型 1：活动1，2：活动-招募',
`order_callback` varchar(4000) NULL COMMENT '办理结果回调',
PRIMARY KEY (`id`)
) COMMENT='活动资源领取记录表';


CREATE TABLE `task_activity_resource_set` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`task_id` bigint NULL COMMENT '任务id',
`task_stage_id` varchar(255) NULL COMMENT '任务环节id',
`activity_resource_id` varchar(255) NULL COMMENT '活动资源id',
`sort` varchar(255) NULL COMMENT '排序',
PRIMARY KEY (`id`)
) COMMENT='用于每个活动任务可配置的奖励设置，奖励下发的时候用于确认能下发的活动奖励内容，按顺序下发，可调节顺序和新增修改数量等';


CREATE TABLE `activity_resource_allocation` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`channel_code` varchar(255) NULL COMMENT '渠道ID',
`sub_channel_code` varchar(255) NOT NULL COMMENT '子渠道ID',
`sales_id` varchar(255) NOT NULL COMMENT '销售品ID',
`sales_name` varchar(255) NOT NULL COMMENT '销售品名称',
`amount` varchar(255) NOT NULL COMMENT '价格',
`marketing_code` varchar(255) NOT NULL COMMENT '营销活动编码',
`prod_id` varchar(255) NOT NULL COMMENT '组合产品ID',
`prod_name` varchar(255) NOT NULL COMMENT '组合产品名称',
`is_use` varchar(255) NOT NULL DEFAULT '0' COMMENT '是否使用 1：是 0：否',
`start_time` datetime NOT NULL COMMENT '有效开始时间',
`end_time` datetime NOT NULL COMMENT '有效结束时间',
`resource_type` varchar(255) NOT NULL COMMENT '资源类型',
`resource_name` varchar(255) NOT NULL COMMENT '资源名称',
`quantity` bigint NOT NULL COMMENT '数量',
`s_k_u_name` varchar(255) NOT NULL COMMENT 'SKU名称',
`s_k_u_id` varchar(255) NOT NULL COMMENT 'SKUID',
`event_theme` varchar(255) NOT NULL COMMENT '活动主题 （含子主题）',
`remaining_quantity` bigint NOT NULL COMMENT '剩余数量',
`issued_quantity` bigint NOT NULL COMMENT '放数量',
`version` bigint NOT NULL DEFAULT 0 COMMENT '乐观锁版本号，用于库存扣减并发控制，更新时自增1',
PRIMARY KEY (`id`)
) COMMENT='活动资源配置信息
用于调用活动接口使用';


CREATE TABLE `burial_point_infor` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`poin_type` varchar(255) NULL COMMENT '埋点类型',
`record_content` varchar(4000) NULL COMMENT '记录内容',
`remarks1` varchar(255) NULL COMMENT '备注1',
`remarks2` varchar(255) NULL COMMENT '备注2',
`remarks3` varchar(255) NULL COMMENT '备注3',
PRIMARY KEY (`id`)
) COMMENT='埋点信息表';


CREATE TABLE `report_results_main_worst_cases` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`report_results_main_id` bigint NULL COMMENT '报告结果表主表id',
`dimension` varchar(255) NULL COMMENT '问题维度（如\"发音位置\"、\"鼻音\"、\"送气\"等）',
`description` varchar(255) NULL COMMENT '问题详细描述，说明目标发音到识别发音的转变',
`score` decimal(31,2) NULL COMMENT '综合得分（0.0-1.0，越低表示问题越严重）',
`char1` varchar(255) NULL COMMENT '问题音节对应的汉字',
`target` varchar(255) NULL COMMENT '目标发音的声韵母信息',
`recognized` varchar(255) NULL COMMENT '识别结果的声韵母信息',
`file1` varchar(255) NULL COMMENT '音频文件的完整路径',
`text` varchar(255) NULL COMMENT '原始评测目标文本',
`recognized_text` varchar(255) NULL COMMENT '实际识别的文本',
`char_index` bigint NULL COMMENT '该音节在文本中的位置索引',
`voice_evaluation_detailed_id` bigint NULL COMMENT '音频测试结果id',
`description_a_i` varchar(255) NULL COMMENT '问题详细描述，AI接口返回',
PRIMARY KEY (`id`)
) COMMENT='报告结果表-最严重问题案例的详细信息';


CREATE TABLE `report_results_main_dimensions` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`report_results_main_id` bigint NULL COMMENT '报告结果主表id',
`normal_count` bigint NULL COMMENT '正常发音的音节数量',
`normal_avg_score` decimal(31,2) NULL COMMENT '正常发音的平均综合得分（0.0-1.0）',
`deformation_count` bigint NULL COMMENT '变形发音的音节数量',
`deformation_avg_score` decimal(31,2) NULL COMMENT '变形发音的平均综合得分（0.0-1.0）',
`problem_ratio` decimal(31,2) NULL COMMENT '问题占比，即变形发音数量占总数的比例（0.0-1.0）',
`sort` varchar(255) NULL COMMENT '排序',
`dimension` varchar(255) NULL COMMENT '维度信息',
PRIMARY KEY (`id`)
) COMMENT='报告结果统计维度对象表
各维度统计对象
标记报告详细数据';


CREATE TABLE `report_results_main` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`status` varchar(255) NULL COMMENT '响应状态，成功为 \"completed\"',
`total_chars` bigint NULL COMMENT '总共分析的音节数量',
`type` varchar(255) NULL COMMENT '发音问题类型',
`user_id` varchar(255) NULL COMMENT '用户id',
`reading_material_category_id` bigint NULL COMMENT '材料文本id',
`name` varchar(255) NULL COMMENT '报告名称-自动生成',
`report_score` decimal(31,2) NULL COMMENT '报告得分',
PRIMARY KEY (`id`)
) COMMENT='报告结果表-主表
标记用户和材料信息';


CREATE TABLE `timbre_synthesis_whitelist` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_phone` varchar(255) NULL COMMENT '手机号码',
`is_enable` varchar(255) NULL DEFAULT '1' COMMENT '是否启用',
PRIMARY KEY (`id`)
) COMMENT='音色合成白名单';


CREATE TABLE `voice_evaluation_detailed` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`pychar` varchar(255) NULL COMMENT '目标汉字。',
`target_initial` varchar(255) NULL COMMENT '目标声母。',
`target_initial_score` decimal(31,2) NULL COMMENT '目标声母的置信度得分。',
`target_final` varchar(255) NULL COMMENT '目标韵母。',
`target_final_score` decimal(31,2) NULL COMMENT '目标韵母的置信度得分。',
`target_tone` varchar(255) NULL COMMENT '目标声调（数字 1-5）。',
`target_tone_score` decimal(31,2) NULL COMMENT '目标声调的置信度得分。',
`predicted_initial` varchar(255) NULL COMMENT '实际发音识别出的声母。',
`predicted_initial_score` decimal(31,2) NULL COMMENT '预测声母的置信度得分。',
`predicted_final` varchar(255) NULL COMMENT '实际发音识别出的韵母。',
`predicted_final_score` decimal(31,2) NULL COMMENT '	预测韵母的置信度得分。',
`predicted_tone` varchar(255) NULL COMMENT '实际发音识别出的声调。',
`predicted_tone_score` decimal(31,2) NULL COMMENT '预测声调的置信度得分。',
`initial_score` decimal(31,2) NULL COMMENT '声母综合得分（0.0 - 1.0）。',
`final_score` decimal(31,2) NULL COMMENT '韵母综合得分（0.0 - 1.0）。',
`tone_score` decimal(31,2) NULL COMMENT '声调综合得分（0.0 - 1.0）。',
`overall_score` decimal(31,2) NULL COMMENT '整体综合得分（0.0 - 1.0）。',
`read_record_id` bigint NULL COMMENT '材料记录id',
`user_id` varchar(255) NULL COMMENT '用户id',
PRIMARY KEY (`id`)
) COMMENT='语音测评 (单字/单句统一版) 逐字解析结果详情，拼音评分信息';


CREATE TABLE `blessing_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`template_id` bigint NULL COMMENT '模板ID',
`audio_id` varchar(255) NULL COMMENT '用户录音ID',
`audio_blessing_url` mediumtext NULL COMMENT '合成后的祝福音频URL',
`h5_url` mediumtext NULL COMMENT '生成的H5页面链接',
`has_shared` varchar(255) NULL DEFAULT '0' COMMENT '是否已分享',
`open_count` bigint NULL COMMENT '分享后被打开次数（不去重）',
`has_rewarded` tinyint(1) NULL DEFAULT 0 COMMENT '是否已发奖励金',
`expired_time` datetime NULL COMMENT 'H5页面过期时间',
`nick_name` text NULL COMMENT '用户昵称',
`has_expired` tinyint(1) NULL DEFAULT 0 COMMENT '是否失效',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机号码',
PRIMARY KEY (`id`)
) COMMENT='zsj-祝福制作记录表';


CREATE TABLE `sound_reward` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`task_id` bigint NULL COMMENT '任务配置详情表ID',
`receive_status` varchar(255) NULL COMMENT '领取状态：0-待领 1-已领 2-已过期',
`reward_time` datetime NULL COMMENT '领取时间',
`expire_time` datetime NULL COMMENT '过期时间',
`amount` bigint NULL COMMENT '金额',
`material_config_id` varchar(255) NULL COMMENT '活动材料配置id',
`material_id` varchar(255) NULL COMMENT '跟读材料id',
PRIMARY KEY (`id`)
) COMMENT='招募活动奖励金表';


CREATE TABLE `blessing_template` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`template_name` varchar(255) NULL COMMENT '模板名称',
`cover_img_url` mediumtext NULL COMMENT '模板封面图片URL',
`content` varchar(255) NULL COMMENT '模板对应的固定祝福文案',
`is_enabled` varchar(255) NULL DEFAULT '1' COMMENT '控制模板是否对用户可见',
`sort` varchar(255) NULL COMMENT '排序',
`cover_img_bg_url` varchar(255) NULL COMMENT '模板背景图',
`template_name1` varchar(255) NULL COMMENT '名称2',
`sort_page_img` varchar(255) NULL COMMENT '对应小程序图片顺序',
PRIMARY KEY (`id`)
) COMMENT='zsj-祝福模板表';


CREATE TABLE `sound_user_subtask` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`task_id` bigint NULL COMMENT '任务ID',
`status` varchar(255) NULL COMMENT '状态',
`material_config_id` varchar(255) NULL COMMENT '任务材料配置id',
`material_id` varchar(255) NULL COMMENT '跟读材料id',
PRIMARY KEY (`id`)
) COMMENT='用户子任务表';


CREATE TABLE `user_blessing_prompt` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户uuid',
`expire_time` datetime NULL COMMENT '过期时间',
`task_id` bigint NULL COMMENT '任务Id',
`type` varchar(255) NULL COMMENT '提示类型',
PRIMARY KEY (`id`)
) COMMENT='zsj-用户祝福提示表';


CREATE TABLE `sound_material_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`activity_id` bigint NULL COMMENT '活动ID',
`task_id` bigint NULL COMMENT '任务项配置ID',
`status` varchar(255) NULL COMMENT '状态',
`reward_amount` varchar(255) NULL COMMENT '奖励金额',
`aea_prod_name` varchar(255) NULL COMMENT '奖励配置产品名称',
`quantity` bigint NULL COMMENT '数量',
`user_id` varchar(255) NULL COMMENT '用户ID',
`material_name` varchar(255) NULL COMMENT '材料名称',
`material_pic` varchar(255) NULL COMMENT '材料图片',
`remaining_quantity` bigint NULL COMMENT '剩余数量',
`activity_resource_allocation_id` bigint NULL COMMENT '活动奖励配置id',
`issued_quantity` bigint NULL COMMENT '已下发数量',
`sort_order` bigint NULL COMMENT '排序',
`display_amount` varchar(255) NULL COMMENT '显示金额',
`claim_times` bigint NULL COMMENT '领取次数',
`sub_name` varchar(255) NULL COMMENT '副名称',
`version` bigint NOT NULL DEFAULT 0 COMMENT '乐观锁版本号，用于库存扣减并发控制，更新时自增1',
PRIMARY KEY (`id`)
) COMMENT='活动任务材料配置表';


CREATE TABLE `user_enrollment` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户uuid',
`activity_id` bigint NULL COMMENT '活动 ID',
`user_name` varchar(255) NULL COMMENT '用户真实姓名',
`user_phone` varchar(255) NULL COMMENT '用户手机号',
`user_id_number` varchar(255) NULL COMMENT '用户身份证号',
`img_url` mediumtext NULL COMMENT '残疾证图片地址',
`registration_status` varchar(255) NULL DEFAULT '4' COMMENT '报名状态',
`submission_time` datetime NULL COMMENT '报名提交时间',
`reason` varchar(255) NULL COMMENT '审核不通过原因',
`is_read` tinyint(1) NULL DEFAULT 0 COMMENT '是否已阅读细则',
`exp_time` datetime NULL COMMENT '活动过期时间',
`verify` varchar(255) NULL DEFAULT '0' COMMENT '校验',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机',
`dense_user_id_number` varchar(255) NULL COMMENT '脱敏用户身份证',
`dense_user_name` varchar(255) NULL COMMENT '脱敏用户名',
`is_delete` varchar(255) NULL DEFAULT '0' COMMENT '是否删除，0-否；1-是',
`is_whitelist` varchar(255) NULL DEFAULT '0' COMMENT '是否白名单，0-否；1-是',
PRIMARY KEY (`id`)
) COMMENT='zsj-用户报名记录表';


CREATE TABLE `sound_task_config` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`activity_id` bigint NULL COMMENT '活动ID',
`task_title` varchar(255) NULL COMMENT '任务标题',
`subtitle` varchar(255) NULL COMMENT '副标题',
`task_code` varchar(255) NULL COMMENT '任务编码',
`task_status` varchar(255) NULL COMMENT '任务状态',
`sort_order` bigint NULL COMMENT '顺序',
`prompt_rich_text` text NULL COMMENT '提示富文本',
`is_personal` varchar(255) NULL DEFAULT '0' COMMENT '是否专属',
`pic` varchar(255) NULL COMMENT '任务图片',
`total_amount` varchar(255) NULL COMMENT '任务获取总金额',
`total_quantity` bigint NULL COMMENT '任务总数量',
`received_quantity` bigint NULL COMMENT '已领数量',
`previous_task_id` bigint NULL COMMENT '上一任务id',
PRIMARY KEY (`id`)
) COMMENT='活动任务项配置表';


CREATE TABLE `sound_activity` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`title` varchar(255) NULL COMMENT '活动标题',
`subtitle` varchar(255) NULL COMMENT '副标题',
`time_text` varchar(255) NULL COMMENT '活动时间文本',
`start_time` datetime NULL COMMENT '活动开始时间',
`end_time` datetime NULL COMMENT '活动结束时间',
`prompt_rich_text` mediumtext NULL COMMENT '提示富文本',
`status` varchar(255) NULL DEFAULT '0' COMMENT '活动状态',
`end_time_text` varchar(255) NULL COMMENT '活动结束时间文本',
`url` varchar(255) NULL COMMENT '活动图片url',
`registration_end_time` datetime NULL COMMENT '活动报名截止时间',
`registration_start_time` datetime NULL COMMENT '活动报名开始时间',
`event_privacy_policy` mediumtext NULL COMMENT '活动隐私协议',
`whitelist_enabled` varchar(255) NULL DEFAULT '0' COMMENT '是否开启白名单，（1:是，0:否）',
PRIMARY KEY (`id`)
) COMMENT='活动表';


CREATE TABLE `call_phone` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`type` varchar(255) NULL COMMENT '类型',
`phone` varchar(255) NULL COMMENT '电话号码',
PRIMARY KEY (`id`)
) COMMENT='无障碍通话号码表';


CREATE TABLE `message_token` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`expire_time` datetime NULL COMMENT '过期时间',
`mes_token` varchar(255) NULL COMMENT 'token',
`type` varchar(255) NULL COMMENT 'middleNum-中间号；newCall-新通话',
PRIMARY KEY (`id`)
) COMMENT='5g消息token';


CREATE TABLE `collection_progress` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`userid` varchar(255) NULL COMMENT '用户id',
`cur_progress` bigint NULL COMMENT '200、600、1000',
`status` varchar(255) NULL DEFAULT '0' COMMENT '状态',
PRIMARY KEY (`id`)
) COMMENT='模型训练采集进度';


CREATE TABLE `middle_call_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`num_a` varchar(255) NULL COMMENT '号码a',
`num_b` varchar(255) NULL COMMENT '号码b',
`num_x` varchar(255) NULL COMMENT '中间号',
`remarks` varchar(255) NULL COMMENT '备注',
`model_id` varchar(255) NULL COMMENT '模型id',
`call_id` varchar(255) NULL COMMENT '唯一id',
`ringing_time` varchar(255) NULL COMMENT '振铃时间',
`pick_up_time` varchar(255) NULL COMMENT '摘机时间',
`hang_up_time` varchar(255) NULL COMMENT '挂机时间',
`call_event` varchar(255) NULL COMMENT '通话事件',
PRIMARY KEY (`id`)
) COMMENT='中间号记录表';


CREATE TABLE `secondary_num_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`num` varchar(255) NULL COMMENT '记录num',
PRIMARY KEY (`id`)
) COMMENT='二次号记录表';


CREATE TABLE `qr_code_share` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`session_id` varchar(255) NULL COMMENT '会话id',
`is_share` varchar(255) NULL COMMENT '是否分享',
`share_url` text NULL COMMENT '分享地址',
`is_disconnect` varchar(255) NULL COMMENT '分享人是否断开',
`is_eexpired` varchar(255) NULL COMMENT '是否过期',
`uuid` varchar(255) NULL COMMENT '用户id',
PRIMARY KEY (`id`)
) COMMENT='二维码分享记录表';


CREATE TABLE `face_to_face_session` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`extra` varchar(255) NULL COMMENT '拓展内容',
`user_id` varchar(255) NULL COMMENT '用户id',
`session_type` varchar(255) NULL DEFAULT '0' COMMENT '会话类型',
INDEX `entityIndex1_a44a2c2`(`created_time`),
INDEX `entityIndex2_a44a2c2`(`user_id`),
PRIMARY KEY (`id`)
) COMMENT='面对面会话表——yt';


CREATE TABLE `user_setting` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`set_face_to_face_as_home` bigint NULL COMMENT '设置面对面为首页',
`auto_play_sound` bigint NULL COMMENT '自动放音',
`user_id` varchar(255) NULL COMMENT '用户id',
PRIMARY KEY (`id`)
) COMMENT='用户设置';


CREATE TABLE `quick_cate_content` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`content` varchar(255) NULL COMMENT '内容',
`cate_id` bigint NULL COMMENT '分类id',
PRIMARY KEY (`id`)
) COMMENT='快捷用语分组内容表';


CREATE TABLE `quick_cate` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`cate_name` varchar(255) NULL COMMENT '分类名称',
`create_u_id` varchar(255) NULL COMMENT '创建人id',
PRIMARY KEY (`id`)
) COMMENT='快捷用语分组表';


CREATE TABLE `call_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`num_a` varchar(255) NULL COMMENT '号码a',
`num_b` varchar(255) NULL COMMENT '号码b',
`listener` tinyint NULL DEFAULT 0 COMMENT '0: a为听障, 1: b为听障',
`call_id` varchar(255) NULL COMMENT '呼叫ID，呼叫唯一标识',
`is_add` tinyint NULL DEFAULT 0 COMMENT '是否收到添加',
`num_x` varchar(255) NULL COMMENT '中间号X',
`model_id` varchar(255) NULL COMMENT '模型id',
PRIMARY KEY (`id`)
) COMMENT='中间号绑定表';


CREATE TABLE `catalog_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`name` varchar(255) NULL COMMENT '目录名称',
`parent_id` bigint NULL COMMENT '父目录ID',
`full_path` varchar(255) NULL COMMENT '完整路径',
`level` tinyint NULL COMMENT '目录层级: 1-模块目录, 2-录制时间目录, 3-上传时间目录',
`module_name` varchar(255) NULL COMMENT '模块名称',
`user_id` varchar(255) NULL COMMENT 'userId',
`cloud_disk_parent_id` varchar(255) NULL COMMENT '云盘父目录ID',
`catalog_id` varchar(255) NULL COMMENT '目录ID',
INDEX `index01_83ce263`(`user_id`),
PRIMARY KEY (`id`)
) COMMENT='目录记录表';


CREATE TABLE `novel_chapter_read` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`novel_chapters_id` bigint NULL COMMENT '小说章节id',
`read_node` bigint NULL COMMENT '已读当前节点',
`is_read_all` varchar(255) NULL COMMENT '是否全部',
`is_shadowing` varchar(255) NULL COMMENT '是否跟读',
`frequency` bigint NULL DEFAULT 0 COMMENT '录制次数',
PRIMARY KEY (`id`)
) COMMENT='已读小说章节记录--用户记录';


CREATE TABLE `novel_content` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`content` varchar(255) NULL COMMENT '内容',
`content_role` varchar(255) NULL COMMENT '内容角色',
`role_name` varchar(255) NULL COMMENT '角色名称',
`is_read` varchar(255) NULL COMMENT '是否录制',
`sort` varchar(255) NULL COMMENT '排序',
`chapter_id` bigint NULL COMMENT '章节id',
`pinyin` varchar(255) NULL COMMENT '内容拼音',
PRIMARY KEY (`id`)
) COMMENT='小说内容表 -新增小说跟读内容';


CREATE TABLE `novel_chapters` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`chapter_name` varchar(255) NULL COMMENT '章节名称',
`chapter_several` varchar(255) NULL COMMENT '第几章',
`sort` varchar(255) NULL COMMENT '排序',
`chapter_id` bigint NULL COMMENT '小说id',
PRIMARY KEY (`id`)
) COMMENT='小说章节记录表-新增小说跟读内容';


CREATE TABLE `user_model_set` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`model_name` varchar(255) NULL COMMENT '模型名称',
`model_id` varchar(255) NULL COMMENT '模型id',
`is_use` varchar(255) NULL DEFAULT '1' COMMENT '是否使用',
`training_data_volume` bigint NULL COMMENT '训练数据量',
`training_model` varchar(255) NULL COMMENT '训练模型',
`viewed` tinyint(1) NULL COMMENT '是否已查看训练结果',
`accuracy_rate` varchar(255) NULL COMMENT '准确率',
`start_time` date NULL COMMENT '训练开始时间',
`task_id` varchar(255) NULL COMMENT '任务id',
`type` varchar(255) NULL COMMENT '类型，1-为活动训练，其他',
`is_personal_model` tinyint(1) NULL COMMENT '历史业务问题，此字段只给前端用，不作存储。',
PRIMARY KEY (`id`)
) COMMENT='用户模型设置表，用于设置用户个人模型配置';


CREATE TABLE `material_record_frequency` (
`id` bigint NOT NULL COMMENT '主键',
`created_by` varchar(255) NULL COMMENT '创建者',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`material_id` bigint NULL COMMENT '内容id',
`frequency` bigint NULL COMMENT '次数',
`user_id` varchar(255) NULL COMMENT '用户id',
`updated_by` varchar(255) NULL COMMENT '更新者',
`record_duration` bigint NULL DEFAULT 0 COMMENT '录制时长',
`target_id` bigint NULL COMMENT '小说Id',
`highest_score` decimal(31,2) NULL COMMENT '当前人当前材料句子最高分数-需要跟新维护',
`filename` varchar(255) NULL COMMENT '最新文件名',
`score_status` varchar(255) NULL COMMENT '最新评分状态',
`recognized_text` varchar(255) NULL COMMENT '最新实际识别文本',
`read_record_id` bigint NULL COMMENT '最新视频跟读-文件上传材料记录id',
`reread` varchar(255) NOT NULL DEFAULT '0' COMMENT '重读  null/0为首次；1：重读；2：非重读',
PRIMARY KEY (`id`)
) COMMENT='分类内容录制频率次数_yt';


CREATE TABLE `cloud_disk_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`token` varchar(255) NULL,
`start_time` datetime NULL COMMENT '授权时间',
`expire_time` datetime NULL COMMENT '过期时间',
`uuid` varchar(255) NULL COMMENT '唯一票据',
PRIMARY KEY (`id`)
) COMMENT='云盘授权记录表';


CREATE TABLE `video_warring_tip` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`select` tinyint(1) NULL DEFAULT 1 COMMENT '是否勾选转存',
`start_time` datetime NULL COMMENT '三天内不开始时间提醒',
`expire_time` datetime NULL COMMENT '过期时间',
PRIMARY KEY (`id`)
) COMMENT='视频跟读-上传操作表';


CREATE TABLE `self_directedpracticerecord` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`record_attachment_url` mediumtext NULL COMMENT '录制文件',
`txt` varchar(4000) NULL COMMENT '文字',
`catalog_id` varchar(255) NULL COMMENT '云盘返回id',
PRIMARY KEY (`id`)
) COMMENT='自主练习记录表';


CREATE TABLE `file_upload_record` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`userid` varchar(255) NULL COMMENT '用户id',
`file_url` varchar(4000) NULL COMMENT '文件地址',
`file_content` varchar(255) NULL COMMENT '文件内容',
`content_id` varchar(255) NULL COMMENT '内容ID',
`fraction` decimal(31,2) NULL COMMENT '分数-模型返回的分数-每条的分数',
`file_size` varchar(255) NULL COMMENT '文件大小',
`file_duration` varchar(255) NULL COMMENT '文件时长',
PRIMARY KEY (`id`)
) COMMENT='视频跟读-文件上传记录表';


CREATE TABLE `text_to_speech_recording` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`uuid` varchar(255) NULL COMMENT '转换唯一ID',
`voice` mediumtext NULL COMMENT '语音内容',
INDEX `index01_4d29d4b`(`uuid`),
PRIMARY KEY (`id`)
) COMMENT='文字转语音记录表';


CREATE TABLE `agreement` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_agent` mediumtext NULL COMMENT '用户协议',
`privacy_agreement` mediumtext NULL COMMENT '隐私协议',
`privacy_abstract` mediumtext NULL COMMENT '隐私协议摘要',
`personal_information_list` mediumtext NULL COMMENT '个人信息明细清单',
`third_party_information_list` mediumtext NULL COMMENT '第三方信息共享清单',
`btn_video_or_audio` varchar(255) NULL DEFAULT '1' COMMENT '音视频按钮控制',
`children_privacy` mediumtext NULL COMMENT '儿童隐私政策',
PRIMARY KEY (`id`)
) COMMENT='协议配置表';


CREATE TABLE `session_content_a_i` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`content` varchar(4000) NULL COMMENT '内容',
`type` varchar(255) NULL COMMENT '消息类型',
`media_url` varchar(4000) NULL COMMENT '媒体文件',
`is_user` tinyint(1) NULL COMMENT '是否当前用户',
`duration` varchar(255) NULL COMMENT '时间',
`size` varchar(255) NULL COMMENT '文件大小',
`user_id` varchar(255) NULL COMMENT '用户id',
`is_guiding` tinyint(1) NULL COMMENT '是否引导语',
`guide` varchar(255) NULL COMMENT '引导语',
`answer` varchar(255) NULL COMMENT '标准答案',
`img` varchar(255) NULL COMMENT '封面图',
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
) COMMENT='ai陪练配置';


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
`sentence_type` varchar(255) NULL COMMENT '句子类型',
`article_type` varchar(255) NULL COMMENT '文章类型',
`title` varchar(4000) NULL COMMENT '标题',
`content` mediumtext NULL COMMENT '内容',
`poem_content_list` text NULL COMMENT '古诗内容列表',
PRIMARY KEY (`id`)
) COMMENT='自主练习配置表';


CREATE TABLE `new_call_identifier` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`ph` varchar(255) NULL COMMENT '订购号',
`call_identifier` varchar(255) NULL COMMENT '唯一标识',
`party` varchar(255) NULL COMMENT '类型',
`audio_atream_url` varchar(255) NULL COMMENT '音频流',
`other_ph` varchar(255) NULL COMMENT '对方手机号',
`translate_id` varchar(255) NULL COMMENT '订购者翻译id',
`other_translate_id` varchar(255) NULL COMMENT '对方翻译ID',
`video_app_stream_url` varchar(255) NULL,
`audio_app_stream_url` varchar(255) NULL,
`other_video_app_stream_url` varchar(255) NULL,
`other_audio_app_stream_url` varchar(255) NULL,
`control_application_url` varchar(255) NULL,
`other_control_application_url` varchar(255) NULL,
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
`template_content` varchar(255) NULL COMMENT '模板内容',
`status` varchar(255) NULL COMMENT '模板状态',
`template_url` varchar(255) NULL COMMENT '列表模板图片url',
`pre_template_url` mediumtext NULL COMMENT '预览模板图片url',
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
`template_content` varchar(255) NULL COMMENT '模板内容',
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
`expiration_date` varchar(255) NULL COMMENT '过期时间',
`direction` tinyint NULL DEFAULT 0 COMMENT '0-自系统，1-定制',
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
`title` varchar(255) NULL COMMENT '主题',
`audio_u_uid` varchar(255) NULL COMMENT '文字转语音',
`operation_type` varchar(255) NULL COMMENT '操作类型',
`session_id` bigint NULL COMMENT '会话id',
`user_id` varchar(255) NULL COMMENT '用户id',
`modal_id` varchar(255) NULL COMMENT '用户模型id',
INDEX `entityIndex1_4c2bfd1`(`created_time`),
INDEX `entityIndex2_4c2bfd1`(`session_id`),
PRIMARY KEY (`id`)
) COMMENT='会话具体内容';


CREATE TABLE `user_waring` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL,
`expire_time` datetime NULL COMMENT '过期时间',
PRIMARY KEY (`id`)
) COMMENT='用户提示';


CREATE TABLE `material_detail` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`material_name` varchar(255) NULL COMMENT '跟读材料名称',
`category_id` bigint NULL,
`content` varchar(255) NULL COMMENT '内容',
`pinyin` varchar(255) NULL COMMENT '内容拼音(带音符)纠正拼音错误，|分割',
PRIMARY KEY (`id`)
) COMMENT='分类内容';


CREATE TABLE `reading_material_category` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`material_name` varchar(255) NOT NULL COMMENT '跟读材料名称',
`category` varchar(255) NOT NULL DEFAULT '0' COMMENT '分类',
`cover1` mediumtext NULL COMMENT '视频朗读封面',
`cover2` mediumtext NULL COMMENT '材料详情封面',
`cover3` mediumtext NULL COMMENT '全部材料封面',
`create_user_id` varchar(255) NULL COMMENT '自定义的创建人uid(拥有人的数据)',
`material_config_id` bigint NULL COMMENT '任务材料配置id',
PRIMARY KEY (`id`)
) COMMENT='分类';


CREATE TABLE `sound_bridges_temp_token` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`user_name` varchar(255) NULL COMMENT '用户名称',
`token` varchar(255) NULL COMMENT '用户登录应用临时token',
`exp_time` datetime NULL COMMENT '过期时间',
`login_type` varchar(255) NULL COMMENT '登录类型',
`login_browser` varchar(255) NULL COMMENT '浏览器',
`login_operating_system` varchar(255) NULL COMMENT ' 操作系统',
`login_staus` varchar(255) NULL COMMENT '登录状态：1最新登录，0旧登录',
PRIMARY KEY (`id`)
) COMMENT='临时token表';


CREATE TABLE `sound_bridges_action_records` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户id',
`type` varchar(255) NULL COMMENT '操作类型',
`log_content` mediumtext NULL COMMENT '日志详情内容',
PRIMARY KEY (`id`)
) COMMENT='系统操作日志';


CREATE TABLE `sound_bridges_loginlog` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户userIDID',
`user_name` varchar(255) NULL COMMENT '登录用户账号',
`display_name` varchar(255) NULL COMMENT '登录用户名称',
`login_time` datetime NULL COMMENT '登录用户时间',
`login_status` varchar(255) NULL COMMENT '登录状态',
`login_phone` varchar(255) NULL COMMENT '登录人手机号',
PRIMARY KEY (`id`)
) COMMENT='系统登录日志表';


CREATE TABLE `lcap_resource_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`uuid` varchar(255) NULL COMMENT '唯一标识',
`name` varchar(255) NOT NULL COMMENT '资源路径，如/test/api',
`description` varchar(255) NULL COMMENT '资源描述',
`type` varchar(255) NULL COMMENT '资源类型',
`client_type` varchar(255) NULL COMMENT '端标识',
PRIMARY KEY (`id`)
) COMMENT='资源实体。该表的数据是新建组件后，系统自动上报的。name字段对应资源路径。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_permission_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`uuid` varchar(255) NULL COMMENT '唯一标识',
`name` varchar(255) NOT NULL COMMENT '权限名称',
`description` varchar(255) NULL COMMENT '权限描述',
PRIMARY KEY (`id`)
) COMMENT='权限实体。新增角色的同时要一般需要绑定角色对应的权限。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_role_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`uuid` varchar(255) NULL COMMENT '唯一标识',
`name` varchar(255) NOT NULL COMMENT '角色名',
`description` varchar(255) NULL COMMENT '角色描述',
`role_status` tinyint(1) NULL DEFAULT 1 COMMENT '角色状态，可配置true启用，false禁用。',
`editable` tinyint(1) NULL DEFAULT 1 COMMENT '系统字段，请勿修改。web新增为可编辑true，ide新增为不可编辑false。',
PRIMARY KEY (`id`)
) COMMENT='用户与角色关联实体。操作该表可完成为角色添加成员、移除角色成员等。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_user_role_mapping_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NOT NULL COMMENT '用户唯一ID',
`role_id` bigint NOT NULL COMMENT '角色唯一ID',
`user_name` varchar(255) NULL COMMENT '用户名',
`source` varchar(255) NULL COMMENT '用户来源',
PRIMARY KEY (`id`)
) COMMENT='用户与角色关联实体。操作该表可完成为角色添加成员、移除角色成员等。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_per_res_mapping_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`permission_id` bigint NOT NULL COMMENT '权限唯一ID',
`resource_id` bigint NOT NULL COMMENT '资源唯一ID',
PRIMARY KEY (`id`)
) COMMENT='权限与资源的关联实体。一组权限会包含若干资源路径，权限对应角色。为角色绑定移除资源需操作该表。默认字段不允许改动，可新增字段。';


CREATE TABLE `lcap_role_per_mapping_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`role_id` bigint NOT NULL COMMENT '角色唯一ID',
`permission_id` bigint NOT NULL COMMENT '权限唯一ID',
PRIMARY KEY (`id`)
) COMMENT='角色权限关联实体。新增角色一般需要新增角色对应的权限。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_user_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`user_id` varchar(255) NOT NULL COMMENT '第三方登录方式唯一id；普通登录使用userName+source作为userId',
`user_name` varchar(255) NOT NULL COMMENT '普通登录用户名，类似账号的概念',
`password` varchar(255) NULL COMMENT '普通登录密码，密码建议加密存储。第三方登录不会存储密码',
`phone` varchar(255) NULL COMMENT '手机号',
`email` varchar(255) NULL COMMENT '邮箱',
`display_name` varchar(255) NULL COMMENT '展示的名称',
`status` varchar(255) NULL DEFAULT 'Normal' COMMENT '状态，标识当前用户的状态是什么',
`source` varchar(255) NOT NULL DEFAULT 'Normal' COMMENT '当前条用户数据来自哪个用户源，如普通登录、微信登录',
`direct_leader_id` varchar(255) NULL COMMENT '直属主管',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机号码',
`openid` varchar(255) NULL COMMENT '微信标识',
`pro_picture_url` varchar(255) NULL COMMENT '头像地址',
`inside_user` varchar(255) NULL DEFAULT '0' COMMENT '是否是内部用户',
UNIQUE INDEX `userIdIndex_2f099cd`(`user_id`) COMMENT '用户ID索引',
PRIMARY KEY (`id`)
) COMMENT='制品应用的用户实体。
1 实体名称不允许改动
2 默认生成的字段不允许改动
3 可新增自定义字段（避免设置为非空且无默认值）';


CREATE TABLE `lcap_department_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`name` varchar(255) NULL COMMENT '部门名称',
`dept_id` varchar(255) NULL COMMENT '部门标识',
`parent_dept_id` varchar(255) NULL COMMENT '父部门标识',
UNIQUE INDEX `deptIdIndex_53c7682`(`dept_id`) COMMENT '部门标识索引',
PRIMARY KEY (`id`)
) COMMENT='部门实体。新增部门的同时一般需要指定上一级部门。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_user_dept_mapping_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`user_id` varchar(255) NULL COMMENT '用户ID',
`dept_id` varchar(255) NULL COMMENT '部门标识',
`is_dept_leader` bigint NULL DEFAULT 0 COMMENT '是否是部门主管',
PRIMARY KEY (`id`)
) COMMENT='用户与部门关联实体。操作该表可完成为部门添加用户、移除部门用户等。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_row_rule_item_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`data_permission_id` bigint NULL COMMENT '所属数据权限ID',
`property_name` varchar(255) NULL COMMENT '实体的属性名',
`comparison` varchar(255) NULL COMMENT '实体属性与被比较项之间的比较符',
`values` text NULL COMMENT '被比较项的字面量',
`values_type` varchar(255) NULL COMMENT '字面量取值类型',
INDEX `dataPermissionIdIndex_852ba54`(`data_permission_id`) COMMENT '数据权限ID索引',
PRIMARY KEY (`id`)
) COMMENT='数据行权限规则实体。操作该表可设置自定义的行权限数据规则。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_column_rule_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`data_permission_id` bigint NULL COMMENT '所属数据权限ID',
`property_name` varchar(255) NULL COMMENT '实体的属性名',
`column_rule_type` varchar(255) NULL COMMENT '列权限规则',
INDEX `dataPermissionIdIndex_e9626cc`(`data_permission_id`) COMMENT '数据权限ID索引',
PRIMARY KEY (`id`)
) COMMENT='数据列权限规则实体。操作该表可设置属性列权限读写规则。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_entity_meta_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`entity_name` varchar(255) NULL COMMENT '实体名',
`table_name` varchar(255) NULL COMMENT '实体的表名',
`entity_description` varchar(255) NULL COMMENT '实体的描述',
`properties` text NULL COMMENT '属性列表',
INDEX `entityNameIndex_c84736d`(`entity_name`) COMMENT '实体名索引',
PRIMARY KEY (`id`)
) COMMENT='实体元信息实体。记录开启数据权限实体的基本信息。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_logic_meta_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`logic_name` varchar(255) NULL COMMENT '逻辑名',
`return_shape` varchar(255) NULL COMMENT '逻辑返回值形式',
`properties` text NULL COMMENT '属性列表',
`logic_description` varchar(255) NULL COMMENT '逻辑描述',
`is_simple` tinyint(1) NULL DEFAULT 0 COMMENT '是否简单类型',
INDEX `logicNameIndex_a529ef3`(`logic_name`) COMMENT '逻辑名索引',
PRIMARY KEY (`id`)
) COMMENT='逻辑元信息实体。记录开启数据权限逻辑的基本信息。默认生成的字段不允许改动，可新增自定义字段。';


CREATE TABLE `lcap_data_permission_49dec6` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`resource_name` varchar(255) NULL COMMENT '所属实体名或逻辑名',
`resource_type` varchar(255) NULL COMMENT '所属资源类型',
`row_rule_type` varchar(255) NULL COMMENT '行权限类型',
`relation` varchar(255) NULL COMMENT '行权限自定义规则间的逻辑关系',
`role_id` bigint NULL COMMENT '所属角色ID',
INDEX `dataPermissionIndex_70c3cde`(`resource_name`,`resource_type`,`role_id`) COMMENT '数据权限索引',
PRIMARY KEY (`id`)
) COMMENT='数据权限实体。记录开启数据权限实体或逻辑的权限信息。默认生成的字段不允许改动，可新增自定义字段。';


/* 定时任务默认表 */
CREATE TABLE N49DEC57_JOB_DETAILS (
SCHED_NAME varchar(120) NOT NULL,
JOB_NAME varchar(200) NOT NULL,
JOB_GROUP varchar(200) NOT NULL,
DESCRIPTION varchar(250) NULL,
JOB_CLASS_NAME varchar(250) NOT NULL,
IS_DURABLE tinyint(1) NOT NULL,
IS_NONCONCURRENT tinyint(1) NOT NULL,
IS_UPDATE_DATA tinyint(1) NOT NULL,
REQUESTS_RECOVERY tinyint(1) NOT NULL,
JOB_DATA blob NULL,
PRIMARY KEY (JOB_GROUP,SCHED_NAME,JOB_NAME)
);


CREATE TABLE N49DEC57_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
JOB_NAME varchar(200) NOT NULL,
JOB_GROUP varchar(200) NOT NULL,
DESCRIPTION varchar(250) NULL,
NEXT_FIRE_TIME bigint(13) NULL,
PREV_FIRE_TIME bigint(13) NULL,
PRIORITY int NULL,
TRIGGER_STATE varchar(16) NOT NULL,
TRIGGER_TYPE varchar(8) NOT NULL,
START_TIME bigint(13) NOT NULL DEFAULT 0,
END_TIME bigint(13) NULL,
CALENDAR_NAME varchar(200) NULL,
MISFIRE_INSTR smallint(2) NULL,
JOB_DATA blob NULL,
PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_SIMPLE_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
REPEAT_COUNT bigint(7) NOT NULL DEFAULT 0,
REPEAT_INTERVAL bigint(12) NOT NULL DEFAULT 0,
TIMES_TRIGGERED bigint(10) NOT NULL DEFAULT 0,
PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_CRON_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
CRON_EXPRESSION varchar(200) NOT NULL,
TIME_ZONE_ID varchar(80) NULL,
PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_SIMPROP_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
STR_PROP_1 varchar(512) NULL,
STR_PROP_2 varchar(512) NULL,
STR_PROP_3 varchar(512) NULL,
INT_PROP_1 int NULL,
INT_PROP_2 int NULL,
LONG_PROP_1 bigint(20) NULL,
LONG_PROP_2 bigint(20) NULL,
DEC_PROP_1 decimal(13,4) NULL,
DEC_PROP_2 decimal(13,4) NULL,
BOOL_PROP_1 tinyint(1) NULL,
BOOL_PROP_2 tinyint(1) NULL,
PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_BLOB_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
BLOB_DATA blob NULL,
PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_CALENDARS (
SCHED_NAME varchar(120) NOT NULL,
CALENDAR_NAME varchar(200) NOT NULL,
CALENDAR blob NULL,
PRIMARY KEY (SCHED_NAME,CALENDAR_NAME)
);


CREATE TABLE N49DEC57_PAUSED_TRIGGER_GRPS (
SCHED_NAME varchar(120) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
PRIMARY KEY (SCHED_NAME,TRIGGER_GROUP)
);


CREATE TABLE N49DEC57_FIRED_TRIGGERS (
SCHED_NAME varchar(120) NOT NULL,
ENTRY_ID varchar(95) NOT NULL,
TRIGGER_NAME varchar(200) NOT NULL,
TRIGGER_GROUP varchar(200) NOT NULL,
INSTANCE_NAME varchar(200) NOT NULL,
FIRED_TIME bigint(13) NOT NULL DEFAULT 0,
SCHED_TIME bigint(13) NOT NULL DEFAULT 0,
PRIORITY int NOT NULL DEFAULT 0,
STATE varchar(16) NOT NULL,
JOB_NAME varchar(200) NULL,
JOB_GROUP varchar(200) NULL,
IS_NONCONCURRENT tinyint(1) NULL,
REQUESTS_RECOVERY tinyint(1) NULL,
PRIMARY KEY (ENTRY_ID,SCHED_NAME)
);


CREATE TABLE N49DEC57_SCHEDULER_STATE (
SCHED_NAME varchar(120) NOT NULL,
INSTANCE_NAME varchar(200) NOT NULL,
LAST_CHECKIN_TIME bigint(13) NOT NULL DEFAULT 0,
CHECKIN_INTERVAL bigint(13) NOT NULL DEFAULT 0,
PRIMARY KEY (INSTANCE_NAME,SCHED_NAME)
);


CREATE TABLE N49DEC57_LOCKS (
SCHED_NAME varchar(120) NOT NULL,
LOCK_NAME varchar(40) NOT NULL,
PRIMARY KEY (LOCK_NAME,SCHED_NAME)
);


