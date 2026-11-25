package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vwm implements zhe {
    public static final vwm a;
    private static final emv descriptor;

    static {
        vwm vwmVar = new vwm();
        a = vwmVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.NetworkCaptureRuleRemoteConfig", vwmVar, 8);
        qjqVar.k("id", false);
        qjqVar.k("duration", false);
        qjqVar.k("method", false);
        qjqVar.k(RtspHeaders.Values.URL, false);
        qjqVar.k("expires_in", true);
        qjqVar.k("max_size", true);
        qjqVar.k("max_count", true);
        qjqVar.k("status_codes", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = xwm.i;
        gdx gdxVar = gdx.a;
        ojj ojjVar = ojj.a;
        return new egh[]{gdxVar, cn3.V(ojjVar), gdxVar, gdxVar, ojjVar, ojjVar, sug.a, xvhVarArr[7].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Set set;
        int i;
        Long l;
        String str;
        String str2;
        String str3;
        long j;
        long j2;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xwm.i;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            int iK = ut3Var.k();
            set = (Set) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            i = 255;
            l = l2;
            str = strB;
            str2 = strB2;
            str3 = strB3;
            j = jO;
            j2 = jO2;
            i2 = iK;
        } else {
            int iN = 0;
            boolean z = true;
            Long l3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            long jR = 0;
            long jR2 = 0;
            int i3 = 0;
            Set set2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ3 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        jR = zk5VarB.r(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        jR2 = zk5VarB.r(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        iN = zk5VarB.n(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        set2 = (Set) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), set2);
                        i3 |= 128;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            set = set2;
            i = i3;
            l = l3;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            j = jR;
            j2 = jR2;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new xwm(i, str, l, str2, str3, j, j2, i2, set);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xwm xwmVar = (xwm) obj;
        xwmVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xwm.i;
        String str = xwmVar.a;
        Set set = xwmVar.h;
        int i = xwmVar.g;
        long j = xwmVar.f;
        long j2 = xwmVar.e;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.q(emvVar, 1, ojj.a, xwmVar.b);
        bl5VarB.p(emvVar, 2, xwmVar.c);
        bl5VarB.p(emvVar, 3, xwmVar.d);
        if (bl5VarB.e(emvVar) || j2 != 0) {
            bl5VarB.g(emvVar, 4, j2);
        }
        if (bl5VarB.e(emvVar) || j != 102400) {
            bl5VarB.g(emvVar, 5, j);
        }
        if (bl5VarB.e(emvVar) || i != 5) {
            bl5VarB.B(6, i, emvVar);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(set, jaa.b)) {
            bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), set);
        }
        bl5VarB.a(emvVar);
    }
}
