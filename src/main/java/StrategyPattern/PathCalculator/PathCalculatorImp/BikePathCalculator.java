package StrategyPattern.PathCalculator.PathCalculatorImp;

import StrategyPattern.PathCalculator.PathCalculator;

public class BikePathCalculator implements PathCalculator {
    @Override
    public String pathCalculator(String src, String dst) {
        return "BikePath calculator";
    }
}
