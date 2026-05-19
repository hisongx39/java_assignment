public class Main {
    public static void main(String[] args) {
        Eagle eagle = new Eagle("Eagle1", 5, 6.5, 2.1);
        Snake snake = new Snake("Snake1", 3, 1.5, true);

        eagle.animalDetails();
        snake.animalDetails();
    }
}