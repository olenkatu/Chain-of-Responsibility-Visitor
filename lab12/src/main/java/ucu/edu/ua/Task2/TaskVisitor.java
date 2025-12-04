package ucu.edu.ua.Task2;

public interface TaskVisitor {
    void visit(Signature<?> signature);

    void visit(Group<?> group);
}