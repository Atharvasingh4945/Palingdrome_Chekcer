public class Palindromecheckerapp {
    public static void main (String[] args){
                String str = "madam";
                String reversed = "";

                for (int i = str.length() - 1; i >= 0; i--) {
                    reversed += str.charAt(i);
                }

                if (str.equals(reversed)) {
                    System.out.println("Is it a Palingdrome ? True");
                } else {
                    System.out.println("Is it a Palingdrome ? False");
                }
            }
        }

