package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gh6 implements zhe {
    public static final gh6 a;
    private static final emv descriptor;

    static {
        gh6 gh6Var = new gh6();
        a = gh6Var;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.envelope.ContentPageMetaDto", gh6Var, 4);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("listIds", true);
        qjqVar.k("shareUrl", true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = ih6.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), xvhVarArr[1].getValue(), cn3.V(gdxVar), cn3.V(dh6.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        fh6 fh6Var;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ih6.e;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            fh6Var = (fh6) ut3Var.l(emvVar, 3, dh6.a);
            i = 15;
            str2 = str3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            String str4 = null;
            fh6 fh6Var2 = null;
            String str5 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str5 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                } else if (iY == 2) {
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    fh6Var2 = (fh6) zk5VarB.l(emvVar, 3, dh6.a);
                    i2 |= 8;
                }
            }
            list = list2;
            str = str4;
            fh6Var = fh6Var2;
            i = i2;
            str2 = str5;
        }
        zk5VarB.a(emvVar);
        return new ih6(i, str2, list, str, fh6Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ih6 ih6Var = (ih6) obj;
        ih6Var.getClass();
        fh6 fh6Var = ih6Var.d;
        String str = ih6Var.c;
        List list = ih6Var.b;
        String str2 = ih6Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ih6.e;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || fh6Var != null) {
            bl5VarB.q(emvVar, 3, dh6.a, fh6Var);
        }
        bl5VarB.a(emvVar);
    }
}
