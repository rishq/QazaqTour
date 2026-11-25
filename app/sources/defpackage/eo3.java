package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eo3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ eo3(tfg tfgVar, cso csoVar, float f, float f2, o7l o7lVar, int i) {
        this.b = (byte) 0;
        py8 py8Var = py8.d;
        this.c = tfgVar;
        this.g = csoVar;
        this.d = f;
        this.e = f2;
        this.h = o7lVar;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                py8 py8Var = py8.d;
                ((Integer) obj2).getClass();
                ta20.s((tfg) obj5, (cso) obj4, this.d, this.e, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((nk6) obj4).c((tfg) obj5, this.d, this.e, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((nk6) obj5).g((bk6) obj4, this.d, this.e, (Function0) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                float f = this.d;
                float f2 = this.e;
                iyi.a(f, (m8g) obj5, f2, (ufx) obj4, (o7l) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                float f3 = this.d;
                float f4 = this.e;
                szi.t((tfg) obj5, (Function1) obj4, f3, f4, (o7l) obj3, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ eo3(nk6 nk6Var, tfg tfgVar, float f, float f2, Function1 function1, int i) {
        this.b = (byte) 1;
        this.g = nk6Var;
        this.c = tfgVar;
        this.d = f;
        this.e = f2;
        this.h = function1;
        this.f = i;
    }

    public /* synthetic */ eo3(float f, m8g m8gVar, float f2, ufx ufxVar, o7l o7lVar, int i) {
        this.b = (byte) 3;
        this.d = f;
        this.c = m8gVar;
        this.e = f2;
        this.g = ufxVar;
        this.h = o7lVar;
        this.f = i;
    }

    public /* synthetic */ eo3(Object obj, Object obj2, float f, float f2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.g = obj2;
        this.d = f;
        this.e = f2;
        this.h = obj3;
        this.f = i;
    }
}
