package command;

public class Main {
    public static void main(String[] args) {

        RemoteControl remoteControl = new RemoteControl();

        Light livingRoomLight = new Light("Living Room");
       Light kitchenLight = new Light("Kitchen");

        CeilingFan ceilingFan = new CeilingFan("Living Room");
        GarageDoor garageDoor = new GarageDoor("Garage Door");

        TV tv = new TV("Living Room");
        Hottub hottub = new Hottub();

        Stereo stereo = new Stereo("Living Room");

//        LightOnCommand lightOnCommand = new LightOnCommand(light);
//        LightOffCommand lightOffCommand = new LightOffCommand(light);
//        StereoOnCommand stereoOnCommand = new StereoOnCommand(stereo);
//        StereoOffCommand stereoOffCommand = new StereoOffCommand(stereo);
//        HottubOnCommand hottubOnCommand = new HottubOnCommand(hottub);
//        HottubOffCommand hottubOffCommand = new HottubOffCommand(hottub);
//        TvOnCommand tvOnCommand = new TvOnCommand(tv);
//        TvOffCommand tvOffCommand = new TvOffCommand(tv);

//        Command[] partyOn = {lightOnCommand, stereoOnCommand, hottubOnCommand, tvOnCommand};
//        Command[] partyOff = {lightOffCommand,stereoOffCommand,hottubOffCommand,tvOffCommand};

//        MacroCommand partyOnMacro = new MacroCommand(partyOn);
//        MacroCommand partyOffMacro = new MacroCommand(partyOff);

       remoteControl.setCommand(0, livingRoomLight::on,livingRoomLight::off);


       remoteControl.setCommand(0,livingRoomLight::on,livingRoomLight::off);
       remoteControl.setCommand(1,kitchenLight::on,kitchenLight::off);
       remoteControl.setCommand(2,ceilingFan::on,ceilingFan::off);

        Command stereoCD = () -> {
            stereo.on();stereo.setCD();stereo.setVolume(11);
        };

        remoteControl.setCommand(3,stereoCD,stereo::off);
        remoteControl.setCommand(4,garageDoor::up,garageDoor::down);

        System.out.println(remoteControl);

        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        remoteControl.onButtonWasPushed(1);
        remoteControl.offButtonWasPushed(1);
        remoteControl.onButtonWasPushed(2);
        remoteControl.offButtonWasPushed(2);
        remoteControl.onButtonWasPushed(3);
        remoteControl.offButtonWasPushed(3);

//        System.out.println(remoteControl);
//        System.out.println("Macro On");
//        remoteControl.onButtonWasPushed(0);
//        System.out.println("Macro Off");
//        remoteControl.offButtonWasPushed(0);
//        remoteControl.undoButtonWasPushed();

//       LightOnCommand lightOnCommand1 = new LightOnCommand(light2);
//       LightOffCommand lightOffCommand1 = new LightOffCommand(light2);
//
//       CeilingFanMediumCommand ceilingFanMediumCommand = new CeilingFanMediumCommand(ceilingFan);
//       CeilingFanOffCommand ceilingFanOffCommand = new CeilingFanOffCommand(ceilingFan);
//       CeilingFanHighCommand ceilingFanHighCommand = new CeilingFanHighCommand(ceilingFan);
//
//       GarageDoorUpCommand garageDoorUpCommand = new GarageDoorUpCommand(garageDoor);
//       GarageDoorDownCommand garageDoorDownCommand = new GarageDoorDownCommand(garageDoor);
//
//       StereoOnWithCDCommand stereoOnWithCDCommand = new StereoOnWithCDCommand(stereo);
//       StereoOffCommand stereoOffCommand = new StereoOffCommand(stereo);


//       remoteControl.setCommand(0,lightOnCommand,lightOffCommand);
//       remoteControl.setCommand(1,lightOnCommand1,lightOffCommand1);
//
//       remoteControl.setCommand(2,ceilingFanOnCommand,ceilingFanOffCommand);
//
//       remoteControl.setCommand(3,garageDoorUpCommand,garageDoorDownCommand);
//
//       remoteControl.setCommand(4,stereoOnWithCDCommand,stereoOffCommand);

//        remoteControl.setCommand(0,ceilingFanMediumCommand,ceilingFanOffCommand);
//        remoteControl.setCommand(1,ceilingFanHighCommand,ceilingFanOffCommand);


//        remoteControl.onButtonWasPushed(0);
//        remoteControl.offButtonWasPushed(0);
//        System.out.println(remoteControl);
//        remoteControl.undoButtonWasPushed();
////        remoteControl.offButtonWasPushed(0);
//        remoteControl.onButtonWasPushed(1);
//        System.out.println(remoteControl);
//        remoteControl.undoButtonWasPushed();

//        remoteControl.onButtonWasPushed(1);
//        remoteControl.offButtonWasPushed(1);
//        remoteControl.onButtonWasPushed(2);
//        remoteControl.offButtonWasPushed(2);
//        remoteControl.onButtonWasPushed(3);
//        remoteControl.offButtonWasPushed(3);
//        remoteControl.onButtonWasPushed(4);
//        remoteControl.offButtonWasPushed(4);

    }
}
