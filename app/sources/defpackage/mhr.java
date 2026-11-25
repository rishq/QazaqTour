package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mhr implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ byte c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ b4e h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mhr(cso csoVar, o7l o7lVar, int i, zyu zyuVar, gh5 gh5Var, int i2, int i3) {
        this.e = csoVar;
        this.f = o7lVar;
        this.c = i;
        this.g = zyuVar;
        this.h = gh5Var;
        this.d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        b4e b4eVar = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(196663);
                a3j.m((cso) obj5, (o7l) obj4, this.c, (zyu) obj3, (gh5) b4eVar, (rk5) obj, iI0, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                bti.u((blv) obj5, (Function0) obj4, (Function0) obj3, (Function1) b4eVar, (rk5) obj, p45.i0(this.c | 1), this.d);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mhr(blv blvVar, Function0 function0, Function0 function1, Function1 function2, int i, int i2) {
        this.e = blvVar;
        this.f = function0;
        this.g = function1;
        this.h = function2;
        this.c = i;
        this.d = i2;
    }
}
