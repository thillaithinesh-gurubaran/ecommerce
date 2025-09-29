INSERT INTO `tnspl`.`users`
(`id`,`email`,`enabled`,`first_name`,`last_name`,`password`,`photos`)
VALUES
(1,'thillaithinesh@gmail.com',1,'Thillai Thinesh Gurubaran','$2a$10$evaXdjZ8N/0BfA2iF3nVD.yg4b5bo06XOG8b2BLplfi6nwaveuMga','thillai.jpg');

INSERT INTO `tnspl`.`roles` (`id`,`description`,`name`) VALUES (1,'manage everything','Admin');
INSERT INTO `tnspl`.`roles` (`id`,`description`,`name`) VALUES (2,'manage product price, customers, shipping, orders and sales report','Salesperson');
INSERT INTO `tnspl`.`roles` (`id`,`description`,`name`) VALUES (3,'manage categories, brands, products, articles and menus','Editor');
INSERT INTO `tnspl`.`roles` (`id`,`description`,`name`) VALUES (4,'view products, view orders and update order status','Shipper');
INSERT INTO `tnspl`.`roles` (`id`,`description`,`name`) VALUES (5,'manage questions and reviews','Assistant');