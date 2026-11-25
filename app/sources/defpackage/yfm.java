package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yfm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ p1a c;
    public final /* synthetic */ t6m d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ yfm(p1a p1aVar, t6m t6mVar, Function1 function1) {
        this.c = p1aVar;
        this.d = t6mVar;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.e;
        t6m t6mVar = this.d;
        p1a p1aVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                bgm.b(p1aVar, t6mVar, function1, rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bgm.b(p1aVar, t6mVar, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yfm(p1a p1aVar, t6m t6mVar, Function1 function1, int i) {
        this.c = p1aVar;
        this.d = t6mVar;
        this.e = function1;
    }
}
