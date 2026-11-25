package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class inb implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ inb(m1i m1iVar, xot xotVar, boolean z, boolean z2, tfg tfgVar, Function1 function1, Function0 function0, Function0 function2, Function1 function3, o7l o7lVar, e1i e1iVar, boolean z3, ket ketVar, int i, int i2) {
        this.l = m1iVar;
        this.m = xotVar;
        this.c = z;
        this.d = z2;
        this.n = tfgVar;
        this.e = function1;
        this.f = function0;
        this.g = function2;
        this.h = function3;
        this.i = o7lVar;
        this.o = e1iVar;
        this.j = z3;
        this.p = ketVar;
        this.k = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(7);
                al6.K((z2v) obj7, (String) obj6, this.c, this.k, this.e, this.f, this.g, (Function0) obj5, (Function0) obj4, this.h, (Function0) obj3, this.d, this.i, this.j, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(9);
                int iI2 = p45.i0(this.k);
                zti.v((m1i) obj7, (xot) obj6, this.c, this.d, (tfg) obj5, this.e, this.f, this.g, this.h, this.i, (e1i) obj4, this.j, (ket) obj3, (rk5) obj, iI1, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ inb(z2v z2vVar, String str, boolean z, int i, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, boolean z2, o7l o7lVar, boolean z3, int i2) {
        this.l = z2vVar;
        this.m = str;
        this.c = z;
        this.k = i;
        this.e = function1;
        this.f = function0;
        this.g = function2;
        this.n = function3;
        this.o = function4;
        this.h = function5;
        this.p = function6;
        this.d = z2;
        this.i = o7lVar;
        this.j = z3;
    }
}
