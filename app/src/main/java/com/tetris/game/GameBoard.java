package com.tetris.game;

import android.graphics.Color;

public class GameBoard {
    private static final int BOARD_WIDTH = 10;
    private static final int BOARD_HEIGHT = 20;

    private int[][] board;
    private TetrisBlock currentBlock;
    private int score;
    private boolean gameOver;

    public GameBoard() {
        board = new int[BOARD_HEIGHT][BOARD_WIDTH];
        score = 0;
        gameOver = false;
        spawnNewBlock();
    }

    public void spawnNewBlock() {
        currentBlock = new TetrisBlock();
        if (checkCollision(currentBlock, currentBlock.getX(), currentBlock.getY())) {
            gameOver = true;
        }
    }

    public boolean moveLeft() {
        if (!checkCollision(currentBlock, currentBlock.getX() - 1, currentBlock.getY())) {
            currentBlock.moveLeft();
            return true;
        }
        return false;
    }

    public boolean moveRight() {
        if (!checkCollision(currentBlock, currentBlock.getX() + 1, currentBlock.getY())) {
            currentBlock.moveRight();
            return true;
        }
        return false;
    }

    public boolean moveDown() {
        if (!checkCollision(currentBlock, currentBlock.getX(), currentBlock.getY() + 1)) {
            currentBlock.moveDown();
            return true;
        } else {
            mergeBlock();
            clearLines();
            spawnNewBlock();
            return false;
        }
    }

    public boolean rotate() {
        TetrisBlock testBlock = new TetrisBlock();
        testBlock.setX(currentBlock.getX());
        testBlock.setY(currentBlock.getY());

        int[][] originalShape = copyArray(currentBlock.getShape());
        currentBlock.rotate();

        if (checkCollision(currentBlock, currentBlock.getX(), currentBlock.getY())) {
            // 회전 불가능하면 원래대로
            for (int i = 0; i < originalShape.length; i++) {
                System.arraycopy(originalShape[i], 0, currentBlock.getShape()[i], 0, originalShape[i].length);
            }
            return false;
        }
        return true;
    }

    private int[][] copyArray(int[][] src) {
        int[][] dest = new int[src.length][src[0].length];
        for (int i = 0; i < src.length; i++) {
            System.arraycopy(src[i], 0, dest[i], 0, src[i].length);
        }
        return dest;
    }

    public void drop() {
        while (moveDown()) {
            // 계속 아래로 이동
        }
    }

    private boolean checkCollision(TetrisBlock block, int newX, int newY) {
        int[][] shape = block.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] != 0) {
                    int boardX = newX + j;
                    int boardY = newY + i;

                    // 경계 체크
                    if (boardX < 0 || boardX >= BOARD_WIDTH || boardY >= BOARD_HEIGHT) {
                        return true;
                    }

                    // 보드 위쪽은 허용
                    if (boardY < 0) {
                        continue;
                    }

                    // 이미 블록이 있는지 체크
                    if (board[boardY][boardX] != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void mergeBlock() {
        int[][] shape = currentBlock.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] != 0) {
                    int boardY = currentBlock.getY() + i;
                    int boardX = currentBlock.getX() + j;
                    if (boardY >= 0 && boardY < BOARD_HEIGHT &&
                        boardX >= 0 && boardX < BOARD_WIDTH) {
                        board[boardY][boardX] = currentBlock.getColor();
                    }
                }
            }
        }
    }

    private void clearLines() {
        int linesCleared = 0;
        for (int i = BOARD_HEIGHT - 1; i >= 0; i--) {
            if (isLineFull(i)) {
                removeLine(i);
                i++; // 같은 줄을 다시 체크
                linesCleared++;
            }
        }

        // 점수 계산
        if (linesCleared > 0) {
            score += linesCleared * linesCleared * 100;
        }
    }

    private boolean isLineFull(int line) {
        for (int j = 0; j < BOARD_WIDTH; j++) {
            if (board[line][j] == 0) {
                return false;
            }
        }
        return true;
    }

    private void removeLine(int line) {
        for (int i = line; i > 0; i--) {
            System.arraycopy(board[i - 1], 0, board[i], 0, BOARD_WIDTH);
        }
        // 맨 위 줄은 비움
        for (int j = 0; j < BOARD_WIDTH; j++) {
            board[0][j] = 0;
        }
    }

    public void reset() {
        board = new int[BOARD_HEIGHT][BOARD_WIDTH];
        score = 0;
        gameOver = false;
        spawnNewBlock();
    }

    public int[][] getBoard() {
        return board;
    }

    public TetrisBlock getCurrentBlock() {
        return currentBlock;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public static int getBoardWidth() {
        return BOARD_WIDTH;
    }

    public static int getBoardHeight() {
        return BOARD_HEIGHT;
    }
}
