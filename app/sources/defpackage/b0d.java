package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b0d implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ syc c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ o7l e;

    public /* synthetic */ b0d(syc sycVar, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = sycVar;
        this.d = function0;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.e;
        Function0 function0 = this.d;
        syc sycVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                psg.b(sycVar, function0, o7lVar, rk5Var, p45.i0(1));
                break;
            default:
                psg.q(sycVar, function0, o7lVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
