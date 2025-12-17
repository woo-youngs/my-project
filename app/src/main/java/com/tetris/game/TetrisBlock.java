package com.tetris.game;

import android.graphics.Color;
import java.util.Random;

public class TetrisBlock {
    private int[][] shape;
    private int color;
    private int x, y;

    // 테트리스 블록 타입들
    private static final int[][][] SHAPES = {
        // I 블록
        {{1, 1, 1, 1}},

        // O 블록
        {{1, 1},
         {1, 1}},

        // T 블록
        {{0, 1, 0},
         {1, 1, 1}},

        // L 블록
        {{1, 0},
         {1, 0},
         {1, 1}},

        // J 블록
        {{0, 1},
         {0, 1},
         {1, 1}},

        // S 블록
        {{0, 1, 1},
         {1, 1, 0}},

        // Z 블록
        {{1, 1, 0},
         {0, 1, 1}}
    };

    private static final int[] COLORS = {
        Color.CYAN,    // I
        Color.YELLOW,  // O
        Color.MAGENTA, // T
        Color.rgb(255, 165, 0), // L (주황)
        Color.BLUE,    // J
        Color.GREEN,   // S
        Color.RED      // Z
    };

    public TetrisBlock() {
        Random random = new Random();
        int type = random.nextInt(SHAPES.length);
        shape = copyArray(SHAPES[type]);
        color = COLORS[type];
        x = 3;
        y = 0;
    }

    private int[][] copyArray(int[][] src) {
        int[][] dest = new int[src.length][src[0].length];
        for (int i = 0; i < src.length; i++) {
            System.arraycopy(src[i], 0, dest[i], 0, src[i].length);
        }
        return dest;
    }

    public void rotate() {
        int[][] rotated = new int[shape[0].length][shape.length];
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                rotated[j][shape.length - 1 - i] = shape[i][j];
            }
        }
        shape = rotated;
    }

    public void moveLeft() {
        x--;
    }

    public void moveRight() {
        x++;
    }

    public void moveDown() {
        y++;
    }

    public int[][] getShape() {
        return shape;
    }

    public int getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
