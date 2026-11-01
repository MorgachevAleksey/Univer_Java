package com.fintech.practice5.task1;

import java.util.ArrayList;

public class Main {
    //Удаление дубликатов из ArrayList
    public static ArrayList<Object> removeDublicates(ArrayList<Object> collection){
        //Просто новый лист в который добавляются уникальные элементы, он и возвращается
        ArrayList<Object> noDublicates = new ArrayList<>();

        for (Object x : collection){
            if (!noDublicates.contains(x)){
                noDublicates.add(x);
            }
        }

        return noDublicates;
    }

    //Алгоритм линейного поиска элемента в массиве
    public static int indexSearch(int[] arr, int element){
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == element){
                return i;
            }
        }

        return -1;
    }

    //Максимум через compareTo
    public static Circle maxRadius(Circle[] circles){
        //Та же логика что и в следующем ниже методе
        Circle maxRadiusCircle = circles[0];

        for (Circle x : circles){
            if (x.getRadius().compareTo(maxRadiusCircle.getRadius()) > 0){
                maxRadiusCircle = x;
            }
        }

        return maxRadiusCircle;
    }

    //Максимум в двумерном массиве через compareTo
    public static int maxIn2DArray(int[][] arr){
        //вначале максимальным берем первый
        Integer max = arr[0][0];

        //а потом пробегаем по всем элементам и сравниваем с поледним максимальным - если текущий больше максимального - обновляем
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                Integer x = arr[i][j];

                if (x.compareTo(max) > 0){
                    max = x;
                }
            }
        }

        return max;
    }

    //Не выношу тестирование т.к. по заданию не просили отдельный класс - так что сразу здесь
    public static void main(String[] args){
        ArrayList<Object> collection = new ArrayList<>();
        collection.add("a");
        collection.add("a");
        collection.add("b");
        collection.add(1);
        collection.add(1);
        collection.add(2);

        System.out.println(removeDublicates(collection));

        int[] arr = {1, 2, 3, 4, 5};
        int n = 4;

        System.out.println(indexSearch(arr, n));
        System.out.println(indexSearch(arr, 10));

        Circle circle1 = new Circle(1);
        Circle circle2 = new Circle(100);
        Circle circle3 = new Circle(50);

        Circle[] circles = {circle1, circle2, circle3};

        System.out.println(maxRadius(circles).getRadius());

        int[][] arr2D = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println(maxIn2DArray(arr2D));
    }
}