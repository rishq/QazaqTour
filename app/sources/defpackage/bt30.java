package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bt30 implements l7o, b5o, n4o {
    public final Object b = new Object();
    public final int c;
    public final w470 d;
    public int e;
    public int f;
    public int g;
    public Exception h;
    public boolean i;

    public bt30(int i, w470 w470Var) {
        this.c = i;
        this.d = w470Var;
    }

    public final void a() {
        int i = this.e;
        int i2 = this.f;
        int i3 = i + i2 + this.g;
        int i4 = this.c;
        if (i3 == i4) {
            Exception exc = this.h;
            w470 w470Var = this.d;
            if (exc != null) {
                int length = String.valueOf(i2).length();
                w470Var.c(new ExecutionException(rr4.g(i2, i4, " out of ", " underlying tasks failed", new StringBuilder(String.valueOf(i4).length() + length + 8 + 24)), this.h));
            } else if (this.i) {
                w470Var.d();
            } else {
                w470Var.a(null);
            }
        }
    }

    @Override // defpackage.n4o
    public final void e() {
        synchronized (this.b) {
            this.g++;
            this.i = true;
            a();
        }
    }

    @Override // defpackage.l7o
    public final void onSuccess(Object obj) {
        synchronized (this.b) {
            this.e++;
            a();
        }
    }

    @Override // defpackage.b5o
    public final void p(Exception exc) {
        synchronized (this.b) {
            this.f++;
            this.h = exc;
            a();
        }
    }
}
