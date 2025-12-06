package Algorithms;

import java.util.Comparator;
import java.util.List;

public class CustomSort {

    // Generic Merge Sort
    public static <T> void mergeSort(List<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<T> left = list.subList(0, mid);
        List<T> right = list.subList(mid, list.size());

        mergeSort(left, comparator);
        mergeSort(right, comparator);

        merge(list, left, right, comparator);
    }

    private static <T> void merge(List<T> result,
                                  List<T> left,
                                  List<T> right,
                                  Comparator<T> comparator) {

        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                result.set(k++, left.get(i++));
            } else {
                result.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) {
            result.set(k++, left.get(i++));
        }

        while (j < right.size()) {
            result.set(k++, right.get(j++));
        }
    }
}

