import kotlin.random.Random
fun main () {
//    val target = Random.nextInt(1, 51)
//    println("Угадай число от 1 до 50    ")
//    while (true) {
//        print("Введи число: ")
//        val vvod = readln().toInt()
//        when {
//            vvod < target -> println("Загаданное число больше.")
//            vvod > target -> println("Загаданное число меньше.")
//            else -> {
//                println("Поздравляю! Ты угадал число: $target")
//                break
//            }
//        }
//    }
//    println("напишите что нибудь")
//    val ch = readln()
//    var count = 0
//    val gl = "аеёиоуыэюяaeiou" // русские и английские гласные
//
//    for (i in ch.lowercase()) {
//        if (i in gl) {
//            count++
//        }
//    }
//    print(count)

//    println("напишите что нибудь")
//    var ch = readln().toInt()
//    while (ch != 0) {
//        println(ch)
//        ch--
//    }

    val p1 = "й ц у к е н г ш щ з х ъ ф ы в а п р о л д ж э я ч с м и т ь б ю"
    val part1 = p1.split(" ")
    val part2 = arrayOf("!","@","#","$","%","^","&","*")
    val part3 = arrayOf("0","1","2","3","4","5","6","7","8","9")
    val rand1 = (Math.random() * part1.size).toInt()
    val phrase = "${part1[rand1]}"

}
