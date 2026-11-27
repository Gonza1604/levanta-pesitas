create database if not exists levanta_pesitas
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

    use levanta_pesitas;

    drop table if exists serie;
    drop table if exists ejercicio;
    drop table if exists sesion;

    create table sesion(
    id int auto_increment primary key,
    fecha date not null,
    duracion_minutos int not null
    );


    create table ejercicio(
    id int auto_increment primary key,
    nombre varchar(100) not null,
    tipo varchar(20) not null,
    grupo_muscular varchar(50) not null
    );


    create table serie(
    id int auto_increment primary key,
    kilos double,
    repeticiones int ,
    velocidad double ,
    inclinacion double,
    minutos int,
    id_sesion int not null,
    id_ejercicio int not null,
    foreign key (id_sesion) references sesion(id),
    foreign key (id_ejercicio) references ejercicio(id)
    );

