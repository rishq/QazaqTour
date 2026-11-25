package defpackage;

import androidx.compose.foundation.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e54 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e54(byte b, int i, boolean z) {
        this.b = b;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (z) {
                    wceVar.F0(1711647987);
                    mx8 mx8Var = zfx.a;
                    long jD = iz8.d.d(wceVar);
                    owt owtVar = pwt.a;
                    o7l o7lVarI = hzg.i(yg8.n(l7l.b, jD, owtVar), owtVar);
                    zfx.b.getClass();
                    rj3.a(e78.w(phw.n(o7lVarI, y29.D)), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1712100618);
                    wceVar.w(false);
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                p510.E(z, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                o7l o7lVar = (o7l) obj;
                Function0 function0 = (Function0) obj2;
                o7lVar.getClass();
                function0.getClass();
                return b.c(o7lVar, this.c, null, null, function0, 14);
            case 3:
                ((Integer) obj2).getClass();
                doj.m(z, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                egj.o(z, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                egj.o(z, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                waj.b(z, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ e54(boolean z, byte b) {
        this.b = b;
        this.c = z;
    }
}
