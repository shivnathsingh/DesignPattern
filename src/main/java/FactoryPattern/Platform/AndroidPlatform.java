package FactoryPattern.Platform;

import FactoryPattern.Button.AndroidButton;
import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.AndroidDropdown;
import FactoryPattern.Dropdown.DropdownInterface;

public class AndroidPlatform implements PlatformInterface {
    @Override
    public ButtonInterface createButton() {
        return new AndroidButton();
    }

    @Override
    public DropdownInterface createDropDown() {
        return new AndroidDropdown();
    }
}
