package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ahy implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ ogy c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ o7l f;

    public /* synthetic */ ahy(ogy ogyVar, Function0 function0, Function1 function1, o7l o7lVar) {
        this.c = ogyVar;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                r2j.t(this.c, this.d, this.e, this.f, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    r2j.t(this.c, this.d, this.e, ut3.H0(this.f, y29.G, 0.0f, 2), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ahy(ogy ogyVar, Function0 function0, Function1 function1, o7l o7lVar, int i) {
        this.c = ogyVar;
        this.d = function0;
        this.e = function1;
        this.f = o7lVar;
    }
}
