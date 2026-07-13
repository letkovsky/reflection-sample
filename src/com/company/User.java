package com.company;

public class User {

    @Value("1")
    private int id;

    @Value("Test")
    private String name;

    @Constructor
    public User() {
    }

//        @Constructor
//        public User(int id, @Value("Test User") String name) {
//            this.id = id;
//            this.name = name;
//        }

//    public User(String name) {
//        this.name = name;
//    }

    @Init
    public void init(){
        System.out.println("Init User");
    }

    @Init
    public void init2(){
        System.out.println("Init User 2");
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
    
}
