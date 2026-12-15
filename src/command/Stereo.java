package command;

public class Stereo {
    String room;

    public Stereo(String room) {
        this.room = room;
    }

    public void on(){
        System.out.println("Stereo is on in " + room);
    }
    public void off(){
        System.out.println("Stereo is off in " + room);
    }
    public void setCD(){}
    public void setDVD(){}
    public void setRadio(){}
    public void setVolume(int volumeLevel){}

}
