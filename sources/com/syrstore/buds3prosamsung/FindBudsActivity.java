package com.syrstore.buds3prosamsung;

import A1.C0016a;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import g.C0438l;

public class FindBudsActivity extends C0438l {
    private MediaPlayer mediaPlayer;

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        stopAndFinish();
    }

    private void stopAndFinish() {
        stopMediaPlayer();
        finish();
    }

    private void stopMediaPlayer() {
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            if (mediaPlayer2.isPlaying()) {
                this.mediaPlayer.stop();
            }
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_findbuds);
        MediaPlayer create = MediaPlayer.create(this, R.raw.beep_sound);
        this.mediaPlayer = create;
        create.setLooping(true);
        this.mediaPlayer.start();
        ((Button) findViewById(R.id.btn_stop_sound)).setOnClickListener(new C0016a(4, this));
    }

    public void onDestroy() {
        super.onDestroy();
        stopMediaPlayer();
    }
}
