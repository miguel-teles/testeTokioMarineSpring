create table conta
(
    id            integer not null primary key,
    nome_completo varchar(50),
    login varchar(20),
    senha varchar(200)
);

create table transferencia
(
    id                 integer           not null primary key,
    conta_origem       integer           not null,
    conta_destino      integer           not null,
    valor              numeric(18, 2) not null,
    taxa               numeric(18, 2) not null,
    data_transferencia date           not null,
    data_criacao       date           not null,
    FOREIGN KEY (conta_origem) REFERENCES conta(id),
    FOREIGN KEY (conta_destino) REFERENCES conta(id)
);