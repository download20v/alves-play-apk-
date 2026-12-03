package com.alvesplay.iptv;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

public class NativePlayerActivity extends Activity {
  private ExoPlayer player;
  private PlayerView playerView;

  @Override public void onCreate(@Nullable Bundle state) {
    super.onCreate(state);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    String url = getIntent().getStringExtra("url");
    String title = getIntent().getStringExtra("title");
    if (url == null || url.isEmpty()) { finish(); return; }

    FrameLayout root = new FrameLayout(this);
    root.setBackgroundColor(0xFF090B12);
    playerView = new PlayerView(this);
    playerView.setUseController(true);
    playerView.setControllerAutoShow(true);
    root.addView(playerView, new FrameLayout.LayoutParams(-1, -1));

    TextView label = new TextView(this);
    label.setText(title == null ? "ALVES PLAY" : title);
    label.setTextColor(0xFFFFFFFF);
    label.setTextSize(14);
    label.setPadding(18, 12, 18, 12);
    FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-2, -2, android.view.Gravity.TOP | android.view.Gravity.START);
    root.addView(label, lp);
    setContentView(root);

    player = new ExoPlayer.Builder(this).build();
    playerView.setPlayer(player);
    player.setMediaItem(MediaItem.fromUri(url));
    player.prepare();
    player.play();
    player.addListener(new Player.Listener() {
      @Override public void onPlayerError(PlaybackException error) {
        label.setText("Falha na reprodução: " + error.getErrorCodeName());
      }
    });
  }

  @Override protected void onStop() {
    super.onStop();
    if (player != null) { player.release(); player = null; }
  }
}
