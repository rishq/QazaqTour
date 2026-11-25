package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g6x extends n6x {
    public d5 c;
    public int d;
    public int e;

    public g6x(long j, d5 d5Var) {
        super(j);
        this.c = d5Var;
    }

    @Override // defpackage.n6x
    public final void a(n6x n6xVar) {
        synchronized (cn3.j) {
            n6xVar.getClass();
            this.c = ((g6x) n6xVar).c;
            this.d = ((g6x) n6xVar).d;
            this.e = ((g6x) n6xVar).e;
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.n6x
    public final n6x b(long j) {
        return new g6x(j, this.c);
    }

    public final d5 c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public final void f(d5 d5Var) {
        this.c = d5Var;
    }

    public final void g(int i) {
        this.d = i;
    }

    public final void h(int i) {
        this.e = i;
    }
}
