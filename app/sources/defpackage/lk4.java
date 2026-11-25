package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lk4 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ lk4(or20 or20Var, boolean z, Function0 function0, Function0 function1, Function0 function2, boolean z2, int i) {
        this.f = or20Var;
        this.c = z;
        this.g = function0;
        this.h = function1;
        this.i = function2;
        this.d = z2;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                u84.d(this.c, (Function1) this.f, (o7l) this.g, this.d, (lgl) this.h, (ss4) this.i, (rk5) obj, p45.i0(this.e | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                qri.A((or20) this.f, this.c, (Function0) this.g, (Function0) this.h, (Function0) this.i, this.d, (rk5) obj, p45.i0(this.e | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lk4(boolean z, Function1 function1, o7l o7lVar, boolean z2, lgl lglVar, ss4 ss4Var, int i) {
        this.c = z;
        this.f = function1;
        this.g = o7lVar;
        this.d = z2;
        this.h = lglVar;
        this.i = ss4Var;
        this.e = i;
    }
}
