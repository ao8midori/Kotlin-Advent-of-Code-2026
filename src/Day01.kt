import kotlin.collections.forEach

fun main() {
    fun part1(input: List<String>): Int {
        val counter = mutableMapOf<String, Int>()

        input.forEach{
                val i = counter[it] ?: 0
                counter[it] = i+1
        }

        var a = 0
        var b = 0
        var c = 0

        while(counter.isNotEmpty()) {
            val maxValue = counter.values.maxOrNull()
            val maxKey = counter.filterValues { it == maxValue }.keys.first().toInt()

            if(a==0) a= maxKey
            else if(b == 0) b = maxKey
            else if(c == 0) c = maxKey
            else break

            counter.remove(maxKey.toString())
        }

        // 頻出する数字を掛け合わせる
        val sum = a*b*c
        return sum
    }

    fun part2(input: List<String>): Int {
        val counter = mutableMapOf<String, Int>()

        input.forEach{
            val i = counter[it] ?: 0
            counter[it] = i+1
        }

        var a = 0
        var b = 0
        var c = 0

        while(counter.isNotEmpty()) {
            val minValue = counter.values.min()
            val minKey = counter.filterValues { it == minValue }.keys.first().toInt()

            if(a==0) a= minKey
            else if(b == 0) b = minKey
            else if(c == 0) c = minKey
            else break

            counter.remove(minKey.toString())
        }

        // 頻出する数字を掛け合わせる
        val sum = a*b*c
        return sum
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
