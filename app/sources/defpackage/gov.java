package defpackage;

import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gov implements zhe {
    public static final gov a;
    private static final emv descriptor;

    static {
        gov govVar = new gov();
        a = govVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.ServiceCustomRoutesApiModelShared.Alert", govVar, 4);
        qjqVar.k(ContentType.Message.TYPE, false);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("iconCode", false);
        qjqVar.k("level", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = iov.e;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, xvhVarArr[3].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        kov kovVar;
        int i;
        String str;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = iov.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            kovVar = (kov) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            i = 15;
            str = strB;
            str2 = strB2;
            str3 = strB3;
        } else {
            boolean z = true;
            kov kovVar2 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ3 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    kovVar2 = (kov) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), kovVar2);
                    i2 |= 8;
                }
            }
            kovVar = kovVar2;
            i = i2;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new iov(i, str, str2, str3, kovVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iov iovVar = (iov) obj;
        iovVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = iov.e;
        bl5VarB.p(emvVar, 0, iovVar.a);
        bl5VarB.p(emvVar, 1, iovVar.b);
        bl5VarB.p(emvVar, 2, iovVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), iovVar.d);
        bl5VarB.a(emvVar);
    }
}
