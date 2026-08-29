package tests;

import dto.Board;
import dto.User;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BoardsPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyBoardPage;

import static utils.PropertiesReader.getProperty;

public class DeleteBoardTests extends AppManager {
    BoardsPage boardsPage;
    @BeforeMethod
    public void loginAndCreateNewBoard(){
        User user = User.builder()
                .email(getProperty("base_properties","email"))
                .password(getProperty("base_properties", "password"))
                .build();
        new HomePage(getDriver()).clickBtnLogin();
        new LoginPage(getDriver()).typeLoginForm(user);
        boardsPage = new BoardsPage(getDriver());
        Board board = Board.builder()
                .boardTitle("gafaty")
                .build();
        boardsPage.clickBtnCreateNewBoard();
        boardsPage.clickBtnCreateBoard();
        boardsPage.typeBoardTitle(board);
        boardsPage.clickBtnCreate();

    }

    @Test
    public void deleteBoardPositiveTest(){
        new MyBoardPage(getDriver()).deleteBoard();
        Assert.assertTrue(boardsPage.validatePopUpMessageBoardDeleted("Board deleted."));
    }


}
