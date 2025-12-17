package com.tetris.game;

import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TetrisView tetrisView;
    private GameBoard gameBoard;
    private TextView scoreText;
    private Handler handler;
    private Runnable gameLoop;
    private static final long GAME_SPEED = 500; // 밀리초

    private float touchStartX;
    private float touchStartY;
    private static final float SWIPE_THRESHOLD = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tetrisView = findViewById(R.id.tetrisView);
        scoreText = findViewById(R.id.scoreText);
        Button leftButton = findViewById(R.id.leftButton);
        Button rightButton = findViewById(R.id.rightButton);
        Button rotateButton = findViewById(R.id.rotateButton);
        Button dropButton = findViewById(R.id.dropButton);

        gameBoard = new GameBoard();
        tetrisView.setGameBoard(gameBoard);

        handler = new Handler();
        gameLoop = new Runnable() {
            @Override
            public void run() {
                if (!gameBoard.isGameOver()) {
                    gameBoard.moveDown();
                    updateUI();
                    handler.postDelayed(this, GAME_SPEED);
                }
            }
        };

        // 버튼 리스너 설정
        leftButton.setOnClickListener(v -> {
            gameBoard.moveLeft();
            updateUI();
        });

        rightButton.setOnClickListener(v -> {
            gameBoard.moveRight();
            updateUI();
        });

        rotateButton.setOnClickListener(v -> {
            gameBoard.rotate();
            updateUI();
        });

        dropButton.setOnClickListener(v -> {
            gameBoard.drop();
            updateUI();
        });

        // 터치 이벤트로 게임 재시작
        tetrisView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        touchStartX = event.getX();
                        touchStartY = event.getY();
                        if (gameBoard.isGameOver()) {
                            restartGame();
                            return true;
                        }
                        break;

                    case MotionEvent.ACTION_UP:
                        if (!gameBoard.isGameOver()) {
                            float deltaX = event.getX() - touchStartX;
                            float deltaY = event.getY() - touchStartY;

                            if (Math.abs(deltaX) > SWIPE_THRESHOLD || Math.abs(deltaY) > SWIPE_THRESHOLD) {
                                if (Math.abs(deltaX) > Math.abs(deltaY)) {
                                    // 수평 스와이프
                                    if (deltaX > 0) {
                                        gameBoard.moveRight();
                                    } else {
                                        gameBoard.moveLeft();
                                    }
                                } else {
                                    // 수직 스와이프
                                    if (deltaY > 0) {
                                        gameBoard.drop();
                                    }
                                }
                                updateUI();
                            } else {
                                // 탭 - 회전
                                gameBoard.rotate();
                                updateUI();
                            }
                        }
                        break;
                }
                return true;
            }
        });

        startGame();
    }

    private void startGame() {
        handler.postDelayed(gameLoop, GAME_SPEED);
    }

    private void restartGame() {
        gameBoard.reset();
        handler.removeCallbacks(gameLoop);
        startGame();
        updateUI();
    }

    private void updateUI() {
        scoreText.setText("Score: " + gameBoard.getScore());
        tetrisView.invalidate();
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(gameLoop);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!gameBoard.isGameOver()) {
            handler.postDelayed(gameLoop, GAME_SPEED);
        }
    }
}
