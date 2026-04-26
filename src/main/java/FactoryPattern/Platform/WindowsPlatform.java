package FactoryPattern.Platform;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.WindowsButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.WindowDropdown;
import FactoryPattern.Factory.UIFactory;
import FactoryPattern.Factory.WindowsUIFactory;

public class WindowsPlatform implements PlatformInterface {

    @Override
    public UIFactory createUIFactory() {
        return new WindowsUIFactory();
    }
}
