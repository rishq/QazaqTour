package defpackage;

import android.content.Context;
import android.media.AudioManager;
import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nr40 implements AudioManager.OnAudioFocusChangeListener {
    public final AudioManager a;
    public final fq40 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f = 1.0f;

    public nr40(Context context, fq40 fq40Var) {
        this.a = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
        this.b = fq40Var;
    }

    public final void a() {
        boolean z = this.d;
        fq40 fq40Var = this.b;
        AudioManager audioManager = this.a;
        if (!z || this.e || this.f <= 0.0f) {
            if (this.c) {
                if (audioManager != null) {
                    this.c = audioManager.abandonAudioFocus(this) == 0;
                }
                fq40Var.r();
                return;
            }
            return;
        }
        if (this.c) {
            return;
        }
        if (audioManager != null) {
            this.c = audioManager.requestAudioFocus(this, 3, 2) == 1;
        }
        fq40Var.r();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.c = i > 0;
        this.b.r();
    }
}
