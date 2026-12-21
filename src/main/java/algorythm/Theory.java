package algorythm;

public class Theory {
    /*

    //TODO Алгоритмическая сложность
    Complexity Class	Name	        Example in Java	n=1,000	n=1,000,000
    O(1)	            Constant	    array[i], HashMap.get, ArrayList.get(i)	1	1
    O(log n)	        Logarithmic	    TreeMap.get, binary search Arrays.binarySearch, PriorityQueue.poll	~10	~20
    O(n)	            Linear	        ArrayList traversal, HashMap traversal, stream().filter()	1,000	1,000,000
    O(n log n)	        Linearithmic	Collections.sort, Arrays.sort (objects), TreeMap construction	~10,000	~20,000,000
    O(n²)	            Quadratic	    Nested loops, LinkedList.get(i) in a loop, bubble sort	1,000,000	10¹² (hours)
    O(n³)	            Cubic	        Triple loops, naive matrix multiplication	10⁹	10¹⁸ (won't live to see it)
    O(2ⁿ)	            Exponential	    Naive subset enumeration, recursive Fibonacci without memoization	2¹⁰⁰⁰ (astronomical)	—
    O(n!)	            Factorial	    Permutation enumeration (TSP brute-force)	1000!	—

    Амортизация в ArrayList / HashMap: add в ArrayList обычно O(1), но при расширении массива происходит копирование — O(n).
    Это называется амортизированной сложностью: редкие дорогие операции «размазываются» по множеству дешёвых .
    На практике это означает редкие «тормоза» при добавлении, что критично для latency-чувствительных систем.

    Память и объекты: В Java каждый объект в куче имеет заголовок (16 байт).
    LinkedList хранит каждый элемент в отдельном объекте Node (ссылка + prev + next + заголовок).
    Для миллиона элементов это гигантский оверхед по сравнению с ArrayList, который хранит данные в одном массиве.
    ArrayList почти всегда эффективнее по памяти.

    //TODO Сложность Stream API
    filter, map — O(n) (линейный проход).
    sorted — O(n log n).
    distinct() — O(n) в среднем (использует HashSet внутри)

    Как считать сложность на практике — алгоритм
    Определи n — размер входа (длина массива, число узлов, размер матрицы).
    Найди доминирующие циклы и рекурсию.
    Считай вложенность:
        последовательные циклы: O(a) + O(b) = O(max(a,b));
        вложенные: O(a) × O(b);
        условие внутри цикла: берём худший случай.
    Для рекурсии запиши T(n) и реши (подстановка / дерево / Master Theorem).
    Отбрось константы и младшие члены: 3n² + 5n + 100 = O(n²).
    Правило «худшего случая по умолчанию»: если не сказано иное, O(...) означает верхнюю границу для наихудшего входа.
    */
}
