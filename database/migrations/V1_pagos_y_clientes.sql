-- Ejecutar en Supabase SQL Editor DESPUÉS de crear un backup.
-- No elimina columnas antiguas: dni y correo se preservan por compatibilidad.
alter table clientes add column if not exists fecha_registro timestamp;
alter table clientes add column if not exists estado varchar(20) default 'ACTIVO';
update clientes set fecha_registro = now() where fecha_registro is null;
alter table clientes alter column fecha_registro set not null;
create unique index if not exists ux_clientes_telefono on clientes (telefono);

create table if not exists pagos (
 id bigserial primary key,
 cliente_id bigint not null references clientes(id),
 periodo varchar(30) not null,
 fecha_pago date not null,
 monto numeric(12,2) not null check (monto > 0),
 estado varchar(20) not null default 'PAGADO',
 metodo_pago varchar(50) not null default 'Efectivo',
 observacion varchar(500),
 codigo_recibo varchar(30) not null unique,
 fecha_creacion timestamp not null default now()
);
create index if not exists ix_pagos_fecha on pagos(fecha_pago desc);
create index if not exists ix_pagos_cliente on pagos(cliente_id);

-- Los recibos_cliente antiguos se conservan. Si contienen datos válidos,
-- revisarlos y migrarlos a pagos manualmente antes de retirarlos.
