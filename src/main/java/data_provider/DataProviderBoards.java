package data_provider;

import dto.Board;
import org.testng.annotations.DataProvider;

public class DataProviderBoards {
    @DataProvider
    public Board[] boardDataProvider(){
        Board board1 = Board.builder().boardTitle("qwerty1").build();
        Board board2 = Board.builder().boardTitle("qwerty2").build();
        Board board3 = Board.builder().boardTitle("qwerty3").build();
        return new Board[]{board1,board2,board3};
    }
}
