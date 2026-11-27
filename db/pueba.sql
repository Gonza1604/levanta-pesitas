    insert into ejercicio(nombre, tipo, grupo_muscular)values(
    'press banca', 'fuerza', 'pecho'
    );

    insert into sesion(fecha, duracion_minutos) values(
    curdate(), 60
    );

    insert into serie(kilos, repeticiones, velocidad, inclinacion, minutos, id_ejercicio, id_sesion) values (
    50, 6, null, null, null, 99, 99
    );