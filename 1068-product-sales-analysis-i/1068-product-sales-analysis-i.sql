# Write your MySQL query statement below
select Sales.year,Sales.price,Product.product_name from Sales
 join Product
on Sales.product_id=Product.product_id;
