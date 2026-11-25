package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g1p extends x0 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ zae e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1p(tuc tucVar, zae zaeVar) {
        super(null, (byte) 8);
        this.f = tucVar;
        this.e = zaeVar;
    }

    @Override // defpackage.x0
    public final Object z1(k1p k1pVar) {
        cpy cpyVarA;
        cpy cpyVar;
        Object eqfVar;
        byte b = this.d;
        zae zaeVar = this.e;
        Object obj = this.f;
        rae raeVar = rae.c;
        sae saeVar = sae.c;
        switch (b) {
            case 0:
                k1pVar.getClass();
                sqf sqfVar = (sqf) ((tuc) obj).c;
                Application application = sqfVar.b;
                gbe gbeVar = sqfVar.a;
                gbeVar.getClass();
                if (zaeVar.equals(raeVar) || zaeVar.equals(saeVar)) {
                    cpy cpyVarA2 = gbeVar.a(k1pVar.a());
                    cpyVarA = gbeVar.a(k1pVar.a());
                    cpyVar = cpyVarA2;
                } else {
                    String strA = k1pVar.a();
                    apy apyVarG = yjx.g(strA, strA);
                    String strA2 = k1pVar.a();
                    cpyVar = apyVarG;
                    cpyVarA = yjx.g(strA2, strA2);
                }
                if (k1pVar instanceof j1p) {
                    j1p j1pVar = (j1p) k1pVar;
                    s8q s8qVar = j1pVar.c;
                    eqfVar = new fqf(cpyVar, cpyVarA, x2j.V(s8qVar, application, nbq.ExtraLarge), x2j.V(s8qVar, application, nbq.Large), j1pVar.a, zaeVar.a(j1pVar.b));
                } else {
                    if (!(k1pVar instanceof i1p)) {
                        k530.a();
                        return null;
                    }
                    i1p i1pVar = (i1p) k1pVar;
                    s8q s8qVar2 = i1pVar.c;
                    String strV = x2j.V(s8qVar2, application, nbq.ExtraLarge);
                    String strV2 = x2j.V(s8qVar2, application, nbq.Large);
                    String str = i1pVar.a;
                    ha00 ha00Var = i1pVar.d;
                    eqfVar = new eqf(cpyVar, cpyVarA, strV, strV2, str, new dqf(ha00Var.a, ha00Var.b, ha00Var.c, ha00Var.d));
                }
                return eqfVar;
            default:
                k1pVar.getClass();
                z9v z9vVar = (z9v) ((xme) obj).c;
                Application application2 = z9vVar.b;
                k6q k6qVar = z9vVar.a;
                if (k1pVar instanceof j1p) {
                    j1p j1pVar2 = (j1p) k1pVar;
                    String strA3 = j1pVar2.b;
                    s8q s8qVar3 = j1pVar2.c;
                    String str2 = strA3 + "_" + String.valueOf(s8qVar3.a);
                    k6qVar.getClass();
                    if (zaeVar.equals(raeVar) || zaeVar.equals(saeVar)) {
                        strA3 = k6qVar.a(s8qVar3.b);
                    }
                    return new v9v(str2, strA3, o2o.F(s8qVar3, application2, k6qVar));
                }
                if (!(k1pVar instanceof i1p)) {
                    k530.a();
                    return null;
                }
                i1p i1pVar2 = (i1p) k1pVar;
                String strA4 = i1pVar2.b;
                s8q s8qVar4 = i1pVar2.c;
                String str3 = strA4 + "_" + String.valueOf(s8qVar4.a);
                k6qVar.getClass();
                if (zaeVar.equals(raeVar) || zaeVar.equals(saeVar)) {
                    strA4 = k6qVar.a(s8qVar4.b);
                }
                String str4 = strA4;
                c9e c9eVarF = o2o.F(s8qVar4, application2, k6qVar);
                q6z q6zVar = i1pVar2.e;
                o6z o6zVar = q6zVar instanceof o6z ? (o6z) q6zVar : null;
                String str5 = o6zVar != null ? o6zVar.b : null;
                ha00 ha00Var2 = i1pVar2.d;
                return new u9v(str3, str4, c9eVarF, str5, ha00Var2.b, ha00Var2.c, String.valueOf(ha00Var2.a), !zaeVar.equals(wae.c));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1p(xme xmeVar, zae zaeVar, vwh vwhVar) {
        super(vwhVar, (byte) 8);
        this.f = xmeVar;
        this.e = zaeVar;
    }
}
