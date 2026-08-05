-- Agrega periodo sin borrar fecha_inicio ni fecha_fin, para conservar datos existentes.
alter table alquileres add column if not exists periodo varchar(7);
-- Los registros anteriores no tienen periodo; revísalos manualmente si deseas completarlos.
