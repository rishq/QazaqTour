package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fu30 extends hs30 {
    public final /* synthetic */ rs30 b;
    public final /* synthetic */ edj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu30(edj edjVar, rs30 rs30Var, rs30 rs30Var2) {
        super(rs30Var);
        this.b = rs30Var2;
        this.c = edjVar;
    }

    @Override // defpackage.hs30, defpackage.rs30
    public final qs30 j(long j) {
        qs30 qs30VarJ = this.b.j(j);
        ss30 ss30Var = qs30VarJ.a;
        long j2 = ss30Var.b;
        long j3 = this.c.b;
        ss30 ss30Var2 = new ss30(ss30Var.a, j2 + j3);
        ss30 ss30Var3 = qs30VarJ.b;
        return new qs30(ss30Var2, new ss30(ss30Var3.a, ss30Var3.b + j3));
    }
}
