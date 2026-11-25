package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zi10 implements zhe {
    public static final zi10 a;
    private static final emv descriptor;

    static {
        zi10 zi10Var = new zi10();
        a = zi10Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.dto.UpsellBannerContentDto", zi10Var, 4);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("subtitle", true);
        qjqVar.k("clickAction", true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(o9h.a), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        x8v x8vVar;
        k9h k9hVar;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            k9h k9hVar2 = (k9h) ut3Var.l(emvVar, 2, o9h.a);
            str = str4;
            x8vVar = (x8v) ut3Var.l(emvVar, 3, v8v.a);
            k9hVar = k9hVar2;
            i = 15;
            str2 = str3;
        } else {
            String str5 = null;
            x8v x8vVar2 = null;
            k9h k9hVar3 = null;
            String str6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str6 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    k9hVar3 = (k9h) zk5VarB.l(emvVar, 2, o9h.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    x8vVar2 = (x8v) zk5VarB.l(emvVar, 3, v8v.a);
                    i2 |= 8;
                }
            }
            str = str5;
            x8vVar = x8vVar2;
            k9hVar = k9hVar3;
            i = i2;
            str2 = str6;
        }
        zk5VarB.a(emvVar);
        return new bj10(i, str2, str, k9hVar, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bj10 bj10Var = (bj10) obj;
        bj10Var.getClass();
        x8v x8vVar = bj10Var.d;
        k9h k9hVar = bj10Var.c;
        String str = bj10Var.b;
        String str2 = bj10Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || k9hVar != null) {
            bl5VarB.q(emvVar, 2, o9h.a, k9hVar);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 3, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
