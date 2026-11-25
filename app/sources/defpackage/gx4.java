package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gx4 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ c6x c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ gx4(c6x c6xVar, boolean z, Function0 function0, Function0 function1) {
        this.c = c6xVar;
        this.d = z;
        this.e = function0;
        this.f = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                mwr.c(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mwr.c(this.c, this.d, this.e, this.f, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gx4(c6x c6xVar, boolean z, Function0 function0, Function0 function1, int i) {
        this.c = c6xVar;
        this.d = z;
        this.e = function0;
        this.f = function1;
    }
}
