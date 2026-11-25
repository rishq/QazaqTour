package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q0i extends x0 {
    public final n0i d;
    public final mzh e;
    public final long f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ mzh h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ yy k;
    public final /* synthetic */ ja3 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ long o;
    public final /* synthetic */ e1i p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0i(long j, boolean z, n0i n0iVar, mzh mzhVar, int i, int i2, yy yyVar, ja3 ja3Var, int i3, int i4, long j2, e1i e1iVar) {
        super((byte) 10);
        this.g = z;
        this.h = mzhVar;
        this.i = i;
        this.j = i2;
        this.k = yyVar;
        this.l = ja3Var;
        this.m = i3;
        this.n = i4;
        this.o = j2;
        this.p = e1iVar;
        this.d = n0iVar;
        this.e = mzhVar;
        this.f = e96.b(0, z ? b96.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : b96.g(j), 5);
    }

    public final t0i V1(int i, long j) {
        n0i n0iVar = this.d;
        Object objE = n0iVar.e(i);
        Object objA = n0iVar.b.a(i);
        return new t0i(i, o1(this.e, i, j), this.g, this.k, this.l, this.h.c.getLayoutDirection(), this.m, this.n, i == this.i + (-1) ? 0 : this.j, this.o, objE, objA, this.p.o, j);
    }

    @Override // defpackage.x0
    public final nzh l1(int i, long j, int i2, int i3) {
        return V1(i, j);
    }
}
