package com.laptop.laptop;

import com.laptop.laptop.Entity.Laptop;
import com.laptop.laptop.dao.LaptopDaoImp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class LaptopApplication {
    @Bean
  public CommandLineRunner clr(LaptopDaoImp imp)
  {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the the option ");
      System.out.println("1. Add Laptop");
      System.out.println("2. Get Detail Of Laptop By ID");
      System.out.println("3. Get All Laptops ");
      System.out.println("4. Update Ram By Id");
      System.out.println("5. Remove by id");
      System.out.println("6. Exit");
      int val= sc.nextInt();
      if ( val== 6) {
          System.out.println("Thanks");
          System.exit(0);
      }
      else if (val==1) {
          return args -> {
              System.out.println("Enter the name");
              String name = sc.next();
              System.out.println("Enter the storage");
              String storage = sc.next();
              System.out.println("Enter the graphics");
              String graphics = sc.next();
              System.out.println("Enter the processor");
              String processor = sc.next();
              System.out.println("Enter the ram");
              String ram = sc.next();
              imp.add(new Laptop(name, storage, ram, graphics, processor));
          };
      }
      else if (val==2)
      {
          return args ->{
              System.out.println("Enter the Id");
              int id=sc.nextInt();
              System.out.println(imp.showById(id));

          };

      }
      else if(val==3)
      {
          return args ->{
             imp.showAllDetail();

           };
      }
      else if (val==4)
      {
          return args ->{
              System.out.println("Enter the ID");
              int theId=sc.nextInt();
              imp.updateRamBYId(theId);
          };
      }
      else if (val==5)
      {
          return args ->{

              System.out.println("Enter the ID");
              int theId=sc.nextInt();
              imp.remove(theId);
          };
      }
      return args ->{};
  }
	public static void main(String[] args) {

            SpringApplication.run(LaptopApplication.class, args);


	}

}
