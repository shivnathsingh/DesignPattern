package FactoryPattern.Platform;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.ISOButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.IOSDropdown;
import FactoryPattern.Factory.IOSUIFactory;
import FactoryPattern.Factory.UIFactory;

public class IOSPlatform implements PlatformInterface {
    @Override
    public UIFactory createUIFactory() {
        return new IOSUIFactory();
    }
}
