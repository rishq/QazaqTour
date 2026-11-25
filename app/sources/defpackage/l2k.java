package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l2k implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ l2k(h4k h4kVar, a2k a2kVar, boolean z, boolean z2, i1r i1rVar, Function0 function0, Function0 function1, o7l o7lVar, u1o u1oVar, Function1 function2, int i) {
        this.g = h4kVar;
        this.h = a2kVar;
        this.c = z;
        this.d = z2;
        this.i = i1rVar;
        this.j = function0;
        this.k = function1;
        this.l = o7lVar;
        this.m = u1oVar;
        this.e = function2;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                h4k h4kVar = (h4k) this.g;
                a2k a2kVar = (a2k) this.h;
                i1r i1rVar = (i1r) this.i;
                Function0 function0 = (Function0) this.j;
                Function0 function1 = (Function0) this.k;
                o7l o7lVar = (o7l) this.l;
                u1o u1oVar = (u1o) this.m;
                ((Integer) obj2).getClass();
                e9j.h(p45.i0(this.f | 1), (rk5) obj, a2kVar, h4kVar, o7lVar, u1oVar, i1rVar, function0, function1, this.e, this.c, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                bgm.a((npm) this.g, (jom) this.h, (p90) this.i, this.c, (kpl) this.j, (lwl) this.k, this.d, (t6m) this.l, this.e, (Function1) this.m, (rk5) obj, p45.i0(this.f | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ l2k(npm npmVar, jom jomVar, p90 p90Var, boolean z, kpl kplVar, lwl lwlVar, boolean z2, t6m t6mVar, Function1 function1, Function1 function2, int i) {
        this.g = npmVar;
        this.h = jomVar;
        this.i = p90Var;
        this.c = z;
        this.j = kplVar;
        this.k = lwlVar;
        this.d = z2;
        this.l = t6mVar;
        this.e = function1;
        this.m = function2;
        this.f = i;
    }
}
