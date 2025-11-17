import program5.Rectangle;
import program6.Product;

void main() {
//    PROGRAM 1
//    Person person = new Person("Jom", 25);
//    IO.println(person.greet());

//    PROGRAM 2
//    Fibonacci fibonacci = new Fibonacci();
//    fibonacci.getFibonacciSeries();

//    PROGRAM 3
//    NumProcessor np = new NumProcessor();
//    np.inputNumbers();
//    np.displayResults();

//    PROGRAM 4
//    Palindrome palindrome = new Palindrome();
//    palindrome.enterWord();

//    PROGRAM 5
//    Rectangle rectangle = new Rectangle(5, 6);
//    IO.println("The Area is: " + rectangle.calculateArea());

//    PROGRAM 6
    ArrayList<Product> products = new ArrayList<>();

    products.add(new Product("Apple", 25.00));
    products.add(new Product("Banana", 50.00));
    products.add(new Product("Orange", 75.00));
    products.add(new Product("Water", 100.00));
    products.add(new Product("Pear", 150.00));
    products.add(new Product("Cherry", 200.00));

    IO.println("List of products: ");
    for (Product product : products) {
        IO.println(product.toString());
    }

    Scanner scanner = new Scanner(System.in);
    System.out.print("\nEnter price limit: ");
    double limit = scanner.nextDouble();

    // Use stream, filter, lambda, and count
    long count = products.stream()
            .filter(p -> p.getPrice() > limit)
            .count();

    System.out.println("Number of products more expensive than " + limit + ": " + count);
}