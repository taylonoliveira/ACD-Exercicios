public interface Rentables {
    String newRental(int id, int time, boolean hasLesson);
    String listAll();
    int size();
}
