package ucu.edu.ua.Task1;

public record ATM() {
    public void process(int amount) {
        Section firtSection = new Section1000();
        firtSection.process(amount);
    }
}
