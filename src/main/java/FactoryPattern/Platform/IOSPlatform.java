package FactoryPattern.Platform;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.ISOButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.IOSDropdown;

public class IOSPlatform implements PlatformInterface {
    @Override
    public ButtonInterface createButton() {
        return new ISOButton();
    }

    @Override
    public DropdownInterface createDropDown() {
        return new IOSDropdown();
    }
}
