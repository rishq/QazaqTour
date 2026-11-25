package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bir implements zhe {
    public static final bir a;
    private static final emv descriptor;

    static {
        bir birVar = new bir();
        a = birVar;
        qjq qjqVar = new qjq("progress-tracker", birVar, 8);
        qjqVar.k("state", true);
        qjqVar.k("current", true);
        qjqVar.k("target", true);
        qjqVar.k(onh.MAP_MARKER_TYPE, true);
        qjqVar.k("trailingLabel", true);
        qjqVar.k("progressFraction", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 3));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V((egh) dir.i[0].getValue());
        sug sugVar = sug.a;
        egh eghVarV2 = cn3.V(sugVar);
        egh eghVarV3 = cn3.V(sugVar);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(fcd.a), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        gir girVar;
        x8v x8vVar;
        int i;
        String str;
        Float f;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = dir.i;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            gir girVar2 = (gir) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 1, sugVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 4, gdxVar);
            Float f2 = (Float) ut3Var.l(emvVar, 5, fcd.a);
            String str6 = (String) ut3Var.l(emvVar, 6, gdxVar);
            girVar = girVar2;
            x8vVar = (x8v) ut3Var.l(emvVar, 7, v8v.a);
            i = 255;
            str = str6;
            f = f2;
            str2 = str4;
            str3 = str5;
            num = num4;
            num2 = num3;
        } else {
            Object obj = null;
            gir girVar3 = null;
            x8v x8vVar2 = null;
            String str7 = null;
            Float f3 = null;
            String str8 = null;
            String str9 = null;
            Integer num5 = null;
            Integer num6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        girVar3 = (gir) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                        i2 |= 1;
                        break;
                    case 1:
                        num6 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                        i2 |= 2;
                        break;
                    case 2:
                        num5 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                        i2 |= 4;
                        break;
                    case 3:
                        str8 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str9 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        f3 = (Float) zk5VarB.l(emvVar, 5, fcd.a);
                        i2 |= 32;
                        break;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        continue;
                    case 7:
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 7, v8v.a);
                        i2 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            girVar = girVar3;
            x8vVar = x8vVar2;
            i = i2;
            str = str7;
            f = f3;
            str2 = str8;
            str3 = str9;
            num = num5;
            num2 = num6;
        }
        zk5VarB.a(emvVar);
        return new dir(i, girVar, num2, num, str2, str3, f, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dir dirVar = (dir) obj;
        dirVar.getClass();
        x8v x8vVar = dirVar.h;
        String str = dirVar.g;
        Float f = dirVar.f;
        String str2 = dirVar.e;
        String str3 = dirVar.d;
        Integer num = dirVar.c;
        Integer num2 = dirVar.b;
        gir girVar = dirVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = dir.i;
        if (bl5VarB.e(emvVar) || girVar != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), girVar);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 1, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 2, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 5, fcd.a, f);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 7, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
