package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mr7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ short d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mr7(egc egcVar, jk8 jk8Var, tnt tntVar, o7l o7lVar, hrx hrxVar, int i) {
        this.b = (byte) 1;
        this.e = egcVar;
        this.f = jk8Var;
        this.g = tntVar;
        this.c = o7lVar;
        this.h = hrxVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.d;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oy2.k((nr7) obj6, (e1i) obj5, (t77) obj4, (Function1) obj3, this.c, (rk5) obj, p45.i0(s | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                o7l o7lVar = this.c;
                ((egc) obj6).M((jk8) obj5, (tnt) obj4, o7lVar, (hrx) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                t2j.K((jhy) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, this.c, (rk5) obj, p45.i0(s | 1));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mr7(Object obj, Object obj2, Object obj3, Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = function1;
        this.c = o7lVar;
        this.d = i;
    }
}
