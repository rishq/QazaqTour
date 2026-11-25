package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class apk implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ int f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ b4e j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ apk(o7l o7lVar, ufx ufxVar, float f, float f2, y3e y3eVar, gh5 gh5Var, int i, int i2) {
        this.e = o7lVar;
        this.h = ufxVar;
        this.c = f;
        this.d = f2;
        this.i = y3eVar;
        this.j = gh5Var;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        b4e b4eVar = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                cpk.b(this.e, (ufx) obj4, this.c, this.d, (y3e) obj3, (gh5) b4eVar, (rk5) obj, iI0, this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                syi.o((apy) obj4, this.c, (or4) obj3, this.d, (Function1) b4eVar, this.e, (rk5) obj, iI1, this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ apk(apy apyVar, float f, or4 or4Var, float f2, Function1 function1, o7l o7lVar, int i, int i2) {
        this.h = apyVar;
        this.c = f;
        this.i = or4Var;
        this.d = f2;
        this.j = function1;
        this.e = o7lVar;
        this.f = i;
        this.g = i2;
    }
}
