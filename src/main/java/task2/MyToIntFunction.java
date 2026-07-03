package task2;
@FunctionalInterface
public interface MyToIntFunction<T> {

    int applyAsInt(T val);

}
