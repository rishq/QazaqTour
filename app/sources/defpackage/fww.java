package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.a;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fww {
    public final Spatializer a;
    public final boolean b;
    public final Handler c;
    public final eww d;

    public fww(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerU = context == null ? null : cd2.u(context);
        if (audioManagerU == null || (bool != null && bool.booleanValue())) {
            this.a = null;
            this.b = false;
            this.c = null;
            this.d = null;
            return;
        }
        Spatializer spatializer = audioManagerU.getSpatializer();
        this.a = spatializer;
        this.b = spatializer.getImmersiveAudioLevel() != 0;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.c = handler;
        eww ewwVar = new eww(runnable, (byte) 0);
        this.d = ewwVar;
        spatializer.addOnSpatializerStateChangedListener(new de2(handler, (byte) 0), ewwVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    public final boolean a(pc2 pc2Var, a aVar) {
        int i;
        if (this.a == null || !this.b || !c() || !d()) {
            return false;
        }
        String str = aVar.p;
        int i2 = aVar.J;
        if (Objects.equals(str, "audio/eac3-joc")) {
            if (i2 == 16) {
                i = 12;
            } else {
                i = i2;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            if (i2 == -1) {
                i = 6;
            } else {
                i = i2;
            }
        } else if (Objects.equals(str, "audio/ac4") && (i2 == 18 || i2 == 21)) {
            i = 24;
        } else {
            i = i2;
        }
        int iS = aVar.K;
        if (iS == -1 || i2 != i) {
            iS = va20.s(i);
        }
        if (iS == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iS);
        int i3 = aVar.L;
        if (i3 != -1) {
            channelMask.setSampleRate(i3);
        }
        Spatializer spatializer = this.a;
        spatializer.getClass();
        return spatializer.canBeSpatialized(pc2Var.a(), channelMask.build());
    }

    public final List b() {
        if (this.a == null || !this.b || !c() || !d()) {
            ofg ofgVar = sfg.c;
            return cqs.f;
        }
        if (Build.VERSION.SDK_INT < 36) {
            return sfg.z(252);
        }
        Spatializer spatializer = this.a;
        spatializer.getClass();
        return spatializer.getSpatializedChannelMasks();
    }

    public final boolean c() {
        Spatializer spatializer = this.a;
        return spatializer != null && spatializer.isAvailable();
    }

    public final boolean d() {
        Spatializer spatializer = this.a;
        return spatializer != null && spatializer.isEnabled();
    }

    public final void e() {
        eww ewwVar;
        Handler handler;
        Spatializer spatializer = this.a;
        if (spatializer == null || (ewwVar = this.d) == null || (handler = this.c) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(ewwVar);
        handler.removeCallbacksAndMessages(null);
    }
}
