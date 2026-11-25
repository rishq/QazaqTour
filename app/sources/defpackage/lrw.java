package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lrw implements zhe {
    public static final lrw a;
    private static final emv descriptor;

    static {
        lrw lrwVar = new lrw();
        a = lrwVar;
        qjq qjqVar = new qjq("social-proof", lrwVar, 5);
        qjqVar.k("avatarURLs", true);
        qjqVar.k("description", true);
        qjqVar.k("participantCount", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 5));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V((egh) nrw.f[0].getValue());
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(sug.a), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        x8v x8vVar;
        String str;
        int i;
        Integer num;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nrw.f;
        int i2 = 0;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list2 = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 2, sug.a);
            String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
            list = list2;
            x8vVar = (x8v) ut3Var.l(emvVar, 4, v8v.a);
            str = str4;
            i = 31;
            num = num2;
            str2 = str3;
        } else {
            int i3 = 1;
            int i4 = 0;
            List list3 = null;
            x8v x8vVar2 = null;
            String str5 = null;
            Integer num3 = null;
            String str6 = null;
            while (i3 != 0) {
                int iY = zk5VarB.y(emvVar);
                int i5 = i2;
                if (iY == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iY != 0) {
                    if (iY == 1) {
                        str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i4 |= 2;
                    } else if (iY == 2) {
                        num3 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                        i4 |= 4;
                    } else if (iY == 3) {
                        str5 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i4 |= 8;
                    } else {
                        if (iY != 4) {
                            lr6.g(iY);
                            return null;
                        }
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 4, v8v.a);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    i2 = i5;
                    list3 = (List) zk5VarB.l(emvVar, i2, (egh) xvhVarArr[i5].getValue());
                    i4 |= 1;
                }
            }
            list = list3;
            x8vVar = x8vVar2;
            str = str5;
            i = i4;
            num = num3;
            str2 = str6;
        }
        zk5VarB.a(emvVar);
        return new nrw(i, list, str2, num, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nrw nrwVar = (nrw) obj;
        nrwVar.getClass();
        x8v x8vVar = nrwVar.e;
        String str = nrwVar.d;
        Integer num = nrwVar.c;
        String str2 = nrwVar.b;
        List list = nrwVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nrw.f;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 2, sug.a, num);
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
