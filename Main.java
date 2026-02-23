public class Main {
public static void main(String[] args) {
new B();
}
}
// クラスBにpublic B() { super("A"); this("B"); }　とコンストラクタブロック内に
//　同時にsuper(); this(); があるためコンパイルエラー