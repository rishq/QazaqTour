package defpackage;

import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rh20 extends qh20 implements Choreographer.FrameCallback {
    @Override // defpackage.qh20
    public final void a() {
        long refreshRate;
        this.c.registerDisplayListener(this, va20.q(null));
        this.b.removeFrameCallback(this);
        this.b.postFrameCallback(this);
        Display display = this.c.getDisplay(0);
        if (display != null) {
            refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
        } else {
            sm30.I("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        this.e = refreshRate;
    }

    @Override // defpackage.qh20
    public final void b() {
        this.c.unregisterDisplayListener(this);
        this.b.removeFrameCallback(this);
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.d = j;
        this.b.removeFrameCallback(this);
        this.b.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        long refreshRate;
        if (i == 0) {
            this.b.removeFrameCallback(this);
            this.b.postFrameCallback(this);
            Display display = this.c.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                sm30.I("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            this.e = refreshRate;
        }
    }
}
