package model;
public class SavingsGoal extends Goal implements GoalOperations{

public SavingsGoal(String name,double target,double saved){
super(name,target,saved);
}

public void deposit(double a){
saved+=a;
checkCompletion();
}

public void withdraw(double a){
if(a<=saved)saved-=a;
else System.out.println("Insufficient balance");
}

public double calculateProgress(){
double p=(saved/getTarget())*100;
return Math.round(p*100.0)/100.0;
}

public void checkCompletion(){
if(saved>=getTarget())status="COMPLETED";
}
}