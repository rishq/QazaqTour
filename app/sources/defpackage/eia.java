package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class eia implements zhe {
    public static final eia a;
    private static final emv descriptor;

    static {
        eia eiaVar = new eia();
        a = eiaVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.service.EndpointPublicLandsStyle.PublicLandsStyleResponse.Source", eiaVar, 4);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("tiles", false);
        qjqVar.k("minzoom", false);
        qjqVar.k("maxzoom", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = gia.e;
        egh eghVarV = cn3.V(gdx.a);
        egh eghVarV2 = cn3.V((egh) xvhVarArr[1].getValue());
        sug sugVar = sug.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        Integer num;
        Integer num2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gia.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String str2 = (String) ut3Var.l(emvVar, 0, gdx.a);
            List list2 = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            list = list2;
            str = str2;
            num = (Integer) ut3Var.l(emvVar, 3, sugVar);
            num2 = num3;
            i = 15;
        } else {
            List list3 = null;
            String str3 = null;
            Integer num4 = null;
            Integer num5 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str3 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    list3 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else if (iY == 2) {
                    num5 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    num4 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                    i2 |= 8;
                }
            }
            list = list3;
            str = str3;
            num = num4;
            num2 = num5;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gia(i, str, list, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gia giaVar = (gia) obj;
        giaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gia.e;
        bl5VarB.q(emvVar, 0, gdx.a, giaVar.a);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), giaVar.b);
        sug sugVar = sug.a;
        bl5VarB.q(emvVar, 2, sugVar, giaVar.c);
        bl5VarB.q(emvVar, 3, sugVar, giaVar.d);
        bl5VarB.a(emvVar);
    }
}
