create table companies(
    company_id bigserial primary key,
    name varchar(200) not null unique,
    address text not null,
    website text not null
);
create table jobs(
    job_id bigserial primary key,
    title text not null,
    description text not null,
    salary_min numeric(15,2) not null,
    salary_max numeric(15,2) not null,
    address text not null,
    status varchar(20) not null default 'OPEN',
    company_id bigint not null references companies(company_id) on delete cascade,
    created_at timestamp not null default current_timestamp
);

create table applications(
    application_id bigserial primary key,
    job_id bigint not null references jobs(job_id) on delete cascade,
    full_name varchar(200) not null,
    email varchar(200) not null,
    link_cv text not null,
    application_date timestamp not null default current_timestamp,
    constraint uq_application_job_email unique (job_id, email)
);
create index idx_jobs_address on jobs(address);
create index idx_jobs_status on jobs(status);