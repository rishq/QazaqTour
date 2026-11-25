package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rjm implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ int e;

    public /* synthetic */ rjm(int i, boolean z, Function0 function0) {
        this.e = i;
        this.c = z;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        boolean z = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9.r.E(new bpy(i), new bpy(i), this.d, phw.x(l7l.b, 3), null, !z, false, null, null, 0, 0, wceVar, 3072, 4048);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).intValue();
                fti.d(z, this.d, (rk5) obj, p45.i0(1 | i));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rjm(boolean z, Function0 function0, int i) {
        this.c = z;
        this.d = function0;
        this.e = i;
    }
}
