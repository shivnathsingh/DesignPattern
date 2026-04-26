package FactoryPattern.Client;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Platform.AndroidPlatform;
import FactoryPattern.Platform.IOSPlatform;
import FactoryPattern.Platform.PlatformInterface;
import FactoryPattern.Platform.WindowsPlatform;

public class Main {

    public static void main(String [] args)
    {
        PlatformInterface p=new WindowsPlatform();
        ButtonInterface b=p.createButton();
        DropdownInterface d=p.createDropDown();
        p=new AndroidPlatform();
        b=p.createButton();
        d=p.createDropDown();
        p=new IOSPlatform();
        b=p.createButton();
        d=p.createDropDown();
    }
}
