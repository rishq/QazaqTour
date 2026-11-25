package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fry implements zhe {
    public static final fry a;
    private static final emv descriptor;

    static {
        fry fryVar = new fry();
        a = fryVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.ThreadInfo", fryVar, 6);
        qjqVar.k("threadId", false);
        qjqVar.k("state", false);
        qjqVar.k("n", false);
        qjqVar.k("p", false);
        qjqVar.k("tt", false);
        qjqVar.k("fc", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hry.g;
        egh eghVarV = cn3.V((egh) xvhVarArr[1].getValue());
        egh eghVarV2 = cn3.V(gdx.a);
        egh eghVarV3 = cn3.V((egh) xvhVarArr[4].getValue());
        sug sugVar = sug.a;
        return new egh[]{ojj.a, eghVarV, eghVarV2, sugVar, eghVarV3, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int iK;
        String str;
        int i;
        Thread.State state;
        long j;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hry.g;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            Thread.State state2 = (Thread.State) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            String str2 = (String) ut3Var.l(emvVar, 2, gdx.a);
            int iK2 = ut3Var.k();
            list = (List) ut3Var.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
            iK = ut3Var.k();
            str = str2;
            i = 63;
            state = state2;
            j = jO;
            i2 = iK2;
        } else {
            int i3 = 0;
            int iN = 0;
            boolean z = true;
            long jR = 0;
            List list2 = null;
            String str3 = null;
            Thread.State state3 = null;
            int iN2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        state3 = (Thread.State) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                        i3 |= 2;
                        break;
                    case 2:
                        str3 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        iN = zk5VarB.n(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        list2 = (List) zk5VarB.l(emvVar, 4, (egh) xvhVarArr[4].getValue());
                        i3 |= 16;
                        break;
                    case 5:
                        iN2 = zk5VarB.n(emvVar, 5);
                        i3 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            list = list2;
            iK = iN2;
            str = str3;
            i = i3;
            state = state3;
            j = jR;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new hry(i, j, state, str, i2, list, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hry hryVar = (hry) obj;
        hryVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hry.g;
        bl5VarB.g(emvVar, 0, hryVar.a);
        bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), hryVar.b);
        bl5VarB.q(emvVar, 2, gdx.a, hryVar.c);
        bl5VarB.B(3, hryVar.d, emvVar);
        bl5VarB.q(emvVar, 4, (egh) xvhVarArr[4].getValue(), hryVar.e);
        bl5VarB.B(5, hryVar.f, emvVar);
        bl5VarB.a(emvVar);
    }
}
