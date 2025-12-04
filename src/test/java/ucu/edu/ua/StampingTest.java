package ucu.edu.ua;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ucu.edu.ua.Task2.Group;
import ucu.edu.ua.Task2.Signature;

class StampingTest {

    @Test
    void testGroupStamping() {
        Group<Integer> group = new Group<>();

        Signature<Integer> signature = new Signature<>(x -> {
        });

        group.addTask(signature);

        group.apply(10);

        String groupHeader = signature.getHeader("groupId");

        Assertions.assertNotNull(groupHeader, "Header 'groupId' should not be null");
        Assertions.assertEquals(group.groupUuid, groupHeader, "Task should be stamped with Group UUID");
    }

    @Test
    void testNestedGroupStamping() {
        Group<Integer> mainGroup = new Group<>();
        Group<Integer> nestedGroup = new Group<>();
        Signature<Integer> task = new Signature<>(x -> {
        });

        nestedGroup.addTask(task);
        mainGroup.addTask(nestedGroup);

        mainGroup.apply(5);

        Assertions.assertEquals(mainGroup.groupUuid, nestedGroup.getHeader("groupId"));
        Assertions.assertEquals(nestedGroup.groupUuid, task.getHeader("groupId"));
    }
}