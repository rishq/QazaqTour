package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qxh extends oro {
    public static final /* synthetic */ dgh[] o = {new lkr(qxh.class, "binaryClasses", "getBinaryClasses$org_jetbrains_kotlin_descriptors_jvm()Ljava/util/Map;", 0)};
    public final vns i;
    public final opv j;
    public final bcj k;
    public final uch l;
    public final wbj m;
    public final zg1 n;

    /* JADX WARN: Illegal instructions before constructor call */
    public qxh(opv opvVar, vns vnsVar) {
        b00 b00Var = (b00) opvVar.b;
        super((aal) b00Var.h, vnsVar.a);
        this.i = vnsVar;
        opv opvVarC = cn1.C(opvVar, this, null, 6);
        this.j = opvVarC;
        ((r79) b00Var.d).c().c.getClass();
        b3l b3lVar = b3l.g;
        b00 b00Var2 = (b00) opvVarC.b;
        fcj fcjVar = (fcj) b00Var2.a;
        this.k = new bcj(fcjVar, new pxh(this, (byte) 0));
        this.l = new uch(opvVarC, vnsVar, this);
        pxh pxhVar = new pxh(this, (byte) 1);
        y9a y9aVar = y9a.b;
        if (y9aVar == null) {
            fcj.a(27);
            throw null;
        }
        this.m = new wbj(fcjVar, pxhVar, y9aVar);
        this.n = ((dyg) b00Var2.m).c ? ofj.d : o41.R(opvVarC, vnsVar);
    }

    @Override // defpackage.oro, defpackage.hh8, defpackage.gh8
    public final ysw c() {
        return new ykg((Object) this, (byte) 3);
    }

    @Override // defpackage.df1, defpackage.bf1
    public final zg1 getAnnotations() {
        return this.n;
    }

    @Override // defpackage.oro, defpackage.fh8, defpackage.df1
    public final String toString() {
        return "Lazy Java package fragment: " + this.g + " of module " + ((aal) ((b00) this.j.b).h);
    }

    @Override // defpackage.nro
    public final kuk w() {
        return this.l;
    }
}
