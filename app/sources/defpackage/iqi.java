package defpackage;

import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iqi implements sg6 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final qzi e;

    public iqi(ov9 ov9Var, jpi jpiVar, qzi qziVar, o220 o220Var) {
        jpiVar.getClass();
        o220Var.getClass();
        this.b = ov9Var;
        this.c = jpiVar;
        this.d = o220Var;
        this.e = qziVar instanceof nzi ? (nzi) qziVar : null;
    }

    @Override // defpackage.sg6
    public final qgn a() {
        vf3 vf3VarM0;
        byte b = this.a;
        byte b2 = 6;
        whn whnVar = whn.b;
        qzi qziVar = this.e;
        switch (b) {
            case 0:
                nzi nziVar = (nzi) qziVar;
                if (nziVar == null) {
                    return whnVar;
                }
                return cn1.j(new kf(ued.c(((p320) ((o220) this.d)).e(nziVar.d), new fo7(null, this, b2)), (byte) 7), h.b);
            default:
                hm2 hm2Var = (hm2) this.c;
                fzi fziVar = (fzi) qziVar;
                if (fziVar == null) {
                    return whnVar;
                }
                long j = fziVar.e;
                boolean zR = hm2Var.k.r(j);
                sfk sfkVar = (sfk) this.b;
                if (zR) {
                    long jN = hm2Var.k.n();
                    sfkVar.getClass();
                    vf3VarM0 = new vf3(new z5e(b40.PRESENTATION_TYPE_MAP, sfkVar, jN, (byte) 6), (byte) 2);
                } else {
                    vf3VarM0 = sfk.m0(sfkVar, j, b40.PRESENTATION_TYPE_MAP, null, null, 24);
                }
                return new qin(vf3VarM0, new lgk(new t9l((byte) 6), (byte) 9), (byte) 0);
        }
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        byte b = this.a;
        he5 he5Var = he5.b;
        switch (b) {
            case 0:
                goi goiVar = ji6Var instanceof goi ? (goi) ji6Var : null;
                if (goiVar == null) {
                    return he5Var;
                }
                if (goiVar instanceof doi) {
                    long j = ((doi) goiVar).a.c;
                    jpi jpiVar = (jpi) this.c;
                    jpiVar.getClass();
                    return new de5(new toi(jpiVar, j, (byte) 3), (byte) 1).k(jpiVar.z);
                }
                if ((goiVar instanceof foi) || (goiVar instanceof eoi)) {
                    return he5Var;
                }
                k530.a();
                return null;
            default:
                Long lValueOf = ji6Var instanceof li6 ? Long.valueOf(((li6) ji6Var).a.a.b) : null;
                if (lValueOf == null) {
                    return he5Var;
                }
                long jLongValue = lValueOf.longValue();
                return new zd5(((lng) this.d).q(jLongValue), ((sfk) this.b).i0(jLongValue), (byte) 0);
        }
    }

    @Override // defpackage.sg6
    public final ycd c() {
        byte b = this.a;
        return w9a.b;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        byte b = this.a;
        whn whnVar = whn.b;
        switch (b) {
            case 0:
                nzi nziVar = (nzi) this.e;
                return nziVar != null ? ((jpi) this.c).l0(nziVar.d) : whnVar;
            default:
                return whnVar;
        }
    }

    public iqi(sfk sfkVar, hm2 hm2Var, qzi qziVar, lng lngVar) {
        sfkVar.getClass();
        hm2Var.getClass();
        this.b = sfkVar;
        this.c = hm2Var;
        this.d = lngVar;
        this.e = qziVar instanceof fzi ? (fzi) qziVar : null;
    }
}
