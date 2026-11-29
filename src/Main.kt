
fun factorial(n: Int) : Long{
    var result = 1L
    for(index in 1..n){
        result *= index
    }
    return result
}
fun extractNumbers(text:String) : String{
    return text.filter{it.isDigit()}
}


fun main(){
    val history = mutableListOf<String>()
    var answer = "Y"
    while(answer.uppercase()=="Y"){
        print("შეიყვანეთ X:")
        val textX = readln()
        val resultX = extractNumbers((textX))
        println("რიცხვები : $resultX")
        val numbers1 = extractNumbers(textX)
        if (numbers1.isEmpty()) {
            println("ტექსტი უნდა შეიცავდეს მინიმუმ ერთ ციფრს:")
        } else {
            println("$numbers1")
        }
        print("შეიყვანეთ Y:")
        val textY = readln()
        val resultY = extractNumbers(textY)
        println("რიცხვები : $resultY")
        val numbers2 = extractNumbers(textY)
        if (numbers2.isEmpty()) {
            println(" ტექსტი უნდა შეიცავდეს მინიმუმ ერთ ციფრს : ")
        } else {
            println("$numbers2")
        }

        println("აირჩიეთ ოპერაცია")
        println("1. resultX / resultY")
        println("2. resultX % resultY")
        println("3. (resultX / resultY)!")
        print("არჩევანი")
        val  type = readln().toInt()
        when ( type){
            1 ->{if (resultY.toInt() == 0){
                println("შეცდომა: 0-ზე ოპერაცია აკრძალულია")
            }
            else{
                val  result = resultX.toInt() / resultY.toInt ()
                val text = "$resultX / $resultY = $result"
                println(text)
                history.add(text)
            }
            }
            2 ->{
                if (resultY.toInt() == 0){
                    println("შეცდომა: 0-ზე ოპერაცია აკრძალულია")
                }else{
                    val result = resultX.toInt() % resultY.toInt()
                    val text = "$resultX % $resultY = $result"
                    println(text)
                    history.add(text)
                }
            }
            3 -> {
                if(resultY.toInt() == 0 ) {
                    println("შეცდომა: 0-ზე ოპერაცია აკრძალულია")
                }else {
                    val div = resultX.toInt() / resultY.toInt()
                    val result = factorial(div)
                    val text = "($resultX / $resultY)! = $result"
                    println(text)
                    history.add(text)
                }
            }
            else -> println("არასწორი არჩევანი")
        }
        print("გსურთ კიდევ ერთი გამოთვლა? (Y/N) : ")
        answer = readln().uppercase()
    }
    println("გამოთვლების ისტორია:")
    for(item in history){
        println(item)
    }
    println("პროგრამა დასრულდა")

}
