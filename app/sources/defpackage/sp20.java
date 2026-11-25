package defpackage;

import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sp20 implements Window.OnFrameMetricsAvailableListener {
    public final old a;
    public final m0e b;

    public sp20(old oldVar, m0e m0eVar) {
        m0eVar.getClass();
        this.a = oldVar;
        this.b = m0eVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        m0e m0eVar = this.b;
        window.getClass();
        frameMetrics.getClass();
        try {
            this.a.b(m0eVar.d(frameMetrics), m0eVar.b(frameMetrics), m0eVar.c(frameMetrics));
        } catch (Throwable unused) {
        }
    }
}
