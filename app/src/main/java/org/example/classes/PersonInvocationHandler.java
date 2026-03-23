package org.example.classes;
import java.lang.reflect.*;

public class PersonInvocationHandler implements InvocationHandler{
    
   private person Person;

   public PersonInvocationHandler(person Person){
    this.Person = Person;
   }

   @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    System.out.println("Before: " + method.getName());
    Object result = method.invoke(Person, args);  // ← this forwards to Man
    System.out.println("After: " + method.getName());
    return result;
}
}
