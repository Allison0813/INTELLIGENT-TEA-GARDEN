CREATE DATABASE IF NOT EXISTS tea_garden DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE tea_garden;
create table IotData
(
    TeaGardenNo bigint not null comment '茶园编号'
        primary key,
    Moisture    float    not null comment '湿度（数值）',
    Temperature    float    not null comment '温度（数值）'
)
    comment '土壤温湿度表';
create table ai_assistant
(
    id             bigint auto_increment comment 'id'
        primary key,
    questionName   varchar(256)                           null comment '问题名称',
    questionGoal   text                                   null comment '问题概述',
    questionResult text                                   null comment '问答结果',
    questionType   varchar(512)                           null comment '问题类型',
    questionStatus varchar(128) default 'wait'            not null comment 'wait-等待,running-生成中,succeed-成功生成,failed-生成失败',
    execMessage    text                                   null comment '执行信息',
    userId         bigint                                 null comment '创建用户 id',
    createTime     datetime     default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime     datetime     default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete       tinyint      default 0                 not null comment '是否删除'
)
    comment 'AI 问答助手信息表';

create table insect
(
    InsectNo   bigint auto_increment comment '害虫编号'
        primary key,
    InsectName varchar(50) not null comment '害虫名称',
    Quantity   bigint      not null comment '数量'
)
    comment '害虫表';

create table plantingarea
(
    AreaNo     bigint auto_increment comment '种植区编号'
        primary key,
    AreaSize   int         not null comment '面积',
    Status     varchar(50) not null comment '状态',
    DaysToPick int         not null comment '距离采摘天数'
)
    comment '种植区信息表';

create table irrigationdata
(
    areaNo             bigint     not null comment '种植区编号'
        primary key,
    IrrigationStatus   tinyint(1) not null comment '当前灌溉状态（1为正在进行，0为空闲）',
    IrrigationArea     int        not null comment '当前灌溉面积：返回数值',
    FlowRate           int        not null comment '当前流量：返回数值',
    PipePressure       int        not null comment '当前管道压力：返回数值',
    IrrigationDuration int        not null comment '灌溉时长：返回数值',
    constraint irrigationdata_ibfk_1
        foreign key (areaNo) references plantingarea (AreaNo)
            on update cascade on delete cascade
)
    comment '灌溉数据表';

create table teagarden
(
    Tno         bigint auto_increment comment '茶园编号'
        primary key,
    Tname       varchar(50)      not null comment '茶园名称',
    Devicecount bigint default 0 not null comment '监测设备数量',
    Tsize       bigint           not null comment '面积',
    Tmanager    varchar(50)      not null comment '管理员',
    Tlocation   varchar(100)     not null comment '位置（经纬度）',
    Toutput     bigint           not null comment '年产量',
    Twaterlevel int              null comment '茶园水位'
)
    comment '茶园表';

create table soilcondition
(
    TeaGardenNo bigint not null comment '茶园编号'
        primary key,
    Moisture    int    not null comment '水分（数值）',
    Nutrient    int    not null comment '养分（数值）',
    constraint soilcondition_ibfk_1
        foreign key (TeaGardenNo) references teagarden (Tno)
            on update cascade on delete cascade
)
    comment '土壤情况表';

create table teagardenincome
(
    TeaGardenNo bigint      not null comment '茶园编号',
    IncomeName  varchar(50) not null comment '收益名称',
    Profit      int         not null comment '对应利润',
    primary key (TeaGardenNo, IncomeName),
    constraint teagardenincome_ibfk_1
        foreign key (TeaGardenNo) references teagarden (Tno)
            on update cascade on delete cascade
)
    comment '茶园收益表';

create table user
(
    id       bigint auto_increment comment 'id'
        primary key,
    username varchar(50)   not null comment '用户名',
    password varchar(50)   not null comment '密码',
    userRole int default 0 not null comment '用户角色 0 - 普通用户 1 - 管理员'
)
    comment '用户表';

ALTER DATABASE teagarden CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;