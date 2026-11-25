package defpackage;

import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gq40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ iq40 c;

    public /* synthetic */ gq40(iq40 iq40Var, byte b) {
        this.b = b;
        this.c = iq40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        iq40 iq40Var = this.c;
        switch (b) {
            case 0:
                iq40Var.c("firstFrameRendered", new String[0]);
                break;
            case 1:
                iq40Var.c("surfaceCreated", new String[0]);
                break;
            case 2:
                iq40Var.c("surfaceDestroyed", new String[0]);
                break;
            default:
                fq40 fq40Var = iq40Var.h;
                ImageView imageView = iq40Var.r;
                if (iq40Var.i && imageView.getParent() != null) {
                    iq40Var.c.removeView(imageView);
                }
                if (fq40Var != null && iq40Var.q != null) {
                    g470.A.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (fq40Var.getBitmap(iq40Var.q) != null) {
                        iq40Var.s = true;
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (zvz.P()) {
                        zvz.N("Spinner frame grab took " + jElapsedRealtime2 + "ms");
                    }
                    if (jElapsedRealtime2 > iq40Var.g) {
                        zvz.W("Spinner frame grab crossed jank threshold! Suspending spinner.");
                        iq40Var.l = false;
                        iq40Var.q = null;
                        cb40 cb40Var = iq40Var.e;
                        if (cb40Var != null) {
                            cb40Var.b("spinner_jank", Long.toString(jElapsedRealtime2));
                        }
                    }
                }
                break;
        }
    }
}
