package FactoryPattern.Factory;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.ISOButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.IOSDropdown;

public class IOSUIFactory implements UIFactory {
    @Override
    public ButtonInterface createButton() {
        return new ISOButton();
    }

    @Override
    public DropdownInterface createDropdown() {
        return new IOSDropdown();
    }
}
