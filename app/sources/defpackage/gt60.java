package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gt60 extends p270 {
    public final /* synthetic */ byte c = 0;
    public final Object d;

    public gt60(ci40 ci40Var) {
        super(ci40Var);
        this.d = new nh40();
    }

    @Override // defpackage.p270, defpackage.ci40
    public tg40 d(int i, tg40 tg40Var, boolean z) {
        switch (this.c) {
            case 0:
                ci40 ci40Var = this.b;
                tg40 tg40VarD = ci40Var.d(i, tg40Var, z);
                if (ci40Var.e(tg40VarD.c, (nh40) this.d, 0L).b()) {
                    Object obj = tg40Var.a;
                    Object obj2 = tg40Var.b;
                    int i2 = tg40Var.c;
                    long j = tg40Var.d;
                    k740 k740Var = k740.b;
                    tg40VarD.b(obj, obj2, i2, j, true);
                } else {
                    tg40VarD.e = true;
                }
                return tg40VarD;
            default:
                return super.d(i, tg40Var, z);
        }
    }

    @Override // defpackage.p270, defpackage.ci40
    public nh40 e(int i, nh40 nh40Var, long j) {
        switch (this.c) {
            case 1:
                this.b.e(i, nh40Var, j);
                o040 o040Var = (o040) this.d;
                nh40Var.b = o040Var;
                vx30 vx30Var = o040Var.b;
                return nh40Var;
            default:
                return super.e(i, nh40Var, j);
        }
    }

    public gt60(ci40 ci40Var, o040 o040Var) {
        super(ci40Var);
        this.d = o040Var;
    }
}
