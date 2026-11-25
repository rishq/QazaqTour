package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zch extends hvo {
    public final z79 l;
    public final emr m;
    public final hdh n;
    public final dkl o;
    public final p410 p;
    public final String q;

    /* JADX WARN: Code duplicated, block: B:30:0x00e2  */
    public zch(z79 z79Var, emr emrVar, hdh hdhVar, dkl dklVar, p410 p410Var) {
        String string;
        String strQ;
        String string2;
        emrVar.getClass();
        dklVar.getClass();
        p410Var.getClass();
        this.l = z79Var;
        this.m = emrVar;
        this.n = hdhVar;
        this.o = dklVar;
        this.p = p410Var;
        if (hdhVar.i()) {
            strQ = dklVar.getString(hdhVar.f.d) + dklVar.getString(hdhVar.f.e);
        } else {
            z5c z5cVar = odh.a;
            jch jchVarB = odh.b(emrVar, dklVar, p410Var, true);
            if (jchVarB == null) {
                ktg.o(z79Var, "No field signature for property: ");
                throw null;
            }
            String str = jchVarB.w;
            String str2 = jchVarB.x;
            StringBuilder sb = new StringBuilder(abh.a(str));
            eh8 eh8VarH = z79Var.h();
            eh8VarH.getClass();
            if (Intrinsics.f(z79Var.getVisibility(), a79.d) && (eh8VarH instanceof n79)) {
                flr flrVar = ((n79) eh8VarH).f;
                uhe uheVar = ndh.g;
                uheVar.getClass();
                Integer num = (Integer) z7j.K(flrVar, uheVar);
                string = "$" + gkl.a.replace((num == null || (string2 = dklVar.getString(num.intValue())) == null) ? "main" : string2, "_");
            } else if (Intrinsics.f(z79Var.getVisibility(), a79.a) && (eh8VarH instanceof nro)) {
                p79 p79Var = z79Var.G;
                if (p79Var instanceof tch) {
                    tch tchVar = (tch) p79Var;
                    if (tchVar.c != null) {
                        StringBuilder sb2 = new StringBuilder("$");
                        String str3 = tchVar.b.a;
                        if (str3 == null) {
                            wbh.a(10);
                            throw null;
                        }
                        sb2.append(ckl.e(StringsKt.k0('/', str3, str3)).b());
                        string = sb2.toString();
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            strQ = u.q(sb, string, "()", str2);
        }
        this.q = strQ;
    }

    @Override // defpackage.hvo
    public final String q() {
        return this.q;
    }
}
