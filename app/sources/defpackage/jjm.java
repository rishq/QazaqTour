package defpackage;

import android.content.Context;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jjm implements Function2 {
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
    public final /* synthetic */ b4e l;

    public /* synthetic */ jjm(npm npmVar, jom jomVar, p90 p90Var, boolean z, kpl kplVar, lwl lwlVar, t1m t1mVar, t6m t6mVar, Function1 function1, Function1 function2) {
        this.e = npmVar;
        this.f = jomVar;
        this.g = p90Var;
        this.c = z;
        this.h = kplVar;
        this.i = lwlVar;
        this.j = t1mVar;
        this.k = t6mVar;
        this.d = function1;
        this.l = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        b4e b4eVar = this.l;
        Object obj8 = this.f;
        Object obj9 = this.e;
        switch (b) {
            case 0:
                npm npmVar = (npm) obj9;
                jom jomVar = (jom) obj8;
                p90 p90Var = (p90) obj7;
                kpl kplVar = (kpl) obj6;
                lwl lwlVar = (lwl) obj5;
                t1m t1mVar = (t1m) obj4;
                t6m t6mVar = (t6m) obj3;
                Function1 function1 = (Function1) b4eVar;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bgm.a(npmVar, jomVar, p90Var, this.c, kplVar, lwlVar, t1mVar == t1m.Paused, t6mVar, this.d, function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                j61.x((wpn) obj9, (LogbookEntryPoint) obj8, this.c, (y3e) obj7, this.d, (y3e) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (Function0) b4eVar, (rk5) obj, p45.i0(9));
                break;
            default:
                ((Integer) obj2).getClass();
                fz10.g((c220) obj9, (Context) obj8, this.d, (Function1) b4eVar, (Function1) obj7, (Function1) obj6, (Function1) obj5, this.c, (b120) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jjm(wpn wpnVar, LogbookEntryPoint logbookEntryPoint, boolean z, y3e y3eVar, Function1 function1, y3e y3eVar2, Function0 function0, Function0 function2, Function0 function3, Function0 function4, int i) {
        this.e = wpnVar;
        this.f = logbookEntryPoint;
        this.c = z;
        this.g = y3eVar;
        this.d = function1;
        this.h = y3eVar2;
        this.i = function0;
        this.j = function2;
        this.k = function3;
        this.l = function4;
    }

    public /* synthetic */ jjm(c220 c220Var, Context context, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, boolean z, b120 b120Var, Function1 function6, int i) {
        this.e = c220Var;
        this.f = context;
        this.d = function1;
        this.l = function2;
        this.g = function3;
        this.h = function4;
        this.i = function5;
        this.c = z;
        this.j = b120Var;
        this.k = function6;
    }
}
