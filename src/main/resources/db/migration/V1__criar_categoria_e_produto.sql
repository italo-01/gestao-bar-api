create table categoria (
       id bigserial primary  key,
       nome varchar(60) not null unique ,
       criado_em timestamptz not null default now()
);

create table produto (
    id bigserial primary key,
    nome varchar(120) not null,
    categoria_id bigint not null references categoria(id),
    preco_compra numeric(12, 2) not null check (preco_compra >= 0),
    preco_venda numeric(12, 2) not null check (preco_venda >= 0),
    estoque_minimo integer not null default 0 check (estoque_minimo >= 0),
    ativo boolean not null default true,
    criado_em timestamptz not null default now(),
    atualizado_em timestamptz not null default now()
);
create index idx_produto_categoria_id on produto (categoria_id);

create unique index uq_produto_nome_ativo on produto (lower(nome)) where ativo;
