package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tl9 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ int f;

    public /* synthetic */ tl9(Function1 function1, boolean z, Function0 function0, int i) {
        this.d = function1;
        this.c = z;
        this.e = function0;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                u84.j(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
            default:
                q2j.j(p45.i0(this.f | 1), rk5Var, this.e, this.d, this.c);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tl9(boolean z, Function1 function1, Function0 function0, int i) {
        this.c = z;
        this.d = function1;
        this.e = function0;
        this.f = i;
    }
}
