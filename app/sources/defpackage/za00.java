package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class za00 implements zhe {
    public static final za00 a;
    private static final emv descriptor;

    static {
        za00 za00Var = new za00();
        a = za00Var;
        qjq qjqVar = new qjq("trail-list", za00Var, 5);
        qjqVar.k("ranked", true);
        qjqVar.k("showMap", true);
        qjqVar.k("trails", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 7));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = bb00.f;
        ig3 ig3Var = ig3.a;
        return new egh[]{cn3.V(ig3Var), cn3.V(ig3Var), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(gdx.a), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Boolean bool;
        String str;
        x8v x8vVar;
        int i;
        Boolean bool2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = bb00.f;
        if (zk5VarB instanceof q78) {
            ig3 ig3Var = ig3.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Boolean bool3 = (Boolean) ut3Var.l(emvVar, 0, ig3Var);
            Boolean bool4 = (Boolean) ut3Var.l(emvVar, 1, ig3Var);
            list = (List) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            bool = bool4;
            str = (String) ut3Var.l(emvVar, 3, gdx.a);
            x8vVar = (x8v) ut3Var.l(emvVar, 4, v8v.a);
            i = 31;
            bool2 = bool3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            Boolean bool5 = null;
            String str2 = null;
            x8v x8vVar2 = null;
            Boolean bool6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bool6 = (Boolean) zk5VarB.l(emvVar, 0, ig3.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    bool5 = (Boolean) zk5VarB.l(emvVar, 1, ig3.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    list2 = (List) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                } else if (iY == 3) {
                    str2 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    x8vVar2 = (x8v) zk5VarB.l(emvVar, 4, v8v.a);
                    i2 |= 16;
                }
            }
            list = list2;
            bool = bool5;
            str = str2;
            x8vVar = x8vVar2;
            i = i2;
            bool2 = bool6;
        }
        zk5VarB.a(emvVar);
        return new bb00(i, bool2, bool, list, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bb00 bb00Var = (bb00) obj;
        bb00Var.getClass();
        x8v x8vVar = bb00Var.e;
        String str = bb00Var.d;
        List list = bb00Var.c;
        Boolean bool = bb00Var.b;
        Boolean bool2 = bb00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = bb00.f;
        if (bl5VarB.e(emvVar) || bool2 != null) {
            bl5VarB.q(emvVar, 0, ig3.a, bool2);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 1, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 4, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
