package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gyb implements zhe {
    public static final gyb a;
    private static final emv descriptor;

    static {
        gyb gybVar = new gyb();
        a = gybVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.model.response.ExploreSuggestionsResponseApiModel.SuggestionFilter", gybVar, 3);
        qjqVar.k("id", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("recordTypes", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = iyb.d;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = iyb.d;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            str2 = (String) ut3Var.l(emvVar, 0, gdxVar);
            str = (String) ut3Var.l(emvVar, 1, gdxVar);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            List list2 = null;
            String str3 = null;
            String str4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str4 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str3 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                }
            }
            list = list2;
            str = str3;
            i = i2;
            str2 = str4;
        }
        zk5VarB.a(emvVar);
        return new iyb(i, str2, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iyb iybVar = (iyb) obj;
        iybVar.getClass();
        List list = iybVar.c;
        String str = iybVar.b;
        String str2 = iybVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = iyb.d;
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
