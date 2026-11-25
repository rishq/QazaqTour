package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gf00 extends x8k {
    public final c9k i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf00(long j, vie vieVar, c9k c9kVar, ff00 ff00Var, double d, boolean z) {
        super(j, vieVar, c9kVar, z, d);
        vieVar.getClass();
        c9kVar.getClass();
        ff00Var.getClass();
        this.i = c9kVar;
    }

    @Override // defpackage.x8k
    public abstract vie b();

    @Override // defpackage.x8k
    public abstract long c();

    @Override // defpackage.x8k
    public abstract boolean e();

    @Override // defpackage.x8k
    public final c9k g() {
        return this.i;
    }

    public abstract double h();

    public abstract ff00 i();
}
