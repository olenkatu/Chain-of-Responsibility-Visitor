package ucu.edu.ua.Task1;

public record ATM() {
    public void process(int amount) {
        Section firstSection = new Section1000();
        firstSection.process(amount);
    }
}
