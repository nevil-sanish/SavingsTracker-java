package service;
import model.*;

public class SavingsService{

Goal[] goals=new Goal[20];
int count=0;

public void addGoal(SavingsGoal g){
if(count<goals.length)goals[count++]=g;
}

public void listGoals(){
for(int i=0;i<count;i++){
goals[i].display();
SavingsGoal sg=(SavingsGoal)goals[i];
System.out.println(progressBar(sg.calculateProgress()));
}
}

public String progressBar(double p){
int bars=(int)(p/5);
String s="[";
for(int i=0;i<20;i++){
if(i<bars)s+="|";
else s+="-";
}
return s+"] "+p+"%";
}

public Goal findGoal(int id){
for(int i=0;i<count;i++){
if(goals[i].getId()==id)return goals[i];
}
return null;
}

public void deleteGoal(int id){
for(int i=0;i<count;i++){
if(goals[i].getId()==id){
for(int j=i;j<count-1;j++)goals[j]=goals[j+1];
count--;
break;
}
}
}
}