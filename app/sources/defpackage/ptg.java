package defpackage;

import android.app.Activity;
import ch.qos.logback.core.net.SyslogConstants;
import io.embrace.android.embracesdk.spans.ErrorCode;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ptg {
    public static final /* synthetic */ dgh[] g = {new lkr(ptg.class, RtspHeaders.Values.CLOCK, "getClock()Lio/embrace/android/embracesdk/internal/clock/Clock;", 0), new lkr(ptg.class, "uiLoadTraceEmitter", "getUiLoadTraceEmitter()Lio/embrace/android/embracesdk/internal/instrumentation/startup/activity/UiLoadDataListener;", 0), new lkr(ptg.class, "appStartupDataCollector", "getAppStartupDataCollector()Lio/embrace/android/embracesdk/internal/instrumentation/startup/AppStartupDataCollector;", 0), new lkr(ptg.class, "navigationTrackingService", "getNavigationTrackingService()Lio/embrace/android/embracesdk/internal/arch/navigation/NavigationTrackingService;", 0)};
    public final cal a;
    public final c9j b;
    public final i550 c;
    public final i550 d;
    public final i550 e;
    public final i550 f;

    public ptg(cal calVar, c9j c9jVar) {
        this.a = calVar;
        this.b = c9jVar;
        final byte b = 0;
        byte b2 = 27;
        this.c = new i550(new e6(c9jVar, b2), new Function0(this) { // from class: ntg
            public final /* synthetic */ ptg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                ptg ptgVar = this.c;
                switch (b3) {
                    case 0:
                        return ((blg) ptgVar.a.b).b;
                    case 1:
                        return (d910) ptgVar.a.d.p().e;
                    case 2:
                        return (ip1) ptgVar.a.d.p().d;
                    default:
                        return ((rua) ptgVar.a.d.h()).b;
                }
            }
        });
        final byte b3 = 1;
        this.d = new i550(new e6(c9jVar, b2), new Function0(this) { // from class: ntg
            public final /* synthetic */ ptg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ptg ptgVar = this.c;
                switch (b4) {
                    case 0:
                        return ((blg) ptgVar.a.b).b;
                    case 1:
                        return (d910) ptgVar.a.d.p().e;
                    case 2:
                        return (ip1) ptgVar.a.d.p().d;
                    default:
                        return ((rua) ptgVar.a.d.h()).b;
                }
            }
        });
        final byte b4 = 2;
        this.e = new i550(new e6(c9jVar, b2), new Function0(this) { // from class: ntg
            public final /* synthetic */ ptg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                ptg ptgVar = this.c;
                switch (b5) {
                    case 0:
                        return ((blg) ptgVar.a.b).b;
                    case 1:
                        return (d910) ptgVar.a.d.p().e;
                    case 2:
                        return (ip1) ptgVar.a.d.p().d;
                    default:
                        return ((rua) ptgVar.a.d.h()).b;
                }
            }
        });
        final byte b5 = 3;
        this.f = new i550(new e6(c9jVar, b2), new Function0(this) { // from class: ntg
            public final /* synthetic */ ptg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                ptg ptgVar = this.c;
                switch (b6) {
                    case 0:
                        return ((blg) ptgVar.a.b).b;
                    case 1:
                        return (d910) ptgVar.a.d.p().e;
                    case 2:
                        return (ip1) ptgVar.a.d.p().d;
                    default:
                        return ((rua) ptgVar.a.d.h()).b;
                }
            }
        });
    }

    public static hta k(ErrorCode errorCode) {
        int i = errorCode == null ? -1 : otg.a[errorCode.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return gta.c;
        }
        if (i == 2) {
            return gta.d;
        }
        if (i == 3) {
            return gta.e;
        }
        k530.a();
        return null;
    }

    public final void a(Activity activity) {
        if (this.b.j("activity_fully_loaded", true)) {
            dgh[] dghVarArr = g;
            d910 d910Var = (d910) this.d.getValue(this, dghVarArr[1]);
            if (d910Var != null) {
                int iHashCode = activity.hashCode();
                cr4 cr4Var = (cr4) this.c.getValue(this, dghVarArr[0]);
                long jD = cr4Var != null ? cr4Var.d() : 0L;
                if (d910Var.e(iHashCode) == a910.MANUAL) {
                    d910Var.a(iHashCode, jD, x8i.READY);
                    d910Var.b(iHashCode, jD, null);
                }
            }
        }
    }

    public final void b(Activity activity, String str, String str2) {
        if (this.b.j("add_load_trace_attribute", true)) {
            d910 d910Var = (d910) this.d.getValue(this, g[1]);
            if (d910Var != null) {
                c910 c910Var = (c910) d910Var.b.get(Integer.valueOf(activity.hashCode()));
                if (c910Var != null) {
                    c910Var.c.a.q(str, str2);
                }
            }
        }
    }

    public final void c(Activity activity, String str, long j, long j2) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        d(activity, str, j, j2, aaaVar, y9a.b, null);
    }

    public final void d(Activity activity, String str, long j, long j2, Map map, List list, ErrorCode errorCode) {
        activity.getClass();
        str.getClass();
        map.getClass();
        list.getClass();
        if (this.b.j("add_load_trace_child_span", true)) {
            d910 d910Var = (d910) this.d.getValue(this, g[1]);
            if (d910Var != null) {
                int iHashCode = activity.hashCode();
                List<w7a> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (w7a w7aVar : list2) {
                    arrayList.add(new nuw(w7aVar.a, w7aVar.c, w7aVar.b));
                }
                hta htaVarK = k(errorCode);
                c910 c910Var = (c910) d910Var.b.get(Integer.valueOf(iHashCode));
                if (c910Var != null) {
                    zti.K(d910Var.a, str, j, j2, htaVarK, c910Var.c, null, map, arrayList, SyslogConstants.LOG_LOCAL4);
                }
            }
        }
    }

    public final void e(String str, String str2) {
        if (this.b.j("add_startup_trace_attribute", true)) {
            ep1 ep1Var = (ep1) this.e.getValue(this, g[2]);
            if (ep1Var != null) {
                ((ip1) ep1Var).i.put(str, str2);
            }
        }
    }

    public final void f(String str, long j, long j2) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        g(str, j, j2, aaaVar, y9a.b, null);
    }

    public final void g(String str, long j, long j2, Map map, List list, ErrorCode errorCode) {
        str.getClass();
        map.getClass();
        list.getClass();
        if (this.b.j("add_startup_trace_child_span", true)) {
            ep1 ep1Var = (ep1) this.e.getValue(this, g[2]);
            if (ep1Var != null) {
                List<w7a> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (w7a w7aVar : list2) {
                    arrayList.add(new nuw(w7aVar.a, w7aVar.c, w7aVar.b));
                }
                ((ip1) ep1Var).h.add(new hp1(str, j, j2, map, arrayList, errorCode != null ? k(errorCode) : null));
            }
        }
    }

    public final void h() {
        if (this.b.j("app_ready", true)) {
            dgh[] dghVarArr = g;
            ep1 ep1Var = (ep1) this.e.getValue(this, dghVarArr[2]);
            if (ep1Var != null) {
                cr4 cr4Var = (cr4) this.c.getValue(this, dghVarArr[0]);
                Long lValueOf = cr4Var != null ? Long.valueOf(cr4Var.d()) : null;
                ip1 ip1Var = (ip1) ep1Var;
                if (ip1Var.n == gp1.READY) {
                    ip1Var.d(lValueOf != null ? lValueOf.longValue() : ip1Var.b.d(), true);
                }
            }
        }
    }

    public final long i() {
        cr4 cr4Var = (cr4) this.c.getValue(this, g[0]);
        if (cr4Var != null) {
            return cr4Var.d();
        }
        return 0L;
    }

    public final void j(Activity activity, Object obj) {
        if (this.b.j("observe_navigation", true)) {
            qwl qwlVar = (qwl) this.f.getValue(this, g[3]);
            if (qwlVar != null) {
                qwlVar.b.a(activity, obj);
            }
        }
    }
}
