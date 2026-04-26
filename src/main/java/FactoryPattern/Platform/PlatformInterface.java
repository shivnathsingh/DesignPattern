package FactoryPattern.Platform;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.DropdownInterface;

public  interface PlatformInterface {

    // below are normal factory methods
    ButtonInterface createButton();
    DropdownInterface createDropDown();
   // MenuInterface createMenu();
/*
But now factory method will increase so now need to break this interface and use Abstract factory method

 */
}
