/* 实体表 */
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
PRIMARY KEY (`id`)
) COMMENT='分类内容';


CREATE TABLE `reading_material_category` (
`id` bigint NOT NULL COMMENT '主键',
`created_time` datetime NULL COMMENT '创建时间',
`updated_time` datetime NULL COMMENT '更新时间',
`created_by` varchar(255) NULL COMMENT '创建者',
`updated_by` varchar(255) NULL COMMENT '更新者',
`material_name` varchar(255) NOT NULL COMMENT '跟读材料名称',
`category` varchar(255) NOT NULL COMMENT '分类',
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
`login_ip` varchar(255) NULL COMMENT '登录ip',
`login_address` varchar(255) NULL COMMENT '登录地点',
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
`ip` varchar(255) NULL COMMENT 'ip地址',
`address` varchar(255) NULL COMMENT '地址',
`user_id` varchar(255) NULL COMMENT '用户id',
`type` varchar(255) NULL COMMENT '操作类型',
`display_name` varchar(255) NULL COMMENT '用户名称',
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
`login_ip` varchar(255) NULL COMMENT '登录用户ip',
`login_address` varchar(255) NULL COMMENT '登录用户地址',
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
`status` varchar(255) NULL COMMENT '状态，标识当前用户的状态是什么',
`source` varchar(255) NOT NULL COMMENT '当前条用户数据来自哪个用户源，如普通登录、微信登录',
`direct_leader_id` varchar(255) NULL COMMENT '直属主管',
`dense_phone` varchar(255) NULL COMMENT '脱敏手机号码',
`openid` varchar(255) NULL COMMENT '微信标识',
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
IS_DURABLE varchar(1) NOT NULL,
IS_NONCONCURRENT varchar(1) NOT NULL,
IS_UPDATE_DATA varchar(1) NOT NULL,
REQUESTS_RECOVERY varchar(1) NOT NULL,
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
BOOL_PROP_1 varchar(1) NULL,
BOOL_PROP_2 varchar(1) NULL,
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
IS_NONCONCURRENT varchar(1) NULL,
REQUESTS_RECOVERY varchar(1) NULL,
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


