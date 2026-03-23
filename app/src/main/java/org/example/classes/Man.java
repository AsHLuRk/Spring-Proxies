package org.example.classes;

public class Man implements person {
    

    
    String name;

    int
     age;

    String city;;

    String country;

    public Man(String name , int age, String city, String country){
        this.name= name;
        this.age = age;
        this.city = city;
        this.country = country;
    }

    @Override
    public void setname(String name){

        System.out.println("Name of person is "+this.name);
    }
    @Override
    public void setage(int age ){

        System.out.println("Age of person is "+this.age);
    }
    @Override
    public void location(String city , String country){

        System.out.println("City is "+this.city+" Country is: "+this.country);
    }

    public String getname(){
        return name;
      
    }
    


    
}
