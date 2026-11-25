package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oz60 {
    public final Context a;
    public Boolean b;

    public oz60(Context context) {
        this.a = context;
    }

    public final fy60 a(if50 if50Var, r670 r670Var) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        r670Var.getClass();
        int i = r670Var.D;
        if50Var.getClass();
        int i2 = vi50.a;
        if (i2 < 29 || i == -1) {
            return fy60.d;
        }
        Boolean bool = this.b;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                AudioManager audioManager = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
                if (audioManager != null) {
                    String parameters = audioManager.getParameters("offloadVariableRateSupported");
                    boolValueOf = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                    this.b = boolValueOf;
                } else {
                    boolValueOf = Boolean.FALSE;
                    this.b = boolValueOf;
                }
            } else {
                boolValueOf = Boolean.FALSE;
                this.b = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        String str = r670Var.m;
        str.getClass();
        int iA = x540.a(str, r670Var.j);
        if (iA == 0 || i2 < vi50.m(iA)) {
            return fy60.d;
        }
        int iN = vi50.n(r670Var.C);
        if (iN == 0) {
            return fy60.d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i).setChannelMask(iN).setEncoding(iA).build();
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, if50Var.a().a)) {
                    return fy60.d;
                }
                dd2 dd2Var = new dd2();
                dd2Var.a = true;
                dd2Var.c = zBooleanValue;
                return dd2Var.d();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, if50Var.a().a);
            if (playbackOffloadSupport == 0) {
                return fy60.d;
            }
            dd2 dd2Var2 = new dd2();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            dd2Var2.a = true;
            dd2Var2.b = z;
            dd2Var2.c = zBooleanValue;
            return dd2Var2.d();
        } catch (IllegalArgumentException unused) {
            return fy60.d;
        }
    }
}
