package Bike;


public class Bike {

    private boolean isOn;
    private int speed;
    private int gear;

    public Bike() {
        this.isOn = false;
        this.speed = 0;
        this.gear = 1;
    }


    public void turnOn() {
        this.isOn = true;
    }


    public void turnOff() {
        this.isOn = false;
        this.speed = 0;
        this.gear = 1;
    }

    private void updateGear() {
        if (this.speed <= 20) {
            this.gear = 1;
        } else if (this.speed <= 30) {
            this.gear = 2;
        } else if (this.speed <= 40) {
            this.gear = 3;
        } else {
            this.gear = 4;
        }
    }


    public void accelerate() {
        if (!this.isOn) {
            throw new IllegalStateException("Bike is off. Please turn it on first.");
        }
        this.speed += this.gear;
        this.updateGear();
    }


    public void decelerate() {
        if (!this.isOn) {
            throw new IllegalStateException("Bike is off. Please turn it on first.");
        }
        this.speed -= this.gear;


        if (this.speed < 0) {
            this.speed = 0;
        }
        this.updateGear();
    }


    public boolean isOn() {

        return isOn;
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {

        return gear;
    }

    void setSpeed(int speed) {
        this.speed = speed;
        this.updateGear();
    }
}