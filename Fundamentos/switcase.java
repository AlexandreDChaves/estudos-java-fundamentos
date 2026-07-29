package Fundamentos;

public class switcase {
    public static void main(String[] args) {
        int x = 1;
        String lua;

        switch (x){
            case 1:
                lua = "minguante";
                break;
            case 2:
                lua = "nova";
                break;
            case 3:
                lua = "crescente";
                break;
            case  4:
                lua = "cheia";
                break;
            default:
                lua = "lua invalida";
                break;
        }

        System.out.println("Lua: " + lua);
    }
}
