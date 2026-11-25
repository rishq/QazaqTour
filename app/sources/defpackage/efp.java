package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class efp implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ float c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ efp(float f, Function1 function1, Function1 function2, Function0 function0, String str, o7l o7lVar, int i) {
        this.c = f;
        this.f = function1;
        this.i = function2;
        this.h = function0;
        this.g = str;
        this.d = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.g;
        Object obj4 = this.h;
        Object obj5 = this.i;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((gsv) obj6).l((String) obj3, this.c, (Function0) obj4, (gh5) obj5, this.d, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((a0t) obj6).N((ufx) obj3, (ufx) obj4, this.c, (m8g) obj5, this.d, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                aij.e(this.c, (Function1) obj6, (Function1) obj5, (Function0) obj4, (String) obj3, this.d, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ efp(a0t a0tVar, ufx ufxVar, ufx ufxVar2, float f, m8g m8gVar, o7l o7lVar, int i) {
        this.f = a0tVar;
        this.g = ufxVar;
        this.h = ufxVar2;
        this.c = f;
        this.i = m8gVar;
        this.d = o7lVar;
        this.e = i;
    }

    public /* synthetic */ efp(gsv gsvVar, String str, float f, Function0 function0, gh5 gh5Var, o7l o7lVar, int i) {
        this.f = gsvVar;
        this.g = str;
        this.c = f;
        this.h = function0;
        this.i = gh5Var;
        this.d = o7lVar;
        this.e = i;
    }
}
