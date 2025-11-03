public class Dessert {
    // 1. 实例变量
    int flavor;
    int price;

    // 2. 静态变量，用于跟踪创建的甜点数量
    static int numDesserts = 0;

    // 3. 构造函数
    public Dessert(int flavor, int price) {
        this.flavor = flavor;
        this.price = price;
        // 每当创建一个新的 Dessert 对象时，计数器加一
        numDesserts++;
    }

    /**
     * 打印甜点的风味、价格以及到目前为止创建的甜点总数。
     */
    public void printDessert() {
        System.out.println(this.flavor + " " + this.price + " " + numDesserts);
    }

    /**
     * main 方法，程序的入口点。
     */
    public static void main(String[] args) {
        System.out.println("I love dessert!");

        /*
         * 以下是根据您描述的示例进行测试的代码（您可以取消注释来运行它）：
         * 
         * Dessert d1 = new Dessert(1, 2);
         * d1.printDessert(); // 应该打印 "1 2 1"
         * 
         * Dessert d2 = new Dessert(3, 4);
         * d2.printDessert(); // 应该打印 "3 4 2"
         */
    }
}