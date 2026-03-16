package com.klu.hibernate_hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.hibernate_hql.entity.Product;

public class App {

public static void main(String[] args) {

	SessionFactory factory =
			new Configuration().configure("/hibernate.cfg.xml").buildSessionFactory();
Session session = factory.openSession();

Transaction tx = session.beginTransaction();

/* Insert Products */

session.save(new Product("Laptop","Electronics",65000,5));
session.save(new Product("Mouse","Electronics",500,20));
session.save(new Product("Keyboard","Electronics",1200,15));
session.save(new Product("Chair","Furniture",3500,10));
session.save(new Product("Table","Furniture",7000,7));
session.save(new Product("Pen","Stationery",20,100));
session.save(new Product("Notebook","Stationery",60,50));

tx.commit();

/* Sort by Price Ascending */

System.out.println("----- Price Ascending -----");

Query<Product> q1 = session.createQuery("from Product order by price asc", Product.class);
List<Product> list1 = q1.list();

for(Product p:list1)
System.out.println(p.getName()+" "+p.getPrice());


/* Sort by Price Descending */

System.out.println("----- Price Descending -----");

Query<Product> q2 = session.createQuery("from Product order by price desc", Product.class);
List<Product> list2 = q2.list();

for(Product p:list2)
System.out.println(p.getName()+" "+p.getPrice());


/* Sort by Quantity Highest First */

System.out.println("----- Quantity Highest First -----");

Query<Product> q3 = session.createQuery("from Product order by quantity desc", Product.class);

for(Product p:q3.list())
System.out.println(p.getName()+" "+p.getQuantity());


/* Pagination First 3 */

System.out.println("----- Pagination First 3 -----");

Query<Product> q4 = session.createQuery("from Product", Product.class);
q4.setFirstResult(0);
q4.setMaxResults(3);

for(Product p:q4.list())
System.out.println(p.getName());


/* Pagination Next 3 */

System.out.println("----- Pagination Next 3 -----");

Query<Product> q5 = session.createQuery("from Product", Product.class);
q5.setFirstResult(3);
q5.setMaxResults(3);

for(Product p:q5.list())
System.out.println(p.getName());


/* Count Total Products */

System.out.println("----- Total Products -----");

Query<Long> q6 = session.createQuery("select count(*) from Product", Long.class);
System.out.println("Total Products : "+q6.uniqueResult());


/* Count Products where quantity > 0 */

System.out.println("----- Products with Quantity > 0 -----");

Query<Long> q7 = session.createQuery(
"select count(*) from Product where quantity > 0", Long.class);

System.out.println("Available Products : "+q7.uniqueResult());


/* Group By Description */

System.out.println("----- Group By Description -----");

Query<Object[]> q8 = session.createQuery(
"select description,count(*) from Product group by description",
Object[].class);

for(Object[] row:q8.list())
System.out.println(row[0]+" : "+row[1]);


/* Min and Max Price */

System.out.println("----- Min and Max Price -----");

Query<Object[]> q9 = session.createQuery(
"select min(price),max(price) from Product", Object[].class);

Object[] result = q9.uniqueResult();

System.out.println("Min Price : "+result[0]);
System.out.println("Max Price : "+result[1]);


/* Price Range */

System.out.println("----- Price Between 1000 and 10000 -----");

Query<Product> q10 = session.createQuery(
"from Product where price between 1000 and 10000", Product.class);

for(Product p:q10.list())
System.out.println(p.getName()+" "+p.getPrice());


/* LIKE Queries */

System.out.println("----- Names Starting with 'L' -----");

Query<Product> q11 = session.createQuery(
"from Product where name like 'L%'", Product.class);

for(Product p:q11.list())
System.out.println(p.getName());


System.out.println("----- Names Ending with 'p' -----");

Query<Product> q12 = session.createQuery(
"from Product where name like '%p'", Product.class);

for(Product p:q12.list())
System.out.println(p.getName());


System.out.println("----- Names Containing 'top' -----");

Query<Product> q13 = session.createQuery(
"from Product where name like '%top%'", Product.class);

for(Product p:q13.list())
System.out.println(p.getName());


System.out.println("----- Names with Length 5 -----");

Query<Product> q14 = session.createQuery(
"from Product where length(name)=5", Product.class);

for(Product p:q14.list())
System.out.println(p.getName());

session.close();
factory.close();

}
}