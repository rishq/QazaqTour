package defpackage;

import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fe2 {
    public final Object a;
    public final Object b;
    public final Object c;

    public fe2(ge2 ge2Var) {
        this.c = ge2Var;
        Handler handlerQ = va20.q(null);
        this.a = handlerQ;
        ee2 ee2Var = new ee2(this, (byte) 0);
        this.b = ee2Var;
        ge2Var.a.registerStreamEventCallback(new de2(handlerQ, (byte) 0), ee2Var);
    }

    public boolean a() {
        if (((AtomicBoolean) this.b).get()) {
            return true;
        }
        synchronized (((AtomicBoolean) this.b)) {
            try {
                if (!((AtomicBoolean) this.b).get()) {
                    try {
                        a4a a4aVar = a4a.a;
                        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
                        if (z) {
                            Trace.beginSection("emb-load-embrace-native-lib");
                        }
                        try {
                            System.loadLibrary("embrace-native");
                            Unit unit = Unit.a;
                            if (z) {
                                Trace.endSection();
                            }
                            ((AtomicBoolean) this.b).set(true);
                        } catch (Throwable th) {
                            if (z) {
                                Trace.endSection();
                            }
                            throw th;
                        }
                    } catch (UnsatisfiedLinkError e) {
                        if (!((AtomicBoolean) this.c).getAndSet(true)) {
                            ((zxg) ((xxg) this.a)).c(bxg.d, e);
                        }
                        return false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public void b() {
        ((ge2) this.c).a.unregisterStreamEventCallback((ee2) this.b);
        ((Handler) this.a).removeCallbacksAndMessages(null);
    }

    public void c(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback((ee2) this.b);
        ((Handler) this.a).removeCallbacksAndMessages(null);
    }

    public fe2(xxg xxgVar) {
        this.a = xxgVar;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
    }

    public fe2(o070 o070Var) {
        this.c = o070Var;
        this.a = new Handler(Looper.myLooper());
        this.b = new ee2(this, (byte) 1);
    }
}
