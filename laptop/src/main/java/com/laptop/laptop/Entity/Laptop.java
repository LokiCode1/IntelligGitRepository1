package com.laptop.laptop.Entity;

import jakarta.persistence.*;

@Entity
public class Laptop
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int LaptopId;
    private  String name;
    private String storage;
    private String ram;
    private String Graphics;
    private String processor;

    public Laptop(){};
    public Laptop(String name, String storage, String ram, String graphics, String processor) {
        this.name = name;
        this.storage = storage;
        this.ram = ram;
        Graphics = graphics;
        this.processor = processor;
    }

    public String getName() {
        return name;
    }

    public String getStorage() {
        return storage;
    }

    public String getRam() {
        return ram;
    }

    public String getGraphics() {
        return Graphics;
    }

    public String getProcessor() {
        return processor;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setGraphics(String graphics) {
        Graphics = graphics;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "LaptopId=" + LaptopId +
                ", Name='" + name + '\'' +
                ", Storage='" + storage + '\'' +
                ", Ram=" + ram +
                ", Graphics='" + Graphics + '\'' +
                ",processor='"+processor+'\''+
                '}';
    }
}
