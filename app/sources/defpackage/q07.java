package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q07 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;

    public /* synthetic */ q07(List list, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = list;
        this.d = function1;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Function1 function1 = this.d;
        List list = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                iym.h(list, function1, rk5Var, p45.i0(i | 1));
                break;
            default:
                num.getClass();
                zti.h(list, function1, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
