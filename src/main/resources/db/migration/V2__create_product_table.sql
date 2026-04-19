CREATE TABLE product (
  id bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
  brand varchar(255) DEFAULT NULL,
  color varchar(255) DEFAULT NULL,
  description varchar(255) DEFAULT NULL,
  discount int NOT NULL,
  image varchar(255) DEFAULT NULL,
  model varchar(255) DEFAULT NULL,
  popular BOOLEAN DEFAULT FALSE,
  price int NOT NULL,
  title varchar(255) DEFAULT NULL,
  category_id bigint NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  
  CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES category(id)
);