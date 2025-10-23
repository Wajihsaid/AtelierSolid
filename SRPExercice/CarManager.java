package SRPExercice;

import java.util.List;

public class CarManager {
    private final CarRepository _repository = new CarRepository();
    private final CarFormatter _formatter = new CarFormatter();
    private final CarEvaluator _evaluator = new CarEvaluator();

    public String getCarsNames() {
        return _formatter.formatCarsNames(_repository.getAllCars());
    }

    public Car getBestCar() {
        return _evaluator.getBestCar(_repository.getAllCars());
    }

    public Car getFromDb(String carId) {
        return _repository.getCarById(carId);
    }
}
