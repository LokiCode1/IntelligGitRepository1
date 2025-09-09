package com.laptop.laptop.dao;

import com.laptop.laptop.Entity.Laptop;

import java.util.List;

public interface LaptopDao
{
    void add(Laptop lap);

    Laptop showById(int theId);
    void showAllDetail();


    public void updateRamBYId(int theId);

    public void remove(int theId);
}
