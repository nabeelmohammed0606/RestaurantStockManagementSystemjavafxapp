--Creation of the admin table
CREATE TABLE admins (
id INT NOT NULL AUTO_INCREMENT,
username VARCHAR(50) NULL,
password VARCHAR(50) NULL,
PRIMARY KEY (id)
);

--Creation of the items table
CREATE TABLE items (
id INT NOT NULL AUTO_INCREMENT,
item_name VARCHAR(100) NULL,
item_code VARCHAR(50) NULL,
quantity INT NULL,
PRIMARY KEY (id),
UNIQUE KEY uq_items_item_code (item_code)
);

--Creation of the meal_items table
CREATE TABLE meal_items (
meal_id INT NULL,
item_id INT NULL,
item_quantity INT NULL
);

--Creation of the meals table
CREATE TABLE meals (
id INT NOT NULL AUTO_INCREMENT,
meal_name VARCHAR(100) NULL,
price DECIMAL(10,2) NULL,
PRIMARY KEY (id),
UNIQUE KEY uq_meals_meal_name (meal_name)
);

--Creation of the stock_movements table
CREATE TABLE stock_movements (
movement_id INT NOT NULL AUTO_INCREMENT,
item_id INT NOT NULL,
item_name VARCHAR(100) NULL,
item_code VARCHAR(50) NULL,
quantity INT NOT NULL,
movement_type VARCHAR(20) NULL,
movement_date TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
meal_name VARCHAR(100) NULL,
PRIMARY KEY (movement_id)
);

-- Setting the default admin username and password
INSERT INTO admins (username, password)
VALUES ('admins', '1234');