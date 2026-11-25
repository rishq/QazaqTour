package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hf5 implements sg6 {
    public final hm2 a;
    public final jpi b;
    public final czi c;

    public hf5(hm2 hm2Var, jpi jpiVar, qzi qziVar) {
        hm2Var.getClass();
        jpiVar.getClass();
        this.a = hm2Var;
        this.b = jpiVar;
        this.c = qziVar instanceof czi ? (czi) qziVar : null;
    }

    @Override // defpackage.sg6
    public final qgn a() {
        qgn qgnVarD0;
        czi cziVar = this.c;
        if (cziVar == null) {
            return whn.b;
        }
        long j = cziVar.d;
        boolean zR = this.a.k.r(j);
        byte b = 12;
        jpi jpiVar = this.b;
        if (zR) {
            jpiVar.getClass();
            qgnVarD0 = new vf3(new toi(jpiVar, j, b), (byte) 2);
        } else {
            qgnVarD0 = jpi.d0(jpiVar, j, cziVar.f, 12);
        }
        return new qin(qgnVarD0, new f84(new xi4((byte) 27), (byte) 6), (byte) 0);
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        return new fin(this.b.g0(1001L, this.a.k.p(), false), new f84(new nb4(ji6Var, this, (byte) 10), (byte) 7));
    }

    @Override // defpackage.sg6
    public final ycd c() {
        if (this.c == null) {
            return w9a.b;
        }
        o0p o0pVar = oh6.a;
        in3 in3Var = new in3(this, (byte) 14);
        o0pVar.getClass();
        return new eto(new gb1(in3Var, null, (byte) 7), o0pVar, null).e;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        czi cziVar = this.c;
        return cziVar != null ? this.b.l0(cziVar.d) : whn.b;
    }
}
