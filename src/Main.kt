fun main() {
    fun sumInRange(n:Int): Int{
        var sum = 0
        for(i in 1..n){
            sum+=i
        }
        return sum
    }
    println(sumInRange(10))

    fun findMax(numbers:List<Int>):Int{
        var max = Int.MIN_VALUE
        for(number in numbers)
        {
            if(number>max)
            {
                max = number
            }
        }
        return max
    }
    println(findMax(listOf(2,7,1,53,2,8)))

    fun countVowels(text:String):Int
    {
        val vowels = "aeiouаеёиоуыэюяAEIOUАЕЁИОУЫЭЮЯ"
        var count = 0
        for(char in text)
        {
            if(char in vowels)
            {
                count++
            }
        }
        return count
    }
    println(countVowels(("Привет")))

    fun isPalindrome(text:String):Boolean
    {
        val cleanText = text.lowercase().replace("[^a-zа-я0-9]".toRegex(),"")
        return cleanText == cleanText.reversed()
    }
    println(isPalindrome("ыпфпрпы"))

    fun filterEvenNumbers(numbers:List<Int>): List<Int>
    {
        val result = mutableListOf<Int>()
        for (number in numbers)
        {
            if(number%2==0)
            {
                result.add(number)
            }
        }
        return result
    }
    println(filterEvenNumbers(listOf(1,2,3,4,5,6,6,7,8)))

    fun celsiusToFahrenheit(celsius:Double): Double{
        return celsius *9/5 + 32
    }
    println(celsiusToFahrenheit(0.0))

    fun printMultiplicationTable(n:Int){
        for(i in 1..10)
        {
            println("$n * $i = ${n * i}")
        }
    }
    printMultiplicationTable(5)

    fun countWords(text:String):Int{
        val words = text.trim().split("\\s+".toRegex())
        return words.size
    }
    println(countWords("Привет мир, это я"))

    fun isPrime(num: Int): Boolean {
        if (num < 2) return false
        if (num == 2) return true
        if (num % 2 == 0) return false
        for (i in 3..Math.sqrt(num.toDouble()).toInt() step 2) {
            if (num % i == 0) {
                return false
            }
        }
        return true
    }

    fun findPrimesUpTo(n: Int): List<Int> {
        if (n < 2) return emptyList()
        val primes = mutableListOf<Int>()
        for (num in 2..n) {
            if (isPrime(num)) {
                primes.add(num)
            }
        }
        return primes
    }
    println(findPrimesUpTo(20))

    fun charFrequency(text: String): Map<Char, Int>{
        val map = mutableMapOf<Char, Int>()
        var text = text.lowercase().replace("[^a-zа-я0-9]".toRegex(),"")
        for (char in text) {
           if (map.containsKey(char)) {
                map[char] = map[char]!! + 1
            } else {
                map[char] = 1
            }
        }
        return map
    }
    println(charFrequency("Привет мир"))

    fun reverseString(text: String): String{
        return text.reversed()
    }
    println(reverseString("блаблабла"))

    fun findMissingNumber(numbers: List<Int>): Int {
        for (i in 1..numbers.size + 1) {
            if (i !in numbers) {
                return i
            }
        }
        return -1
    }
    println(findMissingNumber(listOf(1,2,3,4,5,7,8)))

    fun areAnagrams(text1: String, text2: String): Boolean{
        if (text1.length != text2.length) return false
        for (i in text1) {
            if(i !in text2) return false
        }
        return true
    }
    println(areAnagrams("салат", "атлас"))

    fun sumOfDigits(number: Int): Int{
        var sum = 0
        var num = Math.abs(number)
        while (num > 0){
            sum += num % 10
            num /= 10
        }
        return sum
    }
    println(sumOfDigits(123))

    fun fibonacci(n: Int): Int{
        var result = 0
        for (i in 1..n){
            result += i
        }
        return result
    }
    println(fibonacci(4))

    fun findDuplicates(numbers: List<Int>): List<Int> {
        val seen = mutableSetOf<Int>()
        val duplicates = mutableSetOf<Int>()
        for (number in numbers) {
            if (number in seen) {
                duplicates.add(number)
            } else {
                seen.add(number)
            }
        }
        return duplicates.toList()
    }
    println(findDuplicates(listOf(1,2,3,4,4,5,1,5,6,7,8)))

    fun formatTime(seconds: Int): String {
        val hours = seconds / 3600
        val remainingAfterHours = seconds % 3600
        val minutes = remainingAfterHours / 60
        val secs = remainingAfterHours % 60
        val hoursStr = if (hours < 10) "0$hours" else hours.toString()
        val minutesStr = if (minutes < 10) "0$minutes" else minutes.toString()
        val secsStr = if (secs < 10) "0$secs" else secs.toString()
        return "$hoursStr:$minutesStr:$secsStr"
    }
    println(formatTime(2435))

    fun isPerfectNumber(n: Int): Boolean {
        if (n <= 1) return false
        var sum = 0
        for (i in 1 until n) {
            if (n % i == 0) {
                sum += i
            }
        }
        return sum == n
    }
    println(isPerfectNumber(6))

    fun isValidEmail(email: String): Boolean {
        if (email.isEmpty()) return false
        val atCount = email.count { it == '@' }
        if (atCount != 1) return false
        val parts = email.split("@")
        val name = parts[0]
        val domain = parts[1]
        if (name.isEmpty()) return false
        if (name.contains(" ")) return false
        if (!domain.contains(".")) return false
        val domainParts = domain.split(".")
        if (domainParts.size < 2) return false
        if (domainParts.any { it.isEmpty() }) return false
        return true
    }
    println(isValidEmail("pupkin@yandex.com"))
}