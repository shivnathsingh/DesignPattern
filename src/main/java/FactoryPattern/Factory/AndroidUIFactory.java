package FactoryPattern.Factory;

import FactoryPattern.Button.AndroidButton;
import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.AndroidDropdown;
import FactoryPattern.Dropdown.DropdownInterface;

public class AndroidUIFactory implements UIFactory{

    @Override
    public ButtonInterface createButton() {
        return new AndroidButton();
    }

    @Override
    public DropdownInterface createDropdown() {
        return new AndroidDropdown();
    }
}
