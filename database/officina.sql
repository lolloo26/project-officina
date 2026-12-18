drop table if exists lavorazione cascade;
drop table if exists veicolo cascade;
drop table if exists proprietario cascade;
drop type if exists stato_lavorazione cascade;

create type stato_lavorazione as enum (
    'arrivato',
    'accettato',
    'in_lavorazione',
    'pronto',
    'ritirato'
);

create table proprietario (
    id serial,
    nome text not null,
    cognome text not null,
    telefono text,
    email text,
    constraint pk_proprietario primary key (id)
);

create table veicolo (
    id serial,
    targa text not null,
    marca text,
    modello text,
    id_proprietario int not null,
    constraint pk_veicolo primary key (id),
    constraint uq_veicolo_targa unique (targa),
    constraint fk_veicolo_proprietario foreign key (id_proprietario) references proprietario (id)
);

create table lavorazione (
    id serial,
    id_veicolo int not null,
    stato stato_lavorazione not null default 'arrivato',
    descrizione text,
    data_ingresso timestamp not null default now(),
    data_inizio_lavorazione timestamp,
    data_fine_lavorazione timestamp,
    data_ritiro timestamp,
    constraint pk_lavorazione primary key (id),
    constraint fk_lavorazione_veicolo foreign key (id_veicolo) references veicolo (id) on delete cascade,
    constraint ck_lavorazione_date check (
        data_fine_lavorazione is null
        or data_inizio_lavorazione is null
        or data_fine_lavorazione >= data_inizio_lavorazione
    ),
    constraint ck_lavorazione_ritiro check (
        data_ritiro is null
        or data_ritiro >= data_ingresso
    )
);