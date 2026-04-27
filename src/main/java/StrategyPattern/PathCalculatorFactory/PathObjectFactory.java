package StrategyPattern.PathCalculatorFactory;

import StrategyPattern.PathCalculator.PathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.BikePathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.CarPathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.WalkPathCalcultor;

public class PathObjectFactory {


    // Optimization
    static BikePathCalculator bikePathCalculator=new BikePathCalculator();
    static CarPathCalculator carPathCalculator=new CarPathCalculator();
    static WalkPathCalcultor walkPathCalcultor=new WalkPathCalcultor();

    public static PathCalculator  findPathObject(String mode)
    {
        // here we are creating object every time so we can do some optimization
        if(mode=="CAR")
        {
           return  carPathCalculator;
        }else if(mode=="BIKE")
        {
           return  bikePathCalculator;
        }
        return walkPathCalcultor;
    }

}
