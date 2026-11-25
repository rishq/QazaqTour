package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k6f implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ i1r f;

    public /* synthetic */ k6f(Function0 function0, Function0 function1, boolean z, i1r i1rVar) {
        this.c = function0;
        this.d = function1;
        this.e = z;
        this.f = i1rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                uwm.l(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uwm.l(this.c, this.d, this.e, this.f, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ k6f(Function0 function0, Function0 function1, boolean z, i1r i1rVar, int i) {
        this.c = function0;
        this.d = function1;
        this.e = z;
        this.f = i1rVar;
    }
}
