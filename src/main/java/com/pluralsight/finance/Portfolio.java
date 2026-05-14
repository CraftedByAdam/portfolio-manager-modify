package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    public double getValue() {
        double value = 0;
        for (Valuable asset : assets) {
            value += asset.getValue();
        }
        return value;
    }

    public Valuable getMostValuable() {
        if  (assets.isEmpty()) {
            return null;
        }
        Valuable mostValuable = assets.get(0);
        double highestValue = mostValuable.getValue();

        for (Valuable asset : assets) {
            double assetValue = asset.getValue();
            if (assetValue > highestValue) {
                highestValue = assetValue;
                mostValuable = asset;
            }
        }
        return mostValuable;
    }
}
