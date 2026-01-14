package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour;
    private int minute;
    private int seconds;

    //CONSTRUCTOR HERE 
    //constructure should take in 3 parameters (int hour, int minute, int seconds)

    public Time(int hour, int minute, int seconds) {
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    //GETTERS 
 

    public String info(){
        String infoString = "";
        String h = String.valueOf(hour);
        String m = String.valueOf(minute);
        String s = String.valueOf(seconds);
        if (h.length() < 2) {
            String PaddedH = "0" + h;
             infoString += PaddedH + ":";
        } else {
            infoString += h + ":";
        }
        if (m.length() < 2) {
            String PaddedM = "0" + m;
            infoString += PaddedM + ":";
        } else {
            infoString += m + ":";
        }
        if (s.length() < 2) {
            String PaddedS = "0" + s;
            infoString += PaddedS;
        } else {
            infoString += s;
        }
        return infoString;
    }


    public void tick(){
      seconds++;
      if (seconds == 60) {
        seconds = 0;
        minute++;
      }
      if (minute == 60) {
        minute = 0;
        hour++;
      }
      if (hour == 24) {
        hour = 0;
      }
    }


    public void add(Time time2){
        this.hour += time2.hour;
        this.minute += time2.minute;
        this.seconds += time2.seconds;
    }
}

