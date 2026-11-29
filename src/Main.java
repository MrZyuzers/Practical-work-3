import java.util.Random;

public class Main {
    static final int[] SIZES = {10, 100, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000};
    static final int REPEATS = 5;
    static Random random = new Random(12345);

    // сюда складываем результаты, чтобы оптимизатор не выкинул вычисления
    static long check = 0;

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        System.out.println("check = " + check);
    }

    // задание 1: доступ по индексу array[index], гипотеза O(1)
    static void task1() {
        System.out.println("Задание 1. Доступ по индексу");
        System.out.println("N;замер1;замер2;замер3;замер4;замер5;среднее");

        for (int n : SIZES) {
            int[] array = new int[n];
            for (int i = 0; i < n; i++) {
                array[i] = i;
            }

            // заранее готовим последовательность индексов
            int[] indexes = new int[1000000];
            for (int i = 0; i < indexes.length; i++) {
                indexes[i] = random.nextInt(n);
            }

            // прогрев
            for (int w = 0; w < 3; w++) {
                runAccess(array, indexes);
            }

            double[] times = new double[REPEATS];
            for (int r = 0; r < REPEATS; r++) {
                long start = System.nanoTime();
                runAccess(array, indexes);
                long end = System.nanoTime();
                times[r] = (end - start) / (double) indexes.length;
            }
            printRow(n, times);
        }
        System.out.println();
    }

    static void runAccess(int[] array, int[] indexes) {
        int sum = 0;
        for (int i = 0; i < indexes.length; i++) {
            sum += array[indexes[i]];
        }
        check += sum;
    }

    // задание 2: бинарный поиск, гипотеза O(log n)
    static void task2() {
        String[] cases = {"первый", "случайный", "отсутствующий"};

        for (int c = 0; c < cases.length; c++) {
            System.out.println("Задание 2. Бинарный поиск. Случай: " + cases[c]);
            System.out.println("N;замер1;замер2;замер3;замер4;замер5;среднее");

            for (int n : SIZES) {
                int[] array = new int[n];
                for (int i = 0; i < n; i++) {
                    array[i] = i;
                }

                int target;
                if (c == 0) {
                    target = array[0];
                } else if (c == 1) {
                    target = array[random.nextInt(n)];
                } else {
                    target = n; // такого значения в массиве нет
                }

                int reps = 200000;

                for (int w = 0; w < 3; w++) {
                    runBinarySearch(array, target, reps);
                }

                double[] times = new double[REPEATS];
                for (int r = 0; r < REPEATS; r++) {
                    long start = System.nanoTime();
                    runBinarySearch(array, target, reps);
                    long end = System.nanoTime();
                    times[r] = (end - start) / (double) reps;
                }
                printRow(n, times);
            }
            System.out.println();
        }
    }

    static void runBinarySearch(int[] array, int target, int reps) {
        int result = 0;
        for (int r = 0; r < reps; r++) {
            result += binarySearch(array, target);
        }
        check += result;
    }

    static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (array[mid] == target) {
                return mid;
            }
            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // задание 3: линейный поиск, гипотеза O(N)
    static void task3() {
        String[] cases = {"первый", "случайный", "отсутствующий"};

        for (int c = 0; c < cases.length; c++) {
            System.out.println("Задание 3. Линейный поиск. Случай: " + cases[c]);
            System.out.println("N;замер1;замер2;замер3;замер4;замер5;среднее");

            for (int n : SIZES) {
                int[] array = new int[n];
                for (int i = 0; i < n; i++) {
                    array[i] = i;
                }

                int target;
                if (c == 0) {
                    target = array[0];
                } else if (c == 1) {
                    target = array[random.nextInt(n)];
                } else {
                    target = n; // такого нет
                }

                // повторяем поиск много раз, иначе время слишком маленькое
                int reps = 20000000 / n;

                for (int w = 0; w < 3; w++) {
                    runLinearSearch(array, target, reps);
                }

                double[] times = new double[REPEATS];
                for (int r = 0; r < REPEATS; r++) {
                    long start = System.nanoTime();
                    runLinearSearch(array, target, reps);
                    long end = System.nanoTime();
                    times[r] = (end - start) / (double) reps;
                }
                printRow(n, times);
            }
            System.out.println();
        }
    }

    static void runLinearSearch(int[] array, int target, int reps) {
        int result = 0;
        for (int r = 0; r < reps; r++) {
            result += linearSearch(array, target);
        }
        check += result;
    }

    static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // задание 4: подсчет элементов больше target, гипотеза O(N)
    static void task4() {
        String[] cases = {"все подходят", "случайное количество", "никто не подходит"};

        for (int c = 0; c < cases.length; c++) {
            System.out.println("Задание 4. Подсчет по условию. Случай: " + cases[c]);
            System.out.println("N;замер1;замер2;замер3;замер4;замер5;среднее");

            for (int n : SIZES) {
                int[] array = new int[n];
                for (int i = 0; i < n; i++) {
                    array[i] = i;
                }

                int target;
                if (c == 0) {
                    target = -1; // все элементы больше
                } else if (c == 1) {
                    target = random.nextInt(n);
                } else {
                    target = n; // никто не больше
                }

                int reps = 20000000 / n;

                for (int w = 0; w < 3; w++) {
                    runCountGreater(array, target, reps);
                }

                double[] times = new double[REPEATS];
                for (int r = 0; r < REPEATS; r++) {
                    long start = System.nanoTime();
                    runCountGreater(array, target, reps);
                    long end = System.nanoTime();
                    times[r] = (end - start) / (double) reps;
                }
                printRow(n, times);
            }
            System.out.println();
        }
    }

    static void runCountGreater(int[] array, int target, int reps) {
        int result = 0;
        for (int r = 0; r < reps; r++) {
            result += countGreater(array, target);
        }
        check += result;
    }

    static int countGreater(int[] array, int target) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > target) {
                count++;
            }
        }
        return count;
    }

    // задание 5: свой алгоритм O(N) - поиск первого отрицательного элемента
    static void task5() {
        String[] cases = {"лучший", "средний", "худший"};

        for (int c = 0; c < cases.length; c++) {
            System.out.println("Задание 5. Первый отрицательный. Случай: " + cases[c]);
            System.out.println("N;замер1;замер2;замер3;замер4;замер5;среднее");

            for (int n : SIZES) {
                int[] array = new int[n];
                for (int i = 0; i < n; i++) {
                    array[i] = i;
                }

                if (c == 0) {
                    array[0] = -1; // отрицательный сразу в начале
                } else if (c == 1) {
                    array[n / 2] = -1; // отрицательный в середине
                }
                // в худшем случае отрицательных нет вообще

                int reps = 20000000 / n;

                for (int w = 0; w < 3; w++) {
                    runFirstNegative(array, reps);
                }

                double[] times = new double[REPEATS];
                for (int r = 0; r < REPEATS; r++) {
                    long start = System.nanoTime();
                    runFirstNegative(array, reps);
                    long end = System.nanoTime();
                    times[r] = (end - start) / (double) reps;
                }
                printRow(n, times);
            }
            System.out.println();
        }
    }

    static void runFirstNegative(int[] array, int reps) {
        int result = 0;
        for (int r = 0; r < reps; r++) {
            result += firstNegative(array);
        }
        check += result;
    }

    static int firstNegative(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                return i;
            }
        }
        return -1;
    }

    // печать строки таблицы: N, 5 замеров и среднее
    static void printRow(int n, double[] times) {
        double sum = 0;
        for (int i = 0; i < times.length; i++) {
            sum += times[i];
        }

        System.out.print(n + ";");
        for (int i = 0; i < times.length; i++) {
            System.out.print(times[i] + ";");
        }
        System.out.println(sum / times.length);
    }
}
