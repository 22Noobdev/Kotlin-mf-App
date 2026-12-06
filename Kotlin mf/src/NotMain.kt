fun multiply(num1: Int, num2: Int){
    val result = num1 * num2
    println("The answer is: $result")
}
fun main() {
    // Prints hello world
    println("Hello, World!")

    // Prints name and age
    print("Enter your name: ")
    val name = readln().replaceFirstChar { it.uppercase() }
    println("Hello, $name!")
    print("Enter your age: ")
    val age = readln().toInt()
    println("You are $age years old!\n")

/*  // Counts 1-100
*    Before ❌
*    println("Counting from 1 to 100!")
*   for(i in 1..100)
*       if(i % 10 == 0)
*           println("%3d".format(i))
*       else
*           print("%3d, ".format(i))
*/
    //After ✅
    println("Counting from 1 to 100!")
    for (i in 1..100) {
        print("%3d%s".format(i, if(i%10==0) "\n" else ", "))
    }

    // Multiplication
    println("\nPlease input Num 1 and Num2 respectively:")
    multiply(num1 = readln().toInt(), num2 = readln().toInt())

}