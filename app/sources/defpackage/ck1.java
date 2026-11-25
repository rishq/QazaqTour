package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ float f;
    public final /* synthetic */ gh5 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ck1(long j, long j2, float f, aso asoVar, g430 g430Var, o7l o7lVar, gh5 gh5Var, int i) {
        this.d = j;
        this.e = j2;
        this.f = f;
        this.i = asoVar;
        this.j = g430Var;
        this.c = o7lVar;
        this.g = gh5Var;
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.h;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                fk1.a(this.d, this.e, this.f, (aso) obj4, (g430) obj3, this.c, this.g, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                u2j.s(this.c, (Function2) obj4, (rwv) obj3, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ck1(o7l o7lVar, Function2 function2, rwv rwvVar, long j, long j2, float f, gh5 gh5Var, int i) {
        this.c = o7lVar;
        this.i = function2;
        this.j = rwvVar;
        this.d = j;
        this.e = j2;
        this.f = f;
        this.g = gh5Var;
        this.h = i;
    }
}
