public class HotDog {

   // returns the number of combinations

   /// @returns Long of Count of combinations
   public long printMenu() {
      // sets the cnt of cominations to 1
      long cnt = 1;

      // prints the bare dog
      System.out.println("0 Dog in Bun" + " ".repeat(103) + "$0.99");

      // intergrate over 2^7 is 128. I will use the bineray form of 1-127 as my
      // diffent cobinations like 0000101, 0000011, 0000001, etc... One meaning it has
      // the topping and zero meaning it doesn't.
      for (int i = 1; i < 128; i++) {

         // Default price is .99 and I will add the prices onto this then reset every
         // loop.
         double priceTotal = 99;

         // The start of the string
         String workingItem = "Dog in Bun with ";

         // This will go through each bit checking if it is a one or zero and if its a
         // one what position it is in and adding the appropriate price and name to
         // string.
         for (int j = 0; j < 8; j++) {
            if (((i >> j) & 1) == 1) {
               switch (j) {
                  case 0:
                     workingItem += "ketchup, ";
                     priceTotal += 15;
                     break;
                  case 1:
                     workingItem += "mustard, ";
                     priceTotal += 17;
                     break;
                  case 2:
                     workingItem += "chopped onions, ";
                     priceTotal += 20;
                     break;
                  case 3:
                     workingItem += "tomato wedge, ";
                     priceTotal += 25;
                     break;
                  case 4:
                     workingItem += "sweet relish, ";
                     priceTotal += 30;
                     break;
                  case 5:
                     workingItem += "sport peppers, ";
                     priceTotal += 35;
                     break;
                  case 6:
                     workingItem += "sauerkraut, ";
                     priceTotal += 45;
                     break;
                  default:
                     break;
               }
            }

         }
         // counts the number of combinations.
         cnt++;
         // prints it in the required format, number in combination, the toppings on it,
         // the spaces to place price on the right side, and the price.
         System.out.println(i + " " + workingItem.substring(0, workingItem.length() - 2)
               + " ".repeat((116 - workingItem.length()) - (Integer.toString(i).length())) + "$" + priceTotal / 100);

      }
      //returns the number of combinations
      return cnt;
   }

   public static void main(String[] args) {
      HotDog obj = new HotDog();
      long count = obj.printMenu();
      assert count == 128;
   }

}
