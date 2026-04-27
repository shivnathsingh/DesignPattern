package StrategyPattern.Client;

import StrategyPattern.PathCalculator.PathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.BikePathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.CarPathCalculator;
import StrategyPattern.PathCalculator.PathCalculatorImp.WalkPathCalcultor;

public class GooggleMap {

    public static void main(String [] args)
    {

        String src="A";
        String dst="B";
        String mode="WALK";
        PathCalculator pc;
        if(mode=="CAR")
        {
            pc=new CarPathCalculator();
        }else if(mode=="BIKE")
        {
            pc= new BikePathCalculator();
        }else
        {
            pc=new WalkPathCalcultor();
        }

        // calculate path

        String path=pc.pathCalculator(src,dst);
        System.out.println(path);

    }
}
