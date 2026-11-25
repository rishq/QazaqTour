package defpackage;

import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kv00 implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ dv00 c;
    public final /* synthetic */ Set d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ Set f;
    public final /* synthetic */ vt00 g;
    public final /* synthetic */ qt00 h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;

    public /* synthetic */ kv00(dv00 dv00Var, Set set, Map map, Set set2, vt00 vt00Var, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3, boolean z, Function0 function0, Function0 function4) {
        this.c = dv00Var;
        this.d = set;
        this.e = map;
        this.f = set2;
        this.g = vt00Var;
        this.h = qt00Var;
        this.i = function1;
        this.j = function2;
        this.k = function3;
        this.l = z;
        this.m = function0;
        this.n = function4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                xr.a(xrVar, eg4.k, 43);
                dv00 dv00Var = this.c;
                xr.c(xrVar, null, new gh5(true, 686848418, new zbv(dv00Var, this.l, this.m, this.n)), 15);
                xr.b(xrVar, new n9v(3, 0.0f), new gh5(true, -1731266632, new rq((Object) dv00Var, (Object) this.d, (Object) this.e, (Object) this.f, (Object) this.g, (Object) this.h, (Object) this.i, (Object) this.j, (Object) this.k, (byte) 11)), 2);
                break;
            default:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                dv00 dv00Var2 = this.c;
                m0i.e(m0iVar, null, null, new gh5(true, -867687020, new ml((Object) dv00Var2, this.l, this.m, this.n, (byte) 12)), 3);
                dv00Var2.getClass();
                Set set = this.d;
                set.getClass();
                Map map = this.e;
                map.getClass();
                Set set2 = this.f;
                set2.getClass();
                vt00 vt00Var = this.g;
                vt00Var.getClass();
                qt00 qt00Var = this.h;
                qt00Var.getClass();
                Function1 function1 = this.i;
                function1.getClass();
                Function1 function2 = this.j;
                function2.getClass();
                Function1 function3 = this.k;
                function3.getClass();
                tfg tfgVar = dv00Var2.d;
                m0iVar.f(tfgVar.b.size(), new gmu(new xhw((byte) 26), tfgVar, (byte) 10), new dlp(tfgVar, (byte) 18), new gh5(true, 2039820996, new nv00(tfgVar, vt00Var, set, map, set2, qt00Var, function1, function2, function3)));
                if (!dv00Var2.e.b.isEmpty()) {
                    m0i.e(m0iVar, null, null, new gh5(true, -1442943295, new x4u(dv00Var2, (byte) 21)), 3);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kv00(dv00 dv00Var, boolean z, Function0 function0, Function0 function1, Set set, Map map, Set set2, vt00 vt00Var, qt00 qt00Var, Function1 function2, Function1 function3, Function1 function4) {
        this.c = dv00Var;
        this.l = z;
        this.m = function0;
        this.n = function1;
        this.d = set;
        this.e = map;
        this.f = set2;
        this.g = vt00Var;
        this.h = qt00Var;
        this.i = function2;
        this.j = function3;
        this.k = function4;
    }
}
