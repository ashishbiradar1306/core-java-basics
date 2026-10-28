
package generics;

public class Problem {
    public static void main(String[] args) {
        Box2 b1 = new Box2(10);
        System.out.println(b1.getValue());
    }
}

class Box2 {
    private int value;

    Box2(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
