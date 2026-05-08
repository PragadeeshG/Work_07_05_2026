create table if not exists retail_country_addition_pending_task_group(
task_group_number varchar(255) not null,
url varchar(255) null,
task_group_type varchar(255) null,
state varchar(255) null,
reason varchar(255) null,
country_code varchar(255) null,
name_of_country varchar(255) null,
addition_status Integer null,
alternate_approval varchar(255) null,
assigned_to varchar(255) null,
created_by varchar(255) null,
constraint retail_country_addition_pending_task_group_pk primary key(task_group_number));