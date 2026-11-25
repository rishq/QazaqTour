package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wf(Object obj, Object obj2, boolean z, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = z;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.f;
        boolean z = this.c;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.s((ef) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((fb20) obj4).q(z, (gh5) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                nw4.n(z, (z2f) obj4, (Function0) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((ss4) obj4).h(iI0, (rk5) obj, (cpy) obj3, z);
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((fb20) obj4).x(z, (gh5) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 5:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                bti.x(iI1, rk5Var, (o7l) obj3, (String) obj4, z);
                break;
            case 6:
                ((Integer) obj2).getClass();
                s7j.e((xdq) obj4, z, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                s7j.m((wdq) obj4, (Function1) obj3, z, (rk5) obj, p45.i0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                s7j.n((ydq) obj4, (Function1) obj3, z, (rk5) obj, p45.i0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                isi.k((b0x) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                egj.a((n5u) obj4, z, (lf7) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ghj.q(z, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                u2j.n(z, (acb) obj4, (vi7) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                x5v.b((ek3) obj4, (y3v) obj3, z, (rk5) obj, p45.i0(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                ((jy9) obj4).G(iI2, (rk5) obj, (o7l) obj3, z);
                break;
            case 15:
                ((Integer) obj2).getClass();
                egj.e((Function0) obj4, z, (y3e) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ga20.a(z, (fat) obj4, (lly) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                x2j.q((cqt) obj4, z, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wf(Object obj, boolean z, Object obj2, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.f = obj2;
        this.d = i;
    }

    public /* synthetic */ wf(boolean z, Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = z;
        this.e = obj;
        this.f = obj2;
        this.d = i;
    }
}
