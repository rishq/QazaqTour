package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o8q implements zhe {
    public static final o8q a;
    private static final emv descriptor;

    static {
        o8q o8qVar = new o8q();
        a = o8qVar;
        qjq qjqVar = new qjq("photo-highlights-carousel", o8qVar, 3);
        qjqVar.k("highlights", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 1));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) q8q.d[0].getValue()), cn3.V(gdx.a), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        x8v x8vVar;
        int i;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = q8q.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            x8vVar = (x8v) ut3Var.l(emvVar, 2, v8v.a);
            i = 7;
        } else {
            List list2 = null;
            x8v x8vVar2 = null;
            String str2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    x8vVar2 = (x8v) zk5VarB.l(emvVar, 2, v8v.a);
                    i2 |= 4;
                }
            }
            list = list2;
            x8vVar = x8vVar2;
            i = i2;
            str = str2;
        }
        zk5VarB.a(emvVar);
        return new q8q(i, list, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        q8q q8qVar = (q8q) obj;
        q8qVar.getClass();
        x8v x8vVar = q8qVar.c;
        String str = q8qVar.b;
        List list = q8qVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = q8q.d;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 2, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
