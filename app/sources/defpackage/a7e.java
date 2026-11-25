package defpackage;

import com.google.android.gms.location.FusedLocationProviderClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a7e implements zhe {
    public static final a7e a;
    private static final emv descriptor;

    static {
        a7e a7eVar = new a7e();
        a = a7eVar;
        qjq qjqVar = new qjq("alltrails.kmp.model.location.GPSLocation", a7eVar, 8);
        qjqVar.k("location", false);
        qjqVar.k("timestamp", false);
        qjqVar.k("horizontalAccuracy", false);
        qjqVar.k(FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, false);
        qjqVar.k("speed", true);
        qjqVar.k("speedAccuracy", true);
        qjqVar.k("course", true);
        qjqVar.k("courseAccuracy", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{c7e.i[0].getValue(), ql9Var, ql9Var, ql9Var, cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        f8j f8jVar;
        Double d;
        int i;
        Double d2;
        Double d3;
        Double d4;
        double d5;
        double d6;
        double d7;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = c7e.i;
        int i2 = 7;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            f8j f8jVar2 = (f8j) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            double dS3 = ut3Var.s();
            ql9 ql9Var = ql9.a;
            Double d8 = (Double) ut3Var.l(emvVar, 4, ql9Var);
            Double d9 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            Double d10 = (Double) ut3Var.l(emvVar, 6, ql9Var);
            f8jVar = f8jVar2;
            d = (Double) ut3Var.l(emvVar, 7, ql9Var);
            i = 255;
            d2 = d10;
            d3 = d9;
            d4 = d8;
            d5 = dS;
            d6 = dS2;
            d7 = dS3;
        } else {
            boolean z = true;
            int i3 = 0;
            Double d11 = null;
            Double d12 = null;
            Double d13 = null;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            f8j f8jVar3 = null;
            Double d14 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        f8jVar3 = (f8j) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), f8jVar3);
                        i3 |= 1;
                        break;
                    case 1:
                        dG = zk5VarB.G(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        dG2 = zk5VarB.G(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        dG3 = zk5VarB.G(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        d13 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        d12 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i3 |= 32;
                        continue;
                    case 6:
                        d11 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i3 |= 64;
                        continue;
                    case 7:
                        d14 = (Double) zk5VarB.l(emvVar, i2, ql9.a);
                        i3 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 7;
            }
            f8jVar = f8jVar3;
            d = d14;
            i = i3;
            d2 = d11;
            d3 = d12;
            d4 = d13;
            d5 = dG;
            d6 = dG2;
            d7 = dG3;
        }
        zk5VarB.a(emvVar);
        return new c7e(i, f8jVar, d5, d6, d7, d4, d3, d2, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        c7e c7eVar = (c7e) obj;
        c7eVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) c7e.i[0].getValue();
        f8j f8jVar = c7eVar.a;
        Double d = c7eVar.h;
        Double d2 = c7eVar.g;
        Double d3 = c7eVar.f;
        Double d4 = c7eVar.e;
        bl5VarB.k(emvVar, 0, eghVar, f8jVar);
        bl5VarB.l(emvVar, 1, c7eVar.b);
        bl5VarB.l(emvVar, 2, c7eVar.c);
        bl5VarB.l(emvVar, 3, c7eVar.d);
        if (bl5VarB.e(emvVar) || d4 != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d4);
        }
        if (bl5VarB.e(emvVar) || d3 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 7, ql9.a, d);
        }
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
