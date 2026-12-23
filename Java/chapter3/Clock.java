//3.14
public class Clock {
private  int hour ;
private int minute;
private int second;

public Clock (int hour,int minute,int second) {
if (hour > 23 ) {
this.hour=0;
}
else {
this.hour=hour;
}

if (minute > 59 ) {      
this.minute=0;
}
else {
this.minute=minute;
}


if (second>59 ) {
this.second=0; }
else {
this.second=second;
}
}

public void setHour (int hour) {
if (hour > 23 ) {
this.hour=0;
}
else {
this.hour=hour;
}
}

public int getHour() {
return hour;
}

public void setMinute (int minute) {
if (minute > 59 ) {      
this.minute=0;
}
else {
this.minute=minute;
}
}


public int getMinute () {
return minute;
}

public void setSecond (int second) {
if (second>59 ) {
this.second=0; }
else {
this.second=second;
}
}

public int getSecond() {
return second ; 
}

public  void displayTime (int hh,int mm , int ss) {
 
System.out.printf("""
===================================
Hour :  Minute : Second 

%d   :   %d    :  %d
""",
hh , mm , ss);
}



}
