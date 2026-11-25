package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class th20 extends qh20 implements Choreographer$VsyncCallback {
    public final Handler f;

    public th20(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.f = va20.q(null);
    }

    @Override // defpackage.qh20
    public final void a() {
        this.c.registerDisplayListener(this, va20.q(null));
        Choreographer choreographer = this.b;
        choreographer.removeVsyncCallback(this);
        choreographer.postVsyncCallback(this);
    }

    @Override // defpackage.qh20
    public final void b() {
        this.c.unregisterDisplayListener(this);
        this.f.removeCallbacksAndMessages(null);
        this.b.removeVsyncCallback(this);
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
    }

    public final /* synthetic */ void c() {
        this.b.postVsyncCallback(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.f.removeCallbacksAndMessages(null);
            Choreographer choreographer = this.b;
            choreographer.removeVsyncCallback(this);
            choreographer.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.d = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.e = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.e = -9223372036854775807L;
        }
        this.f.removeCallbacksAndMessages(null);
        this.f.postDelayed(new ovx(this, (byte) 7), 500L);
    }
}
