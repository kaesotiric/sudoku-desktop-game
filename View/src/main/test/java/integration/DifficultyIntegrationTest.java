package integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;
import sudoku.view.DifficultyEnum;

import static org.junit.jupiter.api.Assertions.*;

public class DifficultyIntegrationTest {

    private SudokuBoard board;

    @BeforeEach
    public void setUp() throws Exception {
        // Generates a fully solved Sudoku board
        board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        assertTrue(board.checkEndGame());
    }

    @Test
    public void easyDifficulty_shouldRemove30Fields() {
        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(30, countEmptyFields());
        assertTrue(board.isValidSudoku());
        assertFalse(board.checkEndGame());
    }

    @Test
    public void mediumDifficulty_shouldRemove50Fields() {
        DifficultyEnum.MEDIUM.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(50, countEmptyFields());
        assertTrue(board.isValidSudoku());
        assertFalse(board.checkEndGame());
    }

    @Test
    public void hardDifficulty_shouldRemove70Fields() {
        DifficultyEnum.HARD.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(70, countEmptyFields());
        assertTrue(board.isValidSudoku());
        assertFalse(board.checkEndGame());
    }

    // Counts the empty fields on the board
    private int countEmptyFields() {
        int count = 0;

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getField(col, row).getValue() == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}