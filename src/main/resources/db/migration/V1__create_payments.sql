create table if not exists payments (
  id uuid primary key,
  order_id uuid not null unique,
  amount numeric(19, 2) not null,
  currency varchar(3) not null,
  status varchar(32) not null,
  created_at timestamptz not null
);
