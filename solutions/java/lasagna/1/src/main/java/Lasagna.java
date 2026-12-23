public class Lasagna {

    // Tarea 1: Definir el tiempo esperado en el horno (40 minutos)
    public int expectedMinutesInOven() {
        return 40;
    }

    // Tarea 2: Calcular el tiempo restante en el horno
    public int remainingMinutesInOven(int actualMinutesInOven) {
        return expectedMinutesInOven() - actualMinutesInOven;
    }

    // Tarea 3: Calcular el tiempo de preparación según las capas (2 min por capa)
    public int preparationTimeInMinutes(int numberOfLayers) {
        return numberOfLayers * 2;
    }

    // Tarea 4: Calcular el tiempo total transcurrido (preparación + horno)
    public int totalTimeInMinutes(int numberOfLayers, int actualMinutesInOven) {
        return preparationTimeInMinutes(numberOfLayers) + actualMinutesInOven;
    }
}