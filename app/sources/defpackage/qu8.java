package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qu8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ su8 c;

    public /* synthetic */ qu8(su8 su8Var, byte b) {
        this.b = b;
        this.c = su8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        su8 su8Var = this.c;
        switch (b) {
            case 0:
                gut gutVar = (gut) yg8.u(su8Var, kut.a);
                r81 r81Var = su8Var.v;
                if (gutVar == null) {
                    if (r81Var != null) {
                        su8Var.d1(r81Var);
                    }
                    su8Var.v = null;
                } else if (r81Var == null) {
                    ru8 ru8Var = new ru8(su8Var, (byte) 0);
                    qu8 qu8Var = new qu8(su8Var, (byte) 1);
                    lgl lglVar = su8Var.r;
                    boolean z = su8Var.s;
                    float f = su8Var.t;
                    j210 j210Var = jut.a;
                    r81 r81Var2 = new r81(lglVar, z, f, ru8Var, qu8Var);
                    su8Var.c1(r81Var2);
                    su8Var.v = r81Var2;
                }
                return Unit.a;
            default:
                long j = ((vz4) yg8.u(su8Var, wa6.a)).a;
                if (((t05) yg8.u(su8Var, u05.a)).g()) {
                    return ((double) uq50.R(j)) > 0.5d ? kut.d : kut.e;
                }
                return kut.f;
        }
    }
}
