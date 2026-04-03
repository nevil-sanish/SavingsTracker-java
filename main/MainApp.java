package main;
import java.util.*;
import model.*;
import service.*;

public class MainApp{
public static void main(String[] args){

Scanner sc=new Scanner(System.in);
SavingsService s=new SavingsService();

System.out.println("Welcome to SavingsTracker");

while(true){
try{
System.out.println("\n1.Add Goal\n2.View Goals\n3.Deposit\n4.Withdraw\n5.Projection\n6.Delete\n0.Exit");

int ch=sc.nextInt();

switch(ch){

case 1:
sc.nextLine();
System.out.print("Name:");
String n=sc.nextLine();

System.out.print("Target:");
double t=sc.nextDouble();

System.out.print("Initial:");
double sv=sc.nextDouble();

s.addGoal(new SavingsGoal(n,t,sv));
break;

case 2:
s.listGoals();
break;

case 3:
s.listGoals();
System.out.print("Enter Account ID:");
int id=sc.nextInt();

Goal g1=s.findGoal(id);

if(g1!=null){
System.out.println("Saved:"+g1.getSaved()+" Remaining:"+(g1.getTarget()-g1.getSaved()));
System.out.print("Deposit Amount:");
double a=sc.nextDouble();
((SavingsGoal)g1).deposit(a);
}
break;

case 4:
s.listGoals();
System.out.print("Enter Account ID:");
int id2=sc.nextInt();

Goal g2=s.findGoal(id2);

if(g2!=null){
System.out.println("Saved:"+g2.getSaved()+" Remaining:"+(g2.getTarget()-g2.getSaved()));
System.out.print("Withdraw Amount:");
double a2=sc.nextDouble();
((SavingsGoal)g2).withdraw(a2);
}
break;

case 5:
s.listGoals();
System.out.print("Enter Account ID:");
int pid=sc.nextInt();

Goal g3=s.findGoal(pid);

if(g3!=null){
System.out.print("Monthly Contribution:");
double m=sc.nextDouble();

double rem=g3.getTarget()-g3.getSaved();
int months=(int)Math.ceil(rem/m);

System.out.println("Months required:"+months);
}
break;

case 6:
s.listGoals();
System.out.print("Enter ID to delete:");
int d=sc.nextInt();
s.deleteGoal(d);
break;

case 0:
System.exit(0);
}
}
catch(Exception e){
System.out.println("Invalid Input");
sc.nextLine();
}
}
}
}