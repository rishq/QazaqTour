package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vwo implements zhe {
    public static final vwo a;
    private static final emv descriptor;

    static {
        vwo vwoVar = new vwo();
        a = vwoVar;
        qjq qjqVar = new qjq("content", vwoVar, 6);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("paragraph", true);
        qjqVar.k("paragraphColor", true);
        qjqVar.k("button", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 4));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xwo.g;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[2].getValue()), cn3.V(cq3.a), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        i2p i2pVar;
        String str;
        x8v x8vVar;
        eq3 eq3Var;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xwo.g;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            i2p i2pVar2 = (i2p) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            eq3 eq3Var2 = (eq3) ut3Var.l(emvVar, 3, cq3.a);
            i2pVar = i2pVar2;
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            x8vVar = (x8v) ut3Var.l(emvVar, 5, v8v.a);
            eq3Var = eq3Var2;
            i = 63;
            str2 = str5;
            str3 = str4;
        } else {
            Object obj = null;
            i2p i2pVar3 = null;
            String str6 = null;
            x8v x8vVar2 = null;
            eq3 eq3Var3 = null;
            String str7 = null;
            String str8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        obj = null;
                        break;
                    case 1:
                        str7 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        i2pVar3 = (i2p) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                        i2 |= 4;
                        break;
                    case 3:
                        eq3Var3 = (eq3) zk5VarB.l(emvVar, 3, cq3.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str6 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 5, v8v.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            i2pVar = i2pVar3;
            str = str6;
            x8vVar = x8vVar2;
            eq3Var = eq3Var3;
            i = i2;
            str2 = str7;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new xwo(i, str3, str2, i2pVar, eq3Var, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xwo xwoVar = (xwo) obj;
        xwoVar.getClass();
        x8v x8vVar = xwoVar.f;
        String str = xwoVar.e;
        eq3 eq3Var = xwoVar.d;
        i2p i2pVar = xwoVar.c;
        String str2 = xwoVar.b;
        String str3 = xwoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xwo.g;
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || i2pVar != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), i2pVar);
        }
        if (bl5VarB.e(emvVar) || eq3Var != null) {
            bl5VarB.q(emvVar, 3, cq3.a, eq3Var);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 5, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
