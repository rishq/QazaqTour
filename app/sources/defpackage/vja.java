package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vja implements zhe {
    public static final vja a;
    private static final emv descriptor;

    static {
        vja vjaVar = new vja();
        a = vjaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response", vjaVar, 4);
        qjqVar.k("reelId", false);
        qjqVar.k("gridTitle", true);
        qjqVar.k("footer", true);
        qjqVar.k("slides", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), cn3.V(xja.a), kka.b};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        zja zjaVar;
        String str;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String str3 = (String) ut3Var.l(emvVar, 1, gdx.a);
            zja zjaVar2 = (zja) ut3Var.l(emvVar, 2, xja.a);
            list = (List) ut3Var.A(emvVar, 3, kka.b, null);
            i = 15;
            zjaVar = zjaVar2;
            str = str3;
            str2 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            List list2 = null;
            zja zjaVar3 = null;
            String str4 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str4 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    zjaVar3 = (zja) zk5VarB.l(emvVar, 2, xja.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 3, kka.b, list2);
                    i2 |= 8;
                }
            }
            list = list2;
            i = i2;
            zjaVar = zjaVar3;
            str = str4;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new rla(i, str2, str, zjaVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rla rlaVar = (rla) obj;
        rlaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = rlaVar.a;
        zja zjaVar = rlaVar.c;
        String str2 = rlaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || zjaVar != null) {
            bl5VarB.q(emvVar, 2, xja.a, zjaVar);
        }
        bl5VarB.k(emvVar, 3, kka.b, rlaVar.d);
        bl5VarB.a(emvVar);
    }
}
