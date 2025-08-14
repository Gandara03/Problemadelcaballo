package org.example.util;

import static org.example.model.Backtracking.resolverRecorridoCaballo;
import static org.example.model.BranchAndBound.resolverRecorridoCaballoBB;

public class Main {
    public static void main(String[] args) {
        //tablero de ajedrez de nXn, empezando en la posición [0,0]
        resolverRecorridoCaballo(5, 0, 0);
        resolverRecorridoCaballoBB(8,0,0);
    }
}