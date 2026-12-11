public class InvalidEquipmentException extends RuntimeException {
    public InvalidEquipmentException(int id, String classe) {
        super("Equipamento " + id + " inválido para " + classe);
    }
}
