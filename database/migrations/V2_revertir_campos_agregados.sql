-- Ejecutar en Supabase SQL Editor. Revierte únicamente columnas/tablas agregadas.
-- No modifica alquileres, gastos, recibos_cliente ni los campos originales de clientes.
drop table if exists pagos;
alter table clientes drop column if exists fecha_registro;
alter table clientes drop column if exists estado;
alter table recibos_servicio drop column if exists descripcion;
alter table recibos_servicio drop column if exists fecha;
alter table recibos_servicio drop column if exists numero_recibo;
