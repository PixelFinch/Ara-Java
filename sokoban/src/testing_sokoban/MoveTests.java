package testing_sokoban;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sokoban.Direction;
import sokoban.Game;

class MoveTests {
	 Game game;
	 
	 @BeforeEach
	 void setUp() throws Exception {
		 this.game = new Game();
		 this.game.addLevel("Level1", 5, 6,
		"######" +
		"#+x+.#" +
		"#..w.#" +
		"#....#" +
		"######" );
	 }
	 
	 @Test
	 void testLevel_toString() {
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#..w.#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 0" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString1() {
		System.out.println("*LEFT*");
		game.move(Direction.LEFT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#.w..#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 1" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString2() {
		game.move(Direction.LEFT);
		System.out.println("*DOWN*");
		game.move(Direction.DOWN);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#....#" + "\n"
			 + "#.w..#" + "\n"
			 + "######" + "\n"
			 + "move 2" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString3() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		System.out.println("*RIGHT*");
		game.move(Direction.RIGHT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#....#" + "\n"
			 + "#..w.#" + "\n"
			 + "######" + "\n"
			 + "move 3" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString4() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		System.out.println("*UP*");
		game.move(Direction.UP);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#..w.#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 4" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString5() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		System.out.println("*MOVE RIGHT, NEXT TO WALL*");
		game.move(Direction.RIGHT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#...w#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 5" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString6() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		game.move(Direction.RIGHT);
		System.out.println("*ATTEMPT RIGHT INTO WALL*");
		game.move(Direction.RIGHT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+.#" + "\n"
			 + "#...w#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 6" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString7() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		game.move(Direction.RIGHT);
		game.move(Direction.RIGHT);
		System.out.println("*UP*");
		game.move(Direction.UP);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+x+w#" + "\n"
			 + "#....#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 7" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString8() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		game.move(Direction.RIGHT);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		System.out.println("*LEFT ONTO EMPTY TARGET*");
		game.move(Direction.LEFT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#+xW.#" + "\n"
			 + "#....#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 8" + "\n"
			 + "completed 0 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
	 @Test
	 void testLevel_toString9() {
		game.move(Direction.LEFT);
		game.move(Direction.DOWN);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		game.move(Direction.RIGHT);
		game.move(Direction.RIGHT);
		game.move(Direction.UP);
		game.move(Direction.LEFT);
		System.out.println("*LEFT PUSHING CRATE ONTO TARGET*");
		game.move(Direction.LEFT);
		 String expectedLevelString = "Level1" + "\n"
			 + "######" +"\n"
			 + "#Xw+.#" + "\n"
			 + "#....#" + "\n"
			 + "#....#" + "\n"
			 + "######" + "\n"
			 + "move 9" + "\n"
			 + "completed 1 of 2" + "\n"
			 ;
		 String actualLevelString = game.toString();
		 String errorMessage = "Wanted\n" + expectedLevelString
			 + "\nGOT\n"
			 + actualLevelString;
		 assertTrue(expectedLevelString.equals(actualLevelString), errorMessage);
	 }
	 
}
