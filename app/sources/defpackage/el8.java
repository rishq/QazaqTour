package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class el8 implements gl8 {
    public final Context a;
    public Boolean b;

    public el8(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final ed2 a(pc2 pc2Var, a aVar) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        aVar.getClass();
        int i = aVar.L;
        pc2Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return ed2.d;
        }
        Boolean bool = this.b;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = cd2.u(context).getParameters("offloadVariableRateSupported");
                boolValueOf = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = boolValueOf;
            } else {
                boolValueOf = Boolean.FALSE;
                this.b = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        String str = aVar.p;
        str.getClass();
        int iC = b4l.c(str, aVar.l);
        if (iC == 0 || i2 < va20.r(iC)) {
            return ed2.d;
        }
        int iS = aVar.K;
        if (iS == -1) {
            iS = va20.s(aVar.J);
        }
        if (iS == 0) {
            return ed2.d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i).setChannelMask(iS).setEncoding(iC).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, pc2Var.a());
                if ((directPlaybackSupport & 1) == 0) {
                    return ed2.d;
                }
                z = (directPlaybackSupport & 3) == 3;
                dd2 dd2Var = new dd2();
                dd2Var.a = true;
                dd2Var.b = z;
                dd2Var.c = zBooleanValue;
                return dd2Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, pc2Var.a())) {
                    return ed2.d;
                }
                dd2 dd2Var2 = new dd2();
                dd2Var2.a = true;
                dd2Var2.c = zBooleanValue;
                return dd2Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, pc2Var.a());
            if (playbackOffloadSupport == 0) {
                return ed2.d;
            }
            dd2 dd2Var3 = new dd2();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            dd2Var3.a = true;
            dd2Var3.b = z;
            dd2Var3.c = zBooleanValue;
            return dd2Var3.a();
        } catch (IllegalArgumentException unused) {
            return ed2.d;
        }
    }
}
