package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import ch.qos.logback.classic.Level;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yj5 implements ScrollCaptureCallback {
    public final civ a;
    public final qug b;
    public final sb6 c;
    public final a41 d;
    public final mj6 e;
    public final q0g f;

    public yj5(civ civVar, qug qugVar, mj6 mj6Var, sb6 sb6Var, a41 a41Var) {
        this.a = civVar;
        this.b = qugVar;
        this.c = sb6Var;
        this.d = a41Var;
        this.e = new mj6(mj6Var.b.plus(zg9.b));
        this.f = new q0g(qugVar.b(), new y01(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, qug qugVar, yk6 yk6Var) {
        xj5 xj5Var;
        int i;
        int i2;
        Object objB;
        ScrollCaptureSession scrollCaptureSession2;
        qug qugVar2;
        int i3;
        int i4;
        int iD;
        int iD2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (yk6Var instanceof xj5) {
            xj5Var = (xj5) yk6Var;
            int i7 = xj5Var.n;
            if ((i7 & Level.ALL_INT) != 0) {
                xj5Var.n = i7 - Level.ALL_INT;
            } else {
                xj5Var = new xj5(this, yk6Var);
            }
        } else {
            xj5Var = new xj5(this, yk6Var);
        }
        Object obj = xj5Var.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i8 = xj5Var.n;
        q0g q0gVar = this.f;
        if (i8 == 0) {
            hzg.W(obj);
            i = qugVar.b;
            i2 = qugVar.d;
            xj5Var.h = scrollCaptureSession;
            xj5Var.i = qugVar;
            xj5Var.j = i;
            xj5Var.k = i2;
            xj5Var.n = 1;
            int i9 = q0gVar.a;
            if (i > i2) {
                wg3.l(d6e.l("Expected min=", i, i2, " ≤ max="));
                return null;
            }
            int i10 = i2 - i;
            if (i10 > i9) {
                wg3.l(d6e.l("Expected range (", i10, i9, ") to be ≤ viewportSize="));
                return null;
            }
            float f = i;
            float f2 = q0gVar.b;
            if (f < f2 || i2 > i9 + f2) {
                objB = q0gVar.b((((i10 / 2) + i) - (i9 / 2)) - f2, xj5Var);
                if (objB != vo6Var) {
                    objB = Unit.a;
                }
                if (objB != vo6Var) {
                    objB = Unit.a;
                }
            } else {
                objB = Unit.a;
            }
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (i8 == 1) {
            int i11 = xj5Var.k;
            int i12 = xj5Var.j;
            qug qugVar3 = xj5Var.i;
            ScrollCaptureSession scrollCaptureSession3 = (ScrollCaptureSession) xj5Var.h;
            hzg.W(obj);
            i = i12;
            qugVar = qugVar3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSession3;
        } else {
            if (i8 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = xj5Var.k;
            i3 = xj5Var.j;
            qugVar2 = xj5Var.i;
            scrollCaptureSession2 = (ScrollCaptureSession) xj5Var.h;
            hzg.W(obj);
        }
        iD = ixr.d(i3 - gmk.b(q0gVar.b), 0, q0gVar.a);
        iD2 = ixr.d(i4 - gmk.b(q0gVar.b), 0, q0gVar.a);
        i5 = qugVar2.a;
        i6 = qugVar2.c;
        if (iD == iD2) {
            return qug.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iD);
            qug qugVar4 = this.b;
            canvasLockHardwareCanvas.translate(-qugVar4.a, -qugVar4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iB = gmk.b(q0gVar.b);
            return new qug(i5, iD + iB, i6, iD2 + iB);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        qa0 qa0Var = qa0.E;
        xj5Var.h = scrollCaptureSession;
        xj5Var.i = qugVar;
        xj5Var.j = i;
        xj5Var.k = i2;
        xj5Var.n = 2;
        if (isg.F(xj5Var.getContext()).j(qa0Var, xj5Var) != vo6Var) {
            scrollCaptureSession2 = scrollCaptureSession;
            qugVar2 = qugVar;
            i3 = i;
            i4 = i2;
            iD = ixr.d(i3 - gmk.b(q0gVar.b), 0, q0gVar.a);
            iD2 = ixr.d(i4 - gmk.b(q0gVar.b), 0, q0gVar.a);
            i5 = qugVar2.a;
            i6 = qugVar2.c;
            if (iD == iD2) {
                return qug.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iD);
            qug qugVar5 = this.b;
            canvasLockHardwareCanvas.translate(-qugVar5.a, -qugVar5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iB2 = gmk.b(q0gVar.b);
            return new qug(i5, iD + iB2, i6, iD2 + iB2);
        }
        return vo6Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        ln1.f0(this.e, e5n.b, null, new le3((Object) this, (Object) runnable, (Continuation) null, (byte) 20), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        y1x y1xVarF0 = ln1.f0(this.e, null, null, new gl((Object) this, (Object) scrollCaptureSession, (Object) rect, (Object) consumer, (Continuation) null, (byte) 17), 3);
        y1xVarF0.m(new gp(cancellationSignal, (byte) 11));
        cancellationSignal.setOnCancelListener(new zj5(y1xVarF0, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(o41.a0(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((nqw) ((uhl) this.c.b)).setValue(Boolean.TRUE);
        runnable.run();
    }
}
