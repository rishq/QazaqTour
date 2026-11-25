package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ala implements zhe {
    public static final ala a;
    private static final emv descriptor;

    static {
        ala alaVar = new ala();
        a = alaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response.Slide.StatList.Stat", alaVar, 2);
        qjqVar.k("value", false);
        qjqVar.k(onh.MAP_MARKER_TYPE, true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cla.c[0].getValue(), cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = cla.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            String str2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                }
            }
            list = list2;
            str = str2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cla(i, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cla claVar = (cla) obj;
        claVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) cla.c[0].getValue();
        List list = claVar.a;
        String str = claVar.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
