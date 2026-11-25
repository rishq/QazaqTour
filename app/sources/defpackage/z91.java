package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z91 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ aa1 b;

    public z91(aa1 aa1Var) {
        this.b = aa1Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.b.c.removeCallbacks(this);
        this.b.r();
        aa1 aa1Var = this.b;
        synchronized (aa1Var.d) {
            if (aa1Var.i) {
                aa1Var.i = false;
                ArrayList arrayList = aa1Var.f;
                aa1Var.f = aa1Var.g;
                aa1Var.g = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.r();
        aa1 aa1Var = this.b;
        synchronized (aa1Var.d) {
            try {
                if (aa1Var.f.isEmpty()) {
                    aa1Var.b.removeFrameCallback(this);
                    aa1Var.i = false;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
