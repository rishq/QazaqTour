package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hrn implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;

    public /* synthetic */ hrn(int i, Function0 function0, Function1 function1, int i2) {
        this.e = i;
        this.c = function0;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                num.getClass();
                zfj.a(this.e, this.c, this.d, rk5Var, p45.i0(1));
                break;
            default:
                num.intValue();
                egj.h(p45.i0(this.e | 1), rk5Var, this.c, this.d);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hrn(Function0 function0, Function1 function1, int i) {
        this.c = function0;
        this.d = function1;
        this.e = i;
    }
}
