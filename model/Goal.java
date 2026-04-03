package model;
public abstract class Goal{
private static int counter=1;
private int id;
private String name;
private double target;
protected double saved;
protected String status;

public Goal(String name,double target,double saved){
this.id=counter++;
this.name=name;
this.target=target;
this.saved=saved;
this.status="IN PROGRESS";
}

public int getId(){return id;}
public String getName(){return name;}
public double getTarget(){return target;}
public double getSaved(){return saved;}
public String getStatus(){return status;}

public abstract void checkCompletion();

public void display(){
System.out.println("ID:"+id+" Name:"+name+" Target:"+target+" Saved:"+saved+" Status:"+status);
}
}