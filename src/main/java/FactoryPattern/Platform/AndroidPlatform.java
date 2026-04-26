package FactoryPattern.Platform;

import FactoryPattern.Button.AndroidButton;
import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.AndroidDropdown;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Factory.AndroidUIFactory;
import FactoryPattern.Factory.UIFactory;

public class AndroidPlatform implements PlatformInterface {


    @Override
    public UIFactory createUIFactory() {
        return new AndroidUIFactory();
    }
}

