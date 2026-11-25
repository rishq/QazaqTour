package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jdq {
    public int b;
    public int c;
    public long d = 0;
    public long e = kdq.a;
    public long f = 0;

    public abstract int Z(az azVar);

    public int a0() {
        return (int) (this.d & 4294967295L);
    }

    public int b0() {
        return (int) (this.d >> 32);
    }

    public final void d0() {
        this.b = ixr.d((int) (this.d >> 32), b96.j(this.e), b96.h(this.e));
        int iD = ixr.d((int) (this.d & 4294967295L), b96.i(this.e), b96.g(this.e));
        this.c = iD;
        int i = this.b;
        long j = this.d;
        this.f = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iD - ((int) (j & 4294967295L))) / 2)));
    }

    public void h0(long j, float f, m4f m4fVar) {
        i0(j, f, null);
    }

    public abstract void i0(long j, float f, Function1 function1);

    public final void m0(long j) {
        if (uug.a(this.d, j)) {
            return;
        }
        this.d = j;
        d0();
    }

    public final void n0(long j) {
        if (b96.b(this.e, j)) {
            return;
        }
        this.e = j;
        d0();
    }

    public Object r() {
        return null;
    }
}
