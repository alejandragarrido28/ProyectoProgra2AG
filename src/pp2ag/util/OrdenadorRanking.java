package pp2ag.util;

import pp2ag.model.Jugador;

/**
 * Clase final con ordenación recursiva por puntos (merge sort).
 */
public final class OrdenadorRanking {

    /**
     * Ordena los primeros {@code n} elementos del arreglo por puntos descendente.
     */
    public final void ordenarPorPuntosDesc(Jugador[] arr, int n) {
        if (n <= 1 || arr == null) {
            return;
        }
        mergesortRec(arr, 0, n - 1);
    }

    private void mergesortRec(Jugador[] arr, int izq, int der) {
        if (izq >= der) {
            return;
        }
        int mid = (izq + der) / 2;
        mergesortRec(arr, izq, mid);
        mergesortRec(arr, mid + 1, der);
        merge(arr, izq, mid, der);
    }

    private void merge(Jugador[] arr, int izq, int mid, int der) {
        Jugador[] aux = new Jugador[der - izq + 1];
        int i = izq;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= der) {
            if (arr[i].getPuntos() >= arr[j].getPuntos()) {
                aux[k++] = arr[i++];
            } else {
                aux[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            aux[k++] = arr[i++];
        }
        while (j <= der) {
            aux[k++] = arr[j++];
        }
        for (int t = 0; t < aux.length; t++) {
            arr[izq + t] = aux[t];
        }
    }
}
