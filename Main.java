import controller.ChocolateController;
import view.ChocolateView;

public class Main {

    public static void main(String[] args) {

        ChocolateView view =
                new ChocolateView();

        ChocolateController controller =
                new ChocolateController(view);

        while (true) {

            int choice = view.showMenu();

            switch (choice) {

                case 1:
                    controller.addChocolate();
                    break;

                case 2:
                    controller.viewChocolates();
                    break;

                case 3:
                    controller.updateQuantity();
                    break;

                case 4:
                    controller.deleteChocolate();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}