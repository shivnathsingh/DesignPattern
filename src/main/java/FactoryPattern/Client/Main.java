package FactoryPattern.Client;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Factory.AndroidUIFactory;
import FactoryPattern.Factory.IOSUIFactory;
import FactoryPattern.Factory.UIFactory;
import FactoryPattern.Factory.WindowsUIFactory;
import FactoryPattern.Platform.AndroidPlatform;
import FactoryPattern.Platform.IOSPlatform;
import FactoryPattern.Platform.PlatformInterface;
import FactoryPattern.Platform.WindowsPlatform;

public class Main {

    public static void main(String [] args)
    {
        /*
        PlatformInterface p=new WindowsPlatform();
        ButtonInterface b=p.createButton();
        DropdownInterface d=p.createDropDown();
        p=new AndroidPlatform();
        b=p.createButton();
        d=p.createDropDown();
        p=new IOSPlatform();
        b=p.createButton();
        d=p.createDropDown();

         */

        //    Abstract Factory Design Pattern

        PlatformInterface platformInterface=new AndroidPlatform();
        UIFactory uiFactory=platformInterface.createUIFactory();
        uiFactory.createButton();
        uiFactory.createDropdown();

        platformInterface=new IOSPlatform();
        uiFactory=platformInterface.createUIFactory();
        uiFactory.createButton();
        uiFactory.createDropdown();

        platformInterface=new WindowsPlatform();
        uiFactory=platformInterface.createUIFactory();
        uiFactory.createButton();
        uiFactory.createDropdown();



    }
}
