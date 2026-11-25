package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class saz implements paz {
    public final xp30 a;
    public final evw b;
    public final pl40 c;
    public final xme d;
    public final ttg e;
    public final hat f;
    public final t6 g;
    public final tgu h;
    public final qi6 i;
    public final auw j;
    public final x9z k;

    public saz(xp30 xp30Var, evw evwVar, pl40 pl40Var, euw euwVar, ymg ymgVar, xme xmeVar, ttg ttgVar, hat hatVar, t6 t6Var, fv5 fv5Var, tgu tguVar) {
        xp30Var.getClass();
        hatVar.getClass();
        tguVar.getClass();
        this.a = xp30Var;
        this.b = evwVar;
        this.c = pl40Var;
        this.d = xmeVar;
        this.e = ttgVar;
        this.f = hatVar;
        this.g = t6Var;
        this.h = tguVar;
        w5n.a.getClass();
        ((30 & 4) != 0 ? suw.INTERNAL : null).getClass();
        a6n a6nVar = a6n.a;
        a6n a6nVar2 = a6n.a;
        this.i = pl40Var.root();
        this.j = euwVar.a();
        this.k = ymgVar.h();
    }

    @Override // defpackage.paz
    public final wtw a(String str, qi6 qi6Var, suw suwVar, Long l) {
        byte[] bArrE;
        suwVar.getClass();
        boolean zT = StringsKt.T(str);
        auw auwVarA = this.j;
        if (zT) {
            return new j5n(auwVarA, auwVarA);
        }
        qi6 qi6VarI = qi6Var == null ? ((ugg) this.c.d).i() : qi6Var;
        if (!Intrinsics.f(qi6VarI, this.i)) {
            auwVarA = qi6VarI.d().a();
        }
        auw auwVar = auwVarA;
        boolean zIsValid = auwVar.isValid();
        xme xmeVar = this.d;
        if (zIsValid) {
            bArrE = auwVar.e();
        } else {
            byte[] bArr = new byte[16];
            loop2: while (true) {
                ((cxr) xmeVar.b).b(bArr);
                int i = 0;
                while (true) {
                    if (i < 16) {
                        if (bArr[i] != 0) {
                            break loop2;
                        }
                        i++;
                    }
                }
            }
            bArrE = bArr;
        }
        byte[] bArr2 = new byte[8];
        loop0: while (true) {
            ((cxr) xmeVar.b).b(bArr2);
            for (int i2 = 0; i2 < 8; i2++) {
                if (bArr2[i2] != 0) {
                    break loop0;
                }
            }
        }
        t6 t6Var = this.g;
        ub2 ub2Var = new ub2(t6Var.a, (LinkedHashMap) null, 4);
        ArrayList arrayList = new ArrayList();
        mxt mxtVarE = this.h.e(qi6VarI, ta20.W(bArrE), str, suwVar, ub2Var, CollectionsKt.M0(arrayList));
        guw guwVar = new guw(bArrE, bArr2, ((vgu) mxtVarE.b) == vgu.RECORD_AND_SAMPLE ? this.k : new z9z(false), true, false, (maz) mxtVarE.d);
        if (((vgu) mxtVarE.b) == vgu.DROP) {
            return new j5n(auwVar, guwVar);
        }
        xp30 xp30Var = this.a;
        cvw cvwVar = new cvw(xp30Var, this.b, str, suwVar, l != null ? l.longValue() : xp30Var.E(), this.e, this.f, auwVar, guwVar, t6Var, CollectionsKt.M0(arrayList));
        o2o.D(cvwVar, (ub2) mxtVarE.c);
        o2o.D(cvwVar, ub2Var);
        evw evwVar = this.b;
        if (evwVar != null) {
            evwVar.a(new y0s(cvwVar, (byte) 0), qi6VarI);
        }
        return new cw6(cvwVar);
    }
}
