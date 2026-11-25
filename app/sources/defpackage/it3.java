package defpackage;

import com.mapbox.maps.MapboxLogger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class it3 extends unh implements Function1 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it3(xi4 xi4Var, dvh dvhVar, jt3 jt3Var, huh huhVar, j39 j39Var, huh huhVar2) {
        super(1);
        this.i = xi4Var;
        this.j = dvhVar;
        this.k = jt3Var;
        this.l = huhVar;
        this.n = j39Var;
        this.m = huhVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        rt60 rt60VarB0;
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.i;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        Object obj7 = this.j;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                huh huhVar = (huh) obj4;
                j39 j39Var = (j39) obj2;
                rt60 rt60VarB1 = yr9Var.B0();
                rt60VarB1.I((jt3) obj6);
                rt60VarB1.J((huh) obj5);
                try {
                    ((xi4) obj3).invoke((dvh) obj7);
                    return Unit.a;
                } finally {
                    rt60VarB0 = yr9Var.B0();
                    rt60VarB0.I(j39Var);
                    rt60VarB0.J(huhVar);
                }
            default:
                wb2 wb2Var = (wb2) obj;
                npj npjVar = (npj) obj7;
                wb2Var.getClass();
                ((uhl) obj6).setValue(Boolean.FALSE);
                String str = wb2Var.b;
                if (Intrinsics.f(str, "https://www.mapbox.com/telemetry/")) {
                    ((uhl) obj5).setValue(Boolean.TRUE);
                } else if (Intrinsics.f(str, "geofencing_url_marker")) {
                    ((uhl) obj4).setValue(Boolean.TRUE);
                } else if (str.length() <= 0) {
                    MapboxLogger.logE("MapboxAttributionScope", "Attribution url for " + wb2Var.a + " is empty");
                } else if (c5q.B(wb2Var)) {
                    ln1.f0((to6) obj3, null, null, new lki(obj2, (Object) npjVar, (Continuation) null, (byte) 18), 3);
                } else {
                    npjVar.h(str);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it3(to6 to6Var, npj npjVar, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, hpj hpjVar) {
        super(1);
        this.i = to6Var;
        this.j = npjVar;
        this.k = uhlVar;
        this.l = uhlVar2;
        this.m = uhlVar3;
        this.n = hpjVar;
    }
}
