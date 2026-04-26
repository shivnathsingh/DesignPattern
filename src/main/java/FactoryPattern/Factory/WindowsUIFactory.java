package FactoryPattern.Factory;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Button.WindowsButton;
import FactoryPattern.Dropdown.DropdownInterface;
import FactoryPattern.Dropdown.WindowDropdown;

public class WindowsUIFactory implements UIFactory{
    @Override
    public ButtonInterface createButton() {
        return new WindowsButton();
    }

    @Override
    public DropdownInterface createDropdown() {
        return new WindowDropdown();
    }
}
