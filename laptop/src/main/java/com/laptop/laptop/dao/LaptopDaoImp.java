package com.laptop.laptop.dao;

import com.laptop.laptop.Entity.Laptop;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Scanner;

@Repository
public class LaptopDaoImp implements LaptopDao
{
    EntityManager lapManager;
    @Autowired
    public LaptopDaoImp(EntityManager lapManager) {
        this.lapManager = lapManager;
    }

    @Override
    @Transactional
    public void add(Laptop lap)
    {
       lapManager.persist(lap);
    }

    @Override
    @Transactional
    public Laptop showById(int theId) {
       Laptop foundLaptop=lapManager.find(Laptop.class,theId);
       return foundLaptop;
    }

    @Override
    @Transactional
    public void showAllDetail()
    {

        for (int i = 0; true; i++)
        {
            if (lapManager.find(Laptop.class,i)!=null)
            System.out.println (lapManager.find(Laptop.class,i));
        }

    }

    @Override
    @Transactional
    public void updateRamBYId(int theId)
    {
        Laptop foundLaptop = lapManager.find(Laptop.class,theId);
        if (foundLaptop==null)
        {
            System.out.println("Laptop Not Found");
        }
        else
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Laptop Found");
            System.out.println("Enter the Ram");
            foundLaptop.setRam(sc.nextLine());

        }
    }

    @Override
    @Transactional
    public void remove(int theId)
    {

        Laptop foundLaptop = lapManager.find(Laptop.class,theId);
        if (foundLaptop==null)
        {
            System.out.println("Laptop Not Found");
        }
        else
        {
            Scanner sc =new Scanner(System.in);
            System.out.println("Laptop Found");
            lapManager.remove(foundLaptop);
            System.out.println("Laptop Removed");


        }
    }

}
