package defpackage;

import android.os.Trace;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j31 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a41 c;

    public /* synthetic */ j31(a41 a41Var, byte b) {
        this.b = b;
        this.c = a41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        a41 a41Var = this.c;
        switch (b) {
            case 0:
                x42 x42Var = a41Var.j;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!x42Var.isEmpty()) {
                    try {
                        ((Function0) x42Var.removeLast()).invoke();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Unit unit = Unit.a;
                Trace.endSection();
                return;
            case 1:
                a41Var.c2 = false;
                MotionEvent motionEvent = a41Var.U1;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    a41Var.G(motionEvent);
                    return;
                } else {
                    k530.f("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                a41.l(a41Var.getRoot());
                return;
            default:
                a41.l(a41Var.getRoot());
                return;
        }
    }
}
