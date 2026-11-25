package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oix implements zhe {
    public static final oix a;
    private static final emv descriptor;

    static {
        oix oixVar = new oix();
        a = oixVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.dto.SubscriptionBenefitsTitleDto", oixVar, 1);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            str = (String) ((ut3) zk5VarB).l(emvVar, 0, gdx.a);
        } else {
            String str2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 = 1;
                }
            }
            str = str2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qix(i, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qix qixVar = (qix) obj;
        qixVar.getClass();
        String str = qixVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
