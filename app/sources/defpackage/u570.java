package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import io.ktor.http.ContentType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u570 {
    public final Spatializer a;
    public final boolean b;
    public Handler c;
    public eww d;

    public u570(Spatializer spatializer) {
        this.a = spatializer;
        this.b = spatializer.getImmersiveAudioLevel() != 0;
    }

    public static u570 a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
        if (audioManager == null) {
            return null;
        }
        return new u570(audioManager.getSpatializer());
    }

    public final void b(z570 z570Var, Looper looper) {
        if (this.d == null && this.c == null) {
            this.d = new eww(z570Var, (byte) 1);
            Handler handler = new Handler(looper);
            this.c = handler;
            this.a.addOnSpatializerStateChangedListener(new c71(handler, (byte) 7), this.d);
        }
    }

    public final void c() {
        eww ewwVar = this.d;
        if (ewwVar == null || this.c == null) {
            return;
        }
        this.a.removeOnSpatializerStateChangedListener(ewwVar);
        Handler handler = this.c;
        int i = vi50.a;
        handler.removeCallbacksAndMessages(null);
        this.c = null;
        this.d = null;
    }

    public final boolean d(if50 if50Var, r670 r670Var) {
        String str = r670Var.m;
        int i = r670Var.C;
        if (Objects.equals(str, "audio/eac3-joc")) {
            if (i == 16) {
                i = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            if (i == -1) {
                i = 6;
            }
        } else if (Objects.equals(str, "audio/ac4") && (i == 18 || i == 21)) {
            i = 24;
        }
        int iN = vi50.n(i);
        if (iN == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iN);
        int i2 = r670Var.D;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        return this.a.canBeSpatialized(if50Var.a().a, channelMask.build());
    }

    public final boolean e() {
        return this.a.isAvailable();
    }

    public final boolean f() {
        return this.a.isEnabled();
    }
}
