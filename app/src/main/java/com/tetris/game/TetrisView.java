package com.tetris.game;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class TetrisView extends View {
    private GameBoard gameBoard;
    private Paint paint;
    private Paint gridPaint;
    private Paint textPaint;
    private float cellSize;

    public TetrisView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setStyle(Paint.Style.FILL);

        gridPaint = new Paint();
        gridPaint.setColor(Color.DKGRAY);
        gridPaint.setStyle(Paint.Style.STROKE);
        gridPaint.setStrokeWidth(2);

        textPaint = new Paint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(60);
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setGameBoard(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        cellSize = Math.min(w / (float) GameBoard.getBoardWidth(),
                           h / (float) GameBoard.getBoardHeight());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (gameBoard == null) return;

        // 배경
        canvas.drawColor(Color.BLACK);

        // 보드 그리기
        drawBoard(canvas);

        // 현재 블록 그리기
        drawCurrentBlock(canvas);

        // 게임 오버 메시지
        if (gameBoard.isGameOver()) {
            textPaint.setTextSize(80);
            canvas.drawText("GAME OVER", getWidth() / 2f, getHeight() / 2f, textPaint);
            textPaint.setTextSize(50);
            canvas.drawText("Score: " + gameBoard.getScore(),
                          getWidth() / 2f, getHeight() / 2f + 80, textPaint);
            textPaint.setTextSize(40);
            canvas.drawText("Tap to Restart",
                          getWidth() / 2f, getHeight() / 2f + 140, textPaint);
        }
    }

    private void drawBoard(Canvas canvas) {
        int[][] board = gameBoard.getBoard();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                float x = j * cellSize;
                float y = i * cellSize;

                if (board[i][j] != 0) {
                    // 블록 그리기
                    paint.setColor(board[i][j]);
                    canvas.drawRect(x, y, x + cellSize, y + cellSize, paint);
                }

                // 그리드 그리기
                canvas.drawRect(x, y, x + cellSize, y + cellSize, gridPaint);
            }
        }
    }

    private void drawCurrentBlock(Canvas canvas) {
        TetrisBlock block = gameBoard.getCurrentBlock();
        if (block == null) return;

        int[][] shape = block.getShape();
        paint.setColor(block.getColor());

        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] != 0) {
                    float x = (block.getX() + j) * cellSize;
                    float y = (block.getY() + i) * cellSize;
                    canvas.drawRect(x, y, x + cellSize, y + cellSize, paint);
                    canvas.drawRect(x, y, x + cellSize, y + cellSize, gridPaint);
                }
            }
        }
    }
}
