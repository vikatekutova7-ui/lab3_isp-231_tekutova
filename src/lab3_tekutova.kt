//fun main() {
//    var number = 1
//    while (number <= 5) {
//        println("число: $number")
//        number++
//    }
//    var number = 1
//    while (number <= 10){
//        println(number)
//        number++
//        if (number == 5){
//            println("останавливаемся на $number")
//            break
//    var number = 0
//    while (number <= 10){
//        number++
//        if (number == 3){
//            println("останавливаемся на $number")
//            continue
//        }
//        println(number)
//    }
//    println("напишите что-нибудь(для выхода 'выход'):")
//    while (true){
//        val input = readLine()
//        if (input == "выход"){
//            println("до свидания")
//            break
//        }
//        println("вы введи $input")
//    }
//    var letter = 'A'
//    while (letter <= 'Z'){
//        print(letter)
//        letter++
//    }
//    var level = 0
//    println("добро пожаловать в подземелье")
//    while (level<5){
//        println("\nВы на уровне $level")
//        println("выберите действие: [1] вперед [2] осмотреться [3] сдаться")
//        val input = readLine()
//        when (input){
//
//            "1" -> {
//                level++
//                println("вы переходите на уровень $level")
//            }
//            "2" -> {
//                println("вы осматриваетесь. тут ничего интересного")
//                continue
//            }
//            "0" -> {
//                println("вы сдались.игра окончена")
//                continue
//            }
//            else -> {
//                println("неверный ввод. попробуйте снова")
//            }
//        }
//        if (level == 5)
//            println("поздравляем! вы выбрались из подземелья")
//    }
//    var number: Int
//    do {
//        print("введите число больше 10:")
//        number = readln().toInt()
//    } while (number<=10)
//    println("спасибо! вы ввели $number")
//    print("введите пароль: ")
//    var password: String? = readln()
//    while (password != "qwerty"){
//        print("введите пароль")
//        password = readln()
//    }
//    println("доступ разрешен")
//    var password: String?
//    do {
//        print("введите пароль: ")
//        password = readln()
//    } while (password != "qwerty")
//    println("доступ разрешен")
//    for (i in 1..5 ){
//        println("шаг $i")
//    }
//    val fruits = listOf("apple", "banana", "cherry")
//    for (fruit in fruits){
//        println("фрукт: $fruit")
//    }
//    val sentence = "kotlin is awesome"
//    val words = sentence.split(" ")
//    print(words)
//    val data = "apple, banana, orange"
//  val fruits = data.split(",")
//    for (fruit in fruits){
//        println(fruit)
//    }
//    val messy = "word1, word2; word3|word4"
//    val parts = messy.split(",", ";", "|")
//    println(parts)
//    val fullName = " Иванов Иван"
//    val parts = fullName.split(" ")
//    val lastName = parts[0]
//    val firstName = parts[1]
//    println("фамилия: $lastName, имя: $firstName")
//    print("введите числа через пробел: ")
//    val input = readln()
//    val numbers = input.split(" ")
//    var sum = 0
//    for (n in numbers) {
//        sum += n.toInt()
//    }
//    println("сумма чисел: $sum")
//    print("введите первое числоб знак операции и второе число через пробел: ")
//    val input = readln().split(" ")
//    val symbol = input[1]
//    val firstNumber = input[0].toDouble()
//    val secondNumber = input[2].toDouble()
//    var result = 0.0
//    when (symbol){
//    "/" -> result = firstNumber/secondNumber
//    "+" -> result = firstNumber+secondNumber
//    "-" -> result = firstNumber-secondNumber
//    "*" -> result = firstNumber*secondNumber
//    else -> println("неккоректный ввод")
//    }
//    println("$firstNumber $symbol $secondNumber = $result")
//}

//import kotlin.random.Random
//fun main(){
//    println(Random.nextLong())
//    println(Random.nextFloat())
//    println(Random.nextDouble())
//    val target = Random.nextInt(from = 1, until = 100)
//    println("угадай число от 1 до 100")
//    while (true){
//        print("ведите число: ")
//        val input = readln().toInt()
//    when {
//        input < target -> println("загаданное число больше")
//        input > target -> println("загаданное число меньше")
//        else ->{
//            println("поздравляю! ты угадал число: $target")
//            break
//        }
//    }
//
//    }
//    val dice1 = Random.nextInt(from = 1, until = 7)
//    val dice2 = Random.nextInt(from = 1, until = 7)
//    val sum = dice2+dice1
//    println("первый кубик : $dice1")
//    println("второй кубик : $dice2")
//    println("сумма : $sum")
//    val part1 = arrayOf("опытный", "безумный", "легендарный", "скрытый", "гигачад")
//    val part2 = arrayOf("стрелок", "геймер", "воин", "волшебник", "трейдер")
//    val part3 = arrayOf("из CSGO", "на максималках", "из будущего", "в бане у габена", "с проклятым лутом")
//    val rand1 = (Math.random() * part1.size).toInt()
//    val rand2 = (Math.random() * part2.size).toInt()
//    val rand3 = (Math.random() * part3.size).toInt()
//    val phase = "${part1[rand1]} ${part2[rand2]} ${part3[rand3]}"
//    println("ваш титул: $phase")
//дз
//1
//import kotlin.random.Random
//fun main(){
//    println(Random.nextLong())
//    println(Random.nextFloat())
//    println(Random.nextDouble())
//    val target = Random.nextInt(from = 1, until = 50)
//    print("угадай число от 1 до 50")
//    while (true) {
//        print("ведите число: ")
//        val input = readln().toInt()
//        when {
//            input < target -> println("больше")
//            input > target -> println("меньше")
//            else -> {
//                println("поздравляю! ты угадал число: $target")
//                break
//            }
//        }
//    }
//2
//    print("введите строку:")
//    val input = readln()
//    val glasnie = "aeiouAEIOUаеёиоуыэюяАЕЁИОУЫЭЮЯ"
//    var count = 0
//    for (i in input) {
//        if (i in glasnie) {
//            count++
//        }
//    }
//    println("количество гласных букв: $count")
//3
//    print("введите число:")
//    val n = readln().toInt()
//    var i = n
//    while (i >= 1) {
//        println(i)
//        i--
//    }
//4
//    val len = Random.nextInt(8, 17)
//    val lowletters = ('a'..'z').toList()
//    val upletters = ('A'..'Z').toList()
//    val digits = ('0'..'9').toList()
//    val special = listOf('!', '@', '#', '$', '%', '^', '&', '*', '(', ')')
//    val all = lowletters + upletters + digits + special
//    val password = StringBuilder()
//    password.append(lowletters.random())
//    password.append(upletters.random())
//    password.append(digits.random())
//    password.append(special.random())
//    for (i in 4 until len) {
//        password.append(all.random())
//    }
//    println("cгенерированный пароль: $password")
//}
//5
//    println("как тебя зовут?")
//        val name=readln()
//        println("сколько тебе лет?")
//        val age=readln().toInt()
//        println("какой твой любимый фильм?")
//        val film=readln()
//        println("какая твоя любимая игра?")
//        val game=readln()
//        val otz=listOf("ты крутой!","умничка","супер!")
//        println("имя $name")
//        println("все ответы $age, $film, $game")
//        println("отзыв $otz")
//}
//6
//        println("N= ")
//        val n=readln().toInt()
//        var sum=0
//        for (i in 1..n){
//            sum+=i
//    }
//    println(sum)

//7

//    for (i in 1..10){
//    println("бросок $i: ${Random.nextInt(1,7)}")}

//8


//    val a = Random.nextInt(0, 6)
//    val b = Random.nextInt(0, 6)
//    val c = Random.nextInt(0, 6)
//    println("Выпало: $a $b $c")
//    if (a == b && b == c) {
//        println("джекпот!")
//    }


//9
//     var balance = Random.nextInt(100, 1001)
//     var day = 1
//       while (balance > 0) {
//           val with = Random.nextInt(10, 101)
//           balance -= with
//           if (balance < 0) balance = 0
//           println("день $day: снято $with, остаток $balance")
//           day++
//       }

//       println("деньги закончились")

//10
//        val days = arrayOf("пн", "вт", "ср", "чт", "пт", "сб", "вс")
//
//        for (i in days.indices) {
//            val temp = Random.nextInt(-10, 31)
//            println("${days[i]}: $temp°C")
//
//            if (temp < 0) {
//                println(days[i])
//            }
//        }
//}
