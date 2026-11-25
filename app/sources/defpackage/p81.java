package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p81 implements x0r, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long i;
    public final View b;
    public boolean d;
    public boolean g;
    public long h;
    public final PriorityQueue c = new PriorityQueue(11, new p((byte) 1));
    public final Choreographer e = Choreographer.getInstance();
    public final jox f = new jox();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public p81(View view) {
        float refreshRate;
        this.b = view;
        if (i == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            i = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.g = true;
        }
    }

    @Override // defpackage.x0r
    public final void a(w0r w0rVar) {
        this.c.add(new u5r(1, w0rVar));
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.post(this);
    }

    public final boolean b() {
        jox joxVar = this.f;
        long jA = joxVar.a();
        j61.z0(jA, "compose:lazy:prefetch:available_time_nanos");
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.c;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((u5r) objPeek).b.c(joxVar)) {
                priorityQueue.poll();
                z = false;
            }
            joxVar.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.g) {
            this.h = j;
            this.b.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.g = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.g = false;
        this.b.removeCallbacks(this);
        this.e.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.c;
        if (!priorityQueue.isEmpty() && this.d && this.g) {
            View view = this.b;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * i) + nanos;
                jox joxVar = this.f;
                joxVar.a = z;
                joxVar.b = Math.max(this.h, nanos) + i;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (joxVar.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.e.postFrameCallback(this);
                } else {
                    this.d = false;
                }
                j61.z0(0L, "compose:lazy:prefetch:available_time_nanos");
                return;
            }
        }
        this.d = false;
    }
}
