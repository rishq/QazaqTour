package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e51 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e51(boolean z, o7l o7lVar, int i) {
        this.b = (byte) 2;
        this.d = z;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                int iI0 = p45.i0(1);
                boolean z = this.d;
                g51.b(iI0, z ? 1 : 0, rk5Var, this.c);
                break;
            case 1:
                int iI1 = p45.i0(1);
                boolean z2 = this.d;
                cb60.d(iI1, z2 ? 1 : 0, rk5Var, this.c);
                break;
            case 2:
                e250.l(p45.i0(1), rk5Var, this.c, this.d);
                break;
            case 3:
                int iI2 = p45.i0(1);
                boolean z3 = this.d;
                doj.v(iI2, z3 ? 1 : 0, rk5Var, this.c);
                break;
            case 4:
                int iI3 = p45.i0(1);
                boolean z4 = this.d;
                s9j.a(iI3, z4 ? 1 : 0, rk5Var, this.c);
                break;
            case 5:
                int iI4 = p45.i0(1);
                boolean z5 = this.d;
                gfj.o(iI4, z5 ? 1 : 0, rk5Var, this.c);
                break;
            case 6:
                int iI5 = p45.i0(1);
                boolean z6 = this.d;
                s9j.o(iI5, z6 ? 1 : 0, rk5Var, this.c);
                break;
            case 7:
                int iI6 = p45.i0(1);
                boolean z7 = this.d;
                chj.x(iI6, z7 ? 1 : 0, rk5Var, this.c);
                break;
            case 8:
                int iI7 = p45.i0(1);
                boolean z8 = this.d;
                s2j.d(iI7, z8 ? 1 : 0, rk5Var, this.c);
                break;
            default:
                int iI8 = p45.i0(1);
                boolean z9 = this.d;
                f6j.A(iI8, z9 ? 1 : 0, rk5Var, this.c);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e51(byte b, int i, int i2, o7l o7lVar) {
        this.b = b;
        this.c = o7lVar;
        this.d = i2;
    }
}
