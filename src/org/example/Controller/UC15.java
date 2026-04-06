package org.example.Controller;

import org.example.Controller.Controller.QuantityMeasurementController;
import org.example.Controller.Repository.QuantityMeasurementCacheRepository;
import org.example.Controller.Service.QuantityMeasurementServiceImpl;

public class UC15 {
    public static void main(String[] args) {

        var repo = QuantityMeasurementCacheRepository.getInstance();
        var service = new QuantityMeasurementServiceImpl(repo);
        var controller = new QuantityMeasurementController(service);

        controller.performOperations();
    }
}