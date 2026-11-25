package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v5v implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y3v c;

    public /* synthetic */ v5v(y3v y3vVar) {
        this.b = (byte) 0;
        this.c = y3vVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        y3v y3vVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    vlf.u.t(dpy.h(y3vVar.b()), uiy.Size200, phw.e(l7l.b, 1.0f), false, null, null, null, null, null, null, 2, 2, null, 0, wceVar, 432, 432, 26616);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                x5v.e(y3vVar, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                x5v.d(y3vVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v5v(y3v y3vVar, int i, byte b) {
        this.b = b;
        this.c = y3vVar;
    }
}
