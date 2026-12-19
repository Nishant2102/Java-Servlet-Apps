package com.springproject.FirstSpring;

import java.util.Iterator;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springproject.FirstSpring.beans.Category;
import com.springproject.FirstSpring.beans.Products;
import com.springproject.FirstSpring.config.AppConfigurator;
import com.springproject.FirstSpring.dao.CategoryDao;
import com.springproject.FirstSpring.dao.ProductsDao;

/**
 * Hello world!
 */
public class App {
	
    public static void main(String[] args) {
        
    	try (AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfigurator.class);
				Scanner scanner = new Scanner(System.in)) {
    		
//    		Category objCategory = (Category) applicationContext.getBean("objCategory");
//    		
//    		System.out.println("Enter id");
//    		objCategory.setCategoryID(scanner.nextInt());
//    		
//    		System.out.println("Enter name");
//    		objCategory.setName(scanner.next());
//    		
//    		scanner.nextLine();
//    		System.out.println("Enter description");
//    		objCategory.setDescription(scanner.next());
//    		
//    		System.out.println("Enter image url");
//    		objCategory.setImageUrl(scanner.next());
//    		
//    		CategoryDao dao=  (CategoryDao) applicationContext.getBean(CategoryDao.class);
//    		dao.createCategory(objCategory);
//    		
//    		System.out.println("Category created");
    		
    		
    		Products objProduct = (Products) applicationContext.getBean("objProduct");
    		
    		System.out.println("Enter category id");
    		objProduct.setCategoryID(scanner.nextInt());
    		scanner.nextLine();
    		
    		System.out.println("Enter ProductId");
    		objProduct.setProductID(scanner.nextInt());
    		scanner.nextLine();
    		
    		System.out.println("Enter name");
    		objProduct.setName(scanner.nextLine());

    		System.out.println("Enter price");
    		objProduct.setPrice(scanner.nextFloat());
    		scanner.nextLine();
    		
    		System.out.println("Enter image url");
    		objProduct.setImageUrl(scanner.next());
    		
    		ProductsDao dao2=  (ProductsDao) applicationContext.getBean(ProductsDao.class);
    		dao2.addProduct(objProduct);
    		
    		System.out.println("Product added");
    		
    		
//    		CategoryDao dao = (CategoryDao) applicationContext.getBean(CategoryDao.class);
//    		
//    		Iterator<Category> iter = dao.getAllCategories();
//    		
//    		iter.forEachRemaining(System.out::println);
    		
    		
//    		ProductsDao dao2 = (ProductsDao) applicationContext.getBean(ProductsDao.class);
//    		
//    		Iterator<Products> iter2 = dao2.getAllProducts();
//    		
//    		iter2.forEachRemaining(System.out::println);
		}
    	
    	
    }
    
}
