
import java.util.Scanner;

public class TicTacToc {

    private String name;

    private MyConstant cons;

    public TicTacToc(String name, MyConstant cons) {
        this.name = name;
        this.cons = cons;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public MyConstant getMark() {
        return cons;
    }

    @Override
    public String toString() {
        return "Player: " + name + " (" + cons + ")";
    }
}



















































//import java.util.Arrays;
//
//
//public class TicTacToc {
//    public static Game[] listSelect = new Game[9];
//    //Select select = new Select();
//
//
//    public void setChoices() {
//        for (int count = 0; count < 9; count++) {
//            listSelect[count] = new Game();
//        }
//        }
//    public String getChoice(){
//        return Arrays.toString(listSelect);
//
//    }
//    public Game[] setListSelect() {
//        return listSelect;
//    }
//}
