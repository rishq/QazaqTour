package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ee8 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ee8(je8 je8Var, Function0 function0, float f, o7l o7lVar, int i) {
        this.f = je8Var;
        this.g = function0;
        this.c = f;
        this.d = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        b4e b4eVar = this.g;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mwr.h((je8) obj3, (Function0) b4eVar, this.c, this.d, (rk5) obj, p45.i0(this.e | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ((a0t) obj3).B(this.c, this.d, (Function1) b4eVar, (rk5) obj, iI0, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(24577);
                r2j.q((h0p) obj3, this.d, this.c, this.e, (gh5) b4eVar, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ee8(h0p h0pVar, o7l o7lVar, float f, int i, gh5 gh5Var, int i2) {
        this.f = h0pVar;
        this.d = o7lVar;
        this.c = f;
        this.e = i;
        this.g = gh5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ee8(a0t a0tVar, float f, o7l o7lVar, Function1 function1, int i, int i2) {
        this.f = a0tVar;
        this.c = f;
        this.d = o7lVar;
        this.g = function1;
        this.e = i2;
    }
}
