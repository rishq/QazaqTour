package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z5a implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a6a c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;

    public /* synthetic */ z5a(a6a a6aVar, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = a6aVar;
        this.d = function1;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Function1 function1 = this.d;
        a6a a6aVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                a6aVar.b(function1, rk5Var, p45.i0(i | 1));
                break;
            default:
                a6aVar.c(function1, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
