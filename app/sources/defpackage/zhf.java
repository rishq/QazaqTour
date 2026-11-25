package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zhf extends io6 implements rt8 {
    public final Handler b;
    public final String c;
    public final boolean d;
    public final zhf e;

    public zhf(Handler handler, String str, boolean z) {
        this.b = handler;
        this.c = str;
        this.d = z;
        this.e = z ? this : new zhf(handler, str, true);
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.b.post(runnable)) {
            return;
        }
        r(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zhf)) {
            return false;
        }
        zhf zhfVar = (zhf) obj;
        return zhfVar.b == this.b && zhfVar.d == this.d;
    }

    public final int hashCode() {
        return (this.d ? 1231 : 1237) ^ System.identityHashCode(this.b);
    }

    @Override // defpackage.rt8
    public final void i(long j, d74 d74Var) {
        z21 z21Var = new z21(d74Var, this, (byte) 15);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(z21Var, j)) {
            d74Var.i(new um2(this, z21Var, (byte) 6));
        } else {
            r(d74Var.f, z21Var);
        }
    }

    @Override // defpackage.io6
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.d && Intrinsics.f(Looper.myLooper(), this.b.getLooper())) ? false : true;
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i, String str) {
        bb20.n(i);
        return str != null ? new ikl(this, str) : this;
    }

    @Override // defpackage.rt8
    public final ij9 o(long j, final Runnable runnable, CoroutineContext coroutineContext) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(runnable, j)) {
            return new ij9() { // from class: yhf
                @Override // defpackage.ij9
                public final void dispose() {
                    this.b.b.removeCallbacks(runnable);
                }
            };
        }
        r(coroutineContext, runnable);
        return f5n.b;
    }

    public final void r(CoroutineContext coroutineContext, Runnable runnable) {
        cn3.y(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        pi9 pi9Var = pi9.a;
        yn8.b.dispatch(coroutineContext, runnable);
    }

    @Override // defpackage.io6
    public final String toString() {
        zhf zhfVar;
        String str;
        pi9 pi9Var = pi9.a;
        zhf zhfVar2 = boj.a;
        if (this == zhfVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                zhfVar = zhfVar2.e;
            } catch (UnsupportedOperationException unused) {
                zhfVar = null;
            }
            str = this == zhfVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c;
        if (string == null) {
            string = this.b.toString();
        }
        return this.d ? d6e.m(string, ".immediate") : string;
    }

    public zhf(Handler handler) {
        this(handler, null, false);
    }
}
