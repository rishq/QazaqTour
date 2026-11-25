package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class huw implements zhe {
    public static final huw a;
    private static final emv descriptor;

    static {
        huw huwVar = new huw();
        a = huwVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.SpanEvent", huwVar, 3);
        qjqVar.k("name", true);
        qjqVar.k("time_unix_nano", true);
        qjqVar.k("attributes", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a), cn3.V(ojj.a), cn3.V((egh) juw.d[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        Long l;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = juw.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            str = (String) ut3Var.l(emvVar, 0, gdx.a);
            l = (Long) ut3Var.l(emvVar, 1, ojj.a);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            List list2 = null;
            String str2 = null;
            Long l2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str2 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    l2 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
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
            str = str2;
            i = i2;
            l = l2;
        }
        zk5VarB.a(emvVar);
        return new juw(i, str, l, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        juw juwVar = (juw) obj;
        juwVar.getClass();
        List list = juwVar.c;
        Long l = juwVar.b;
        String str = juwVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = juw.d;
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
