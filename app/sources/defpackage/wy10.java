package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wy10 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ gz10 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ o7l f;

    public /* synthetic */ wy10(gz10 gz10Var, int i, Function0 function0, o7l o7lVar, int i2) {
        this.c = gz10Var;
        this.d = i;
        this.e = function0;
        this.f = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.d | 1);
                fz10.q(this.c, this.e, this.f, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(385);
                fz10.n(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wy10(gz10 gz10Var, Function0 function0, o7l o7lVar, int i) {
        this.c = gz10Var;
        this.e = function0;
        this.f = o7lVar;
        this.d = i;
    }
}
