package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rk implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nev c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ rk(nev nevVar, Function1 function1, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = nevVar;
        this.d = function1;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cm60.a(this.c, this.d, this.e, rk5Var, p45.i0(1));
                break;
            default:
                cm60.f(this.c, this.d, this.e, rk5Var, p45.i0(385));
                break;
        }
        return Unit.a;
    }
}
