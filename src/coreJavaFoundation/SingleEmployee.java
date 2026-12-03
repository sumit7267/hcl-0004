package coreJavaFoundation;

public class SingleEmployee {
       static final  SingleEmployee obj= new SingleEmployee();
    // rule1--- make constructor private
    private SingleEmployee(){

    }

    public static SingleEmployee makeInstance(){
        return obj;
    }

    public String getMsg(){
        return "Hey I am Sumit";
    }
}
