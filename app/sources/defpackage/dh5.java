package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dh5(jzh jzhVar, Object obj, int i, Object obj2, int i2) {
        this.b = (byte) 2;
        this.d = jzhVar;
        this.e = obj;
        this.c = i;
        this.f = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((gh5) obj5).c(obj4, obj3, (rk5) obj, p45.i0(i) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((vlf) obj5).F((tfg) obj4, (Function0) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                eo1.g((jzh) obj5, this.e, this.c, this.f, (rk5) obj, iI0);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((q1i) obj3).b(obj4, (gh5) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((fju) obj3).b(obj4, (gh5) obj5, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ln1.b((how) obj5, (o7l) obj4, (y3e) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dh5(eju ejuVar, Object obj, gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.f = ejuVar;
        this.e = obj;
        this.d = gh5Var;
        this.c = i;
    }

    public /* synthetic */ dh5(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = i;
    }
}
