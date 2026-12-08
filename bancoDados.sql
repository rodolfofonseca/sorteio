CREATE TABLE sorteio (
    codigo_sorteio SERIAL NOT NULL primary key,
    edicao INT NOT NULL,
    numero_sorteio VARCHAR(20),
    numero_1 BOOLEAN DEFAULT FALSE,
    numero_2 BOOLEAN DEFAULT FALSE,
    numero_3 BOOLEAN DEFAULT FALSE,
    numero_4 BOOLEAN DEFAULT FALSE,
    numero_5 BOOLEAN DEFAULT FALSE,
    numero_6 BOOLEAN DEFAULT FALSE,
    numero_7 BOOLEAN DEFAULT FALSE,
    numero_8 BOOLEAN DEFAULT FALSE,
    numero_9 BOOLEAN DEFAULT FALSE,
    numero_10 BOOLEAN DEFAULT FALSE,
    numero_11 BOOLEAN DEFAULT FALSE,
    numero_12 BOOLEAN DEFAULT FALSE,
    numero_13 BOOLEAN DEFAULT FALSE,
    numero_14 BOOLEAN DEFAULT FALSE,
    numero_15 BOOLEAN DEFAULT FALSE,
    numero_16 BOOLEAN DEFAULT FALSE,
    numero_17 BOOLEAN DEFAULT FALSE,
    numero_18 BOOLEAN DEFAULT FALSE,
    numero_19 BOOLEAN DEFAULT FALSE,
    numero_20 BOOLEAN DEFAULT FALSE,
    numero_21 BOOLEAN DEFAULT FALSE,
    numero_22 BOOLEAN DEFAULT FALSE,
    numero_23 BOOLEAN DEFAULT FALSE,
    numero_24 BOOLEAN DEFAULT FALSE,
    numero_25 BOOLEAN DEFAULT FALSE,
    numero_26 BOOLEAN DEFAULT FALSE,
    numero_27 BOOLEAN DEFAULT FALSE,
    numero_28 BOOLEAN DEFAULT FALSE,
    numero_29 BOOLEAN DEFAULT FALSE,
    numero_30 BOOLEAN DEFAULT FALSE,
    numero_31 BOOLEAN DEFAULT FALSE,
    numero_32 BOOLEAN DEFAULT FALSE,
    numero_33 BOOLEAN DEFAULT FALSE,
    numero_34 BOOLEAN DEFAULT FALSE,
    numero_35 BOOLEAN DEFAULT FALSE,
    numero_36 BOOLEAN DEFAULT FALSE,
    numero_37 BOOLEAN DEFAULT FALSE,
    numero_38 BOOLEAN DEFAULT FALSE,
    numero_39 BOOLEAN DEFAULT FALSE,
    numero_40 BOOLEAN DEFAULT FALSE,
    numero_41 BOOLEAN DEFAULT FALSE,
    numero_42 BOOLEAN DEFAULT FALSE,
    numero_43 BOOLEAN DEFAULT FALSE,
    numero_44 BOOLEAN DEFAULT FALSE,
    numero_45 BOOLEAN DEFAULT FALSE,
    numero_46 BOOLEAN DEFAULT FALSE,
    numero_47 BOOLEAN DEFAULT FALSE,
    numero_48 BOOLEAN DEFAULT FALSE,
    numero_49 BOOLEAN DEFAULT FALSE,
    numero_50 BOOLEAN DEFAULT FALSE,
    numero_51 BOOLEAN DEFAULT FALSE,
    numero_52 BOOLEAN DEFAULT FALSE,
    numero_53 BOOLEAN DEFAULT FALSE,
    numero_54 BOOLEAN DEFAULT FALSE,
    numero_55 BOOLEAN DEFAULT FALSE,
    numero_56 BOOLEAN DEFAULT FALSE,
    numero_57 BOOLEAN DEFAULT FALSE,
    numero_58 BOOLEAN DEFAULT FALSE,
    numero_59 BOOLEAN DEFAULT FALSE,
    numero_60 BOOLEAN DEFAULT FALSE
);

create table sistema(
    codigo_sistema serial not null primary key,
    edicao int
);

--versao 0.1

alter table sorteio add column data_cadastro timestamp default now();
alter table sorteio add column data_sorteio timestamp;


--versao 0.2
alter table sorteio add column quantidade_numeros_sorteados int;
