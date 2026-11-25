package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qh20 implements DisplayManager.DisplayListener {
    public final Choreographer b;
    public final DisplayManager c;
    public volatile long d = -9223372036854775807L;
    public volatile long e = -9223372036854775807L;

    public qh20(Choreographer choreographer, DisplayManager displayManager) {
        this.b = choreographer;
        this.c = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
