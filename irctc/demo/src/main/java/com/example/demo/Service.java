package com.example.demo;

public class Service {

    private final Repository repository;

    public Service(Repository repository) {
        this.repository = repository;
    }

    public Train addTrain(Train train) {
        train.setAvailableSeats(train.getTotalSeats());
        return repository.save(train);
    }
    public String getTrainName(Long trainNo) {
        Train train = repository.findById(trainNo)
                .orElseThrow(() -> new RuntimeException("Train not found"));

        return train.getName();
    }


    public int getAvailableSeats(Long trainNo) {
        Train train = repository.findById(trainNo)
                .orElseThrow(() -> new RuntimeException("Train not found"));
        return train.getAvailableSeats();
    }

    public String bookSeats(Long trainNo, int seats) {

        Train train = repository.findById(trainNo)
                .orElseThrow(() -> new RuntimeException("Train not found"));
        if (train.getAvailableSeats() >= seats) {

            train.setAvailableSeats(
                    train.getAvailableSeats() - seats
            );
            repository.save(train);

            return "Booking Successful";
        }

        return "Seats not available";
    }
}
