package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dln implements zhe {
    public static final dln a;
    private static final emv descriptor;

    static {
        dln dlnVar = new dln();
        a = dlnVar;
        qjq qjqVar = new qjq("com.alltrails.observations.data.models.ObservationApiResponse.Suggestion", dlnVar, 8);
        qjqVar.k("id", true);
        qjqVar.k("probability", false);
        qjqVar.k("displayName", false);
        qjqVar.k("subtitle", true);
        qjqVar.k("description", true);
        qjqVar.k("images", true);
        qjqVar.k("taxonomy", true);
        qjqVar.k("safety", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = fln.i;
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, ql9.a, gdxVar, cn3.V(gdxVar), cn3.V(mkn.a), cn3.V((egh) xvhVarArr[5].getValue()), cn3.V(gln.a), cn3.V(ykn.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        List list;
        Long l;
        aln alnVar;
        iln ilnVar;
        String str;
        okn oknVar;
        String str2;
        double d;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = fln.i;
        int i2 = 7;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            double dS = ut3Var.s();
            String strB = ut3Var.B();
            String str3 = (String) ut3Var.l(emvVar, 3, gdx.a);
            okn oknVar2 = (okn) ut3Var.l(emvVar, 4, mkn.a);
            List list2 = (List) ut3Var.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
            iln ilnVar2 = (iln) ut3Var.l(emvVar, 6, gln.a);
            list = list2;
            l = l2;
            alnVar = (aln) ut3Var.l(emvVar, 7, ykn.a);
            ilnVar = ilnVar2;
            str = str3;
            oknVar = oknVar2;
            i = 255;
            str2 = strB;
            d = dS;
        } else {
            boolean z = true;
            int i3 = 0;
            double dG = 0.0d;
            List list3 = null;
            Long l3 = null;
            aln alnVar2 = null;
            iln ilnVar3 = null;
            String str4 = null;
            okn oknVar3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i3 |= 1;
                        break;
                    case 1:
                        dG = zk5VarB.G(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        break;
                    case 4:
                        oknVar3 = (okn) zk5VarB.l(emvVar, 4, mkn.a);
                        i3 |= 16;
                        break;
                    case 5:
                        list3 = (List) zk5VarB.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
                        i3 |= 32;
                        continue;
                    case 6:
                        ilnVar3 = (iln) zk5VarB.l(emvVar, 6, gln.a);
                        i3 |= 64;
                        continue;
                    case 7:
                        alnVar2 = (aln) zk5VarB.l(emvVar, i2, ykn.a);
                        i3 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 7;
            }
            i = i3;
            list = list3;
            l = l3;
            alnVar = alnVar2;
            ilnVar = ilnVar3;
            str = str4;
            oknVar = oknVar3;
            str2 = strJ;
            d = dG;
        }
        zk5VarB.a(emvVar);
        return new fln(i, l, d, str2, str, oknVar, list, ilnVar, alnVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fln flnVar = (fln) obj;
        flnVar.getClass();
        Long l = flnVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = fln.i;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        double d = flnVar.b;
        aln alnVar = flnVar.h;
        iln ilnVar = flnVar.g;
        List list = flnVar.f;
        okn oknVar = flnVar.e;
        String str = flnVar.d;
        bl5VarB.l(emvVar, 1, d);
        bl5VarB.p(emvVar, 2, flnVar.c);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || oknVar != null) {
            bl5VarB.q(emvVar, 4, mkn.a, oknVar);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 5, (egh) xvhVarArr[5].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || ilnVar != null) {
            bl5VarB.q(emvVar, 6, gln.a, ilnVar);
        }
        if (bl5VarB.e(emvVar) || alnVar != null) {
            bl5VarB.q(emvVar, 7, ykn.a, alnVar);
        }
        bl5VarB.a(emvVar);
    }
}
