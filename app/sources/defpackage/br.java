package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class br implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ br(Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = function1;
        this.d = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                v5g.r(p45.i0(1), rk5Var, this.d, this.c);
                break;
            case 1:
                sk6.b(p45.i0(7), rk5Var, this.d, this.c);
                break;
            case 2:
                c5q.n(p45.i0(7), rk5Var, this.d, this.c);
                break;
            case 3:
                f6j.q(p45.i0(1), rk5Var, this.d, this.c);
                break;
            default:
                cv00.b(p45.i0(1), rk5Var, this.d, this.c);
                break;
        }
        return Unit.a;
    }
}
