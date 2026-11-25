package defpackage;

import io.ktor.client.plugins.observer.ResponseObserverConfig;
import io.ktor.client.plugins.observer.ResponseObserverKt;
import io.ktor.server.http.content.StaticContentKt;
import io.ktor.server.routing.RegexRoutingKt;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.RoutingBuilderKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mq9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;

    public /* synthetic */ mq9(Function2 function2, byte b) {
        this.b = b;
        this.c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                ssq ssqVar = (ssq) obj;
                function2.invoke(ssqVar, new z1o(a930.N(ssqVar, false)));
                ssqVar.a();
                return Unit.a;
            case 1:
                Pair pair = (Pair) obj;
                function2.invoke(pair.b, pair.c);
                return Unit.a;
            case 2:
                ztq ztqVar = (ztq) obj;
                ztqVar.getClass();
                if (ztqVar instanceof xtq) {
                    xtq xtqVar = (xtq) ztqVar;
                    function2.invoke(xtqVar.a, Integer.valueOf(xtqVar.b));
                } else if (!(ztqVar instanceof ytq)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 3:
                return RegexRoutingKt.options$lambda$6(function2, (Route) obj);
            case 4:
                return RegexRoutingKt.post$lambda$1(function2, (Route) obj);
            case 5:
                return RegexRoutingKt.put$lambda$3(function2, (Route) obj);
            case 6:
                return RegexRoutingKt.head$lambda$2(function2, (Route) obj);
            case 7:
                return RegexRoutingKt.get$lambda$0(function2, (Route) obj);
            case 8:
                return RegexRoutingKt.delete$lambda$5(function2, (Route) obj);
            case 9:
                return RegexRoutingKt.patch$lambda$4(function2, (Route) obj);
            case 10:
                return ResponseObserverKt.ResponseObserver$lambda$1(function2, (ResponseObserverConfig) obj);
            case 11:
                return RoutingBuilderKt.post$lambda$3(function2, (Route) obj);
            case 12:
                return RoutingBuilderKt.patch$lambda$8(function2, (Route) obj);
            case 13:
                return RoutingBuilderKt.put$lambda$7(function2, (Route) obj);
            case 14:
                return RoutingBuilderKt.get$lambda$0(function2, (Route) obj);
            case 15:
                return RoutingBuilderKt.delete$lambda$10(function2, (Route) obj);
            case 16:
                return RoutingBuilderKt.options$lambda$12(function2, (Route) obj);
            case 17:
                return RoutingBuilderKt.options$lambda$13(function2, (Route) obj);
            case 18:
                return RoutingBuilderKt.head$lambda$4(function2, (Route) obj);
            case 19:
                return RoutingBuilderKt.head$lambda$5(function2, (Route) obj);
            case 20:
                return RoutingBuilderKt.get$lambda$1(function2, (Route) obj);
            case 21:
                return RoutingBuilderKt.put$lambda$6(function2, (Route) obj);
            case 22:
                return RoutingBuilderKt.patch$lambda$9(function2, (Route) obj);
            case 23:
                return RoutingBuilderKt.delete$lambda$11(function2, (Route) obj);
            case 24:
                return RoutingBuilderKt.post$lambda$2(function2, (Route) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return StaticContentKt.staticContentRoute$lambda$8$lambda$7$lambda$6$lambda$5(function2, (Route) obj);
            default:
                se1 se1Var = (se1) obj;
                function2.invoke(((nqw) se1Var.e).getValue(), szr.e.b.invoke(se1Var.f));
                return Unit.a;
        }
    }
}
