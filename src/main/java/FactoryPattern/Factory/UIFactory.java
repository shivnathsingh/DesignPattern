package FactoryPattern.Factory;

import FactoryPattern.Button.ButtonInterface;
import FactoryPattern.Dropdown.DropdownInterface;

public interface UIFactory {

    ButtonInterface createButton();
    DropdownInterface createDropdown();
}
