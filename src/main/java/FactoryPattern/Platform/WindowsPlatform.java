package FactoryPattern.Platform;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.WindowsButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.WindowDropdown;

public class WindowsPlatform implements PlatformInterface {
    @Override
    public ButtonInterface createButton() {
        return new WindowsButton();
    }

    @Override
    public DropdownInterface createDropDown() {
        return new WindowDropdown();
    }
}
