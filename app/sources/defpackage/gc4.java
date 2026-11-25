package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gc4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gc4(ex4 ex4Var, float f, Function0 function0, int i) {
        this.b = (byte) 2;
        this.c = ex4Var;
        this.d = f;
        this.f = function0;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.c;
        float f = this.d;
        Object obj4 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sm30.g(f, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((chg) obj4).h(f, iI0, (rk5) obj, (o7l) obj3);
                break;
            case 2:
                ((Integer) obj2).intValue();
                p9q.b((ex4) obj3, f, (Function0) obj4, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                fti.n((ffp) obj4, (Function1) obj3, f, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                thj.j((irq) obj4, (ypq) obj3, f, (rk5) obj, p45.i0(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                q2j.q((eer) obj3, (Function0) obj4, f, (rk5) obj, p45.i0(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                egj.F((onx) obj4, (o7l) obj3, f, (rk5) obj, p45.i0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                f6j.l((w2w) obj4, f, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                e9j.u(f, (vbx) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                bti.F((lk00) obj4, f, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gc4(float f, Object obj, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = f;
        this.f = obj;
        this.c = o7lVar;
        this.e = i;
    }

    public /* synthetic */ gc4(eer eerVar, Function0 function0, float f, int i) {
        this.b = (byte) 5;
        this.c = eerVar;
        this.f = function0;
        this.d = f;
        this.e = i;
    }

    public /* synthetic */ gc4(Enum r1, float f, Function1 function1, int i, byte b) {
        this.b = b;
        this.f = r1;
        this.d = f;
        this.c = function1;
        this.e = i;
    }

    public /* synthetic */ gc4(Object obj, Object obj2, float f, int i, byte b) {
        this.b = b;
        this.f = obj;
        this.c = obj2;
        this.d = f;
        this.e = i;
    }
}
