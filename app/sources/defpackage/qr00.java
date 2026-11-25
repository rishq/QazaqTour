package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qr00 implements zhe {
    public static final qr00 a;
    private static final emv descriptor;

    static {
        qr00 qr00Var = new qr00();
        a = qr00Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.TrendingTopSightPhotosMetaDto", qr00Var, 2);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a), cn3.V(nr00.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        pr00 pr00Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            str = (String) ut3Var.l(emvVar, 0, gdx.a);
            pr00Var = (pr00) ut3Var.l(emvVar, 1, nr00.a);
            i = 3;
        } else {
            String str2 = null;
            pr00 pr00Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    pr00Var2 = (pr00) zk5VarB.l(emvVar, 1, nr00.a);
                    i2 |= 2;
                }
            }
            str = str2;
            pr00Var = pr00Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new sr00(i, str, pr00Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        sr00 sr00Var = (sr00) obj;
        sr00Var.getClass();
        pr00 pr00Var = sr00Var.b;
        String str = sr00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || pr00Var != null) {
            bl5VarB.q(emvVar, 1, nr00.a, pr00Var);
        }
        bl5VarB.a(emvVar);
    }
}
