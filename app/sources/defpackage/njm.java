package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class njm implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ njm(npm npmVar, jom jomVar, p90 p90Var, boolean z, kpl kplVar, lwl lwlVar, t6m t6mVar, Function1 function1, Function1 function2) {
        this.f = npmVar;
        this.g = jomVar;
        this.h = p90Var;
        this.c = z;
        this.i = kplVar;
        this.j = lwlVar;
        this.k = t6mVar;
        this.d = function1;
        this.e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.e;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.f;
        switch (b) {
            case 0:
                npm npmVar = (npm) obj9;
                jom jomVar = (jom) obj8;
                p90 p90Var = (p90) obj7;
                kpl kplVar = (kpl) obj6;
                lwl lwlVar = (lwl) obj5;
                t6m t6mVar = (t6m) obj4;
                Function1 function1 = (Function1) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    bgm.a(npmVar, jomVar, p90Var, this.c, kplVar, lwlVar, false, t6mVar, this.d, function1, wceVar, 1572864);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                isi.t((foq) obj9, this.c, (Function0) obj8, (o7l) obj7, this.d, (Function1) obj3, (Function1) obj6, (Function2) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((a0t) obj9).g((apy) obj8, (kl4) obj7, (o7l) obj6, this.c, (x8g) obj5, (e9g) obj4, (vmd) obj3, this.d, (rk5) obj, p45.i0(100663345));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ njm(foq foqVar, boolean z, Function0 function0, o7l o7lVar, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, int i) {
        this.f = foqVar;
        this.c = z;
        this.g = function0;
        this.h = o7lVar;
        this.d = function1;
        this.e = function2;
        this.i = function3;
        this.j = function4;
        this.k = function5;
    }

    public /* synthetic */ njm(a0t a0tVar, apy apyVar, kl4 kl4Var, o7l o7lVar, boolean z, x8g x8gVar, e9g e9gVar, vmd vmdVar, Function1 function1, int i) {
        this.f = a0tVar;
        this.g = apyVar;
        this.h = kl4Var;
        this.i = o7lVar;
        this.c = z;
        this.j = x8gVar;
        this.k = e9gVar;
        this.e = vmdVar;
        this.d = function1;
    }
}
