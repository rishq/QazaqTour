package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yka implements zhe {
    public static final yka a;
    private static final emv descriptor;

    static {
        yka ykaVar = new yka();
        a = ykaVar;
        qjq qjqVar = new qjq("statList", ykaVar, 5);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("stats", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = gla.f;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, cn3.V(gdxVar), xvhVarArr[4].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        qla qlaVar;
        Long l;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gla.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            String str3 = (String) ut3Var.l(emvVar, 3, gdx.a);
            list = (List) ut3Var.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), null);
            i = 31;
            str = str3;
            qlaVar = qlaVar2;
            l = l2;
            str2 = strB;
        } else {
            boolean z = true;
            List list2 = null;
            String str4 = null;
            qla qlaVar3 = null;
            Long l3 = null;
            String strJ = null;
            int i2 = 0;
            while (z) {
                obj = obj;
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    qlaVar3 = (qla) zk5VarB.A(emvVar, 2, ola.a, qlaVar3);
                    i2 |= 4;
                } else if (iY == 3) {
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 4, (egh) xvhVarArr[4].getValue(), list2);
                    i2 |= 16;
                }
            }
            list = list2;
            i = i2;
            str = str4;
            qlaVar = qlaVar3;
            l = l3;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new gla(i, str2, l, qlaVar, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gla glaVar = (gla) obj;
        glaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gla.f;
        String str = glaVar.a;
        String str2 = glaVar.d;
        Long l = glaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, glaVar.c);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        bl5VarB.k(emvVar, 4, (egh) xvhVarArr[4].getValue(), glaVar.e);
        bl5VarB.a(emvVar);
    }
}
