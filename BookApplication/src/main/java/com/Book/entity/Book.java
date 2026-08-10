package com.Book.entity;

public class Book {

    private int id;
    private String author;
    private int price;
    private int noOfPages;
    private String name;

    public Book() {
    }

    public Book(int id, String author, int price, int noOfPages, String name) {
        this.id = id;
        this.author = author;
        this.price = price;
        this.noOfPages = noOfPages;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getNoOfPages() {
        return noOfPages;
    }

    public void setNoOfPages(int noOfPages) {
        this.noOfPages = noOfPages;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}