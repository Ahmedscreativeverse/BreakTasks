package ac;

public class AC {
    private boolean powerOn;
    private int temperature;

    public boolean isOff() {
        return powerOn == false;
    }

    public void turnOnAC() {
        powerOn = true;
        temperature = 24;
    }

    public void turnOffAC() {
        powerOn = false;
    }

    public void increaseTemperature() {
        if (powerOn == false) return;
        if (temperature == 30) return;
        temperature = temperature + 1;
    }

    public void decreaseTemperature() {
        if (powerOn == false) return;
        if (temperature == 16) return;
        temperature = temperature - 1;
    }

    public int getTemperature() {
        if (powerOn == true) return temperature;
        return -1;
    }
}