create schema  product_db;
use product_db;

create table tb_product(
  id int not null auto_increment,
  name varchar(100) not null,
  price decimal(10,2) not null,
  createdAt datetime default now(),
  updatedAt datetime on update current_timestamp,
  primary key (id)
);

insert into tb_product (name, price) values
('iPhone 13 Pro', 7999.99),
('Notebook Dell Inspiron', 3500.50),
('Fender Stratocaster', 4500.00),
('Camisa Polo Ralph Lauren', 250.75),
('Tênis Nike Air Max', 399.99),
('Cairão de Lente de Contato', 150.25),
('Kit Jogo de Panelas Tramontina', 500.50),
('Bicicleta Aventura', 1200.00),
('Smartwatch Apple Watch', 2000.99),
('Livro "O Alquimista"', 35.75);
