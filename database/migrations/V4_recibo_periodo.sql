-- El periodo corresponde al PAGO, no al alquiler.
alter table recibos_cliente add column if not exists periodo varchar(7);
