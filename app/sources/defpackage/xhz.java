package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xhz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ float d;
    public final /* synthetic */ va4 e;
    public final /* synthetic */ Function2 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ short j;
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xhz(Object obj, o7l o7lVar, float f, va4 va4Var, Function2 function2, Function0 function0, Function0 function1, Function0 function3, int i, int i2, byte b) {
        this.b = b;
        this.l = obj;
        this.c = o7lVar;
        this.d = f;
        this.e = va4Var;
        this.f = function2;
        this.g = function0;
        this.h = function1;
        this.i = function3;
        this.j = i;
        this.k = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.j;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                waj.a((eg) obj3, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0, this.k);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                waj.f((dsj) obj3, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI1, this.k);
                break;
        }
        return Unit.a;
    }
}
