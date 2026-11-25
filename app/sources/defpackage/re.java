package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class re implements sg6 {
    public final sfk a;
    public final hm2 b;
    public final yyi c;

    public re(sfk sfkVar, hm2 hm2Var, qzi qziVar) {
        sfkVar.getClass();
        hm2Var.getClass();
        this.a = sfkVar;
        this.b = hm2Var;
        this.c = qziVar instanceof yyi ? (yyi) qziVar : null;
    }

    @Override // defpackage.sg6
    public final qgn a() {
        qgn qgnVarM0;
        yyi yyiVar = this.c;
        if (yyiVar == null) {
            return whn.b;
        }
        long j = yyiVar.d;
        hm2 hm2Var = this.b;
        boolean zR = hm2Var.k.r(j);
        byte b = 1;
        byte b2 = 0;
        sfk sfkVar = this.a;
        if (zR) {
            long jN = hm2Var.k.n();
            sfkVar.getClass();
            qgnVarM0 = new qin(new vf3(new z5e("track", sfkVar, jN, (byte) 6), (byte) 2), new pe(new z9((byte) 1), b2), (byte) 0);
        } else {
            qgnVarM0 = sfk.m0(sfkVar, yyiVar.d, "track", null, null, 28);
        }
        return new qin(qgnVarM0, new pe(new z9((byte) 2), b), (byte) 0);
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        Long lValueOf;
        if (ji6Var instanceof li6) {
            lValueOf = Long.valueOf(((li6) ji6Var).a.a.b);
        } else {
            lValueOf = ji6Var instanceof ki6 ? Long.valueOf(((ki6) ji6Var).a.b.a.b) : null;
        }
        if (lValueOf != null) {
            return this.a.i0(lValueOf.longValue());
        }
        return he5.b;
    }

    @Override // defpackage.sg6
    public final ycd c() {
        if (this.c == null) {
            return w9a.b;
        }
        o0p o0pVar = oh6.a;
        u8 u8Var = new u8(this, (byte) 1);
        o0pVar.getClass();
        return new eto(new gb1(u8Var, null, (byte) 7), o0pVar, null).e;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        return whn.b;
    }
}
