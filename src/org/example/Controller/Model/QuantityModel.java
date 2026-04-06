package org.example.Controller.Model;

import org.example.Controller.Interface.IMeasurable;

public class QuantityModel<U extends IMeasurable> {
    public double value;
    public U unit;

    public QuantityModel(double value, U unit) {
        this.value = value;
        this.unit = unit;
    }
}
