package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vt7 implements oj8 {
    public static final xi8 f = wv7.u(new tt7(7));
    public static final xi8 g = wv7.u(new tt7(15));
    public static final xi8 h = wv7.u(new ys6((byte) 29));
    public static final xi8 i = wv7.u(new tt7(0));
    public static final xi8 j = wv7.u(new tt7(1));
    public static final xi8 k = wv7.u(new tt7(2));
    public static final xi8 l = wv7.u(new tt7(3));
    public static final xi8 m = wv7.u(new tt7(4));
    public static final xi8 n = wv7.u(new tt7(5));
    public static final xi8 o = wv7.u(new tt7(6));
    public static final xi8 p = wv7.u(new tt7(8));
    public static final xi8 q = wv7.u(new tt7(9));
    public static final xi8 r = wv7.u(new tt7(10));
    public static final xi8 s = wv7.u(new tt7(11));
    public static final xi8 t = wv7.u(new tt7(12));
    public static final xi8 u = wv7.u(new tt7(HttpConstants.CR));
    public static final xi8 v = wv7.u(new tt7(14));
    public final ebk a;
    public final s9 b;
    public final List c;
    public final Map d;
    public final List e;

    public vt7(ebk ebkVar, s9 s9Var) {
        ebkVar.getClass();
        s9Var.getClass();
        this.a = ebkVar;
        this.b = s9Var;
        this.c = wv7.F(this, new ys6((byte) 28));
        si8 si8Var = new si8();
        si8Var.a("showMemory", "Whether to show the recap. Only affects deeplinks to recordings.", wq60.q(si8Var));
        si8Var.a(IntegerTokenConverter.CONVERTER_KEY, "Hash value for a tagalong recording. Only affects deeplinks to recordings", oi8.a);
        si8Var.a("route-assistant-gtm", "Route Assistant GTM marketing link: opens BYOT with a demo trail + onboarding.", wq60.q(si8Var));
        Unit unit = Unit.a;
        this.d = sjk.m(si8Var.a);
        this.e = iz4.j("qazaqtour://screen/explore/custom-routes/new", "https://www.invalid.local/explore/custom-routes/new", "https://www.invalid.local/fr/explore/custom-routes/new", "qazaqtour://screen/explore/custom-routes/trail/us/tennessee/marcella-vivrette-blue-trail", "https://invalid.local.inval/explore/custom-routes/test-d8f52d8", "qazaqtour://screen/explore/custom-routes/activity-october-3-2025-ee464cb", "https://invalid.local.inval/explore/custom-routes/custom-route-c751788", "https://www.invalid.local/fr/explore/custom-routes/sommet-du-hohneck-169779d", "https://invalid.local.inval/explore/custom-routes/trail/us/tennessee/marcella-vivrette-blue-trail", "https://invalid.local.inval/fr/explore/custom-routes/trail/us/tennessee/marcella-vivrette-blue-trail");
    }

    public static void d(vei veiVar, b40 b40Var, ji8 ji8Var) {
        tcs tcsVarA = jcs.a(tcs.Companion, b40Var.getRemoteId(), b40Var.getLocalId());
        String strB = ji8Var.b("showMemory");
        Boolean boolO0 = strB != null ? StringsKt.o0(strB) : null;
        veiVar.add(new etl(tcsVarA, false, false, boolO0 != null ? boolO0.booleanValue() : false, ji8Var.b(IntegerTokenConverter.CONVERTER_KEY), b40Var.getSlug()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        ut7 ut7Var;
        if (continuation instanceof ut7) {
            ut7Var = (ut7) continuation;
            int i2 = ut7Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                ut7Var.k = i2 - Level.ALL_INT;
            } else {
                ut7Var = new ut7(this, (yk6) continuation);
            }
        } else {
            ut7Var = new ut7(this, (yk6) continuation);
        }
        Object objB0 = ut7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ut7Var.k;
        if (i3 == 0) {
            hzg.W(objB0);
            String strB = ji8Var.b("route-assistant-gtm");
            Boolean boolO0 = strB != null ? StringsKt.o0(strB) : null;
            if (boolO0 != null ? boolO0.booleanValue() : false) {
                return new rol(w52.X(new oul[]{new nrl(mg0.Unknown, new xb7("france/auvergne-rhone-alpes/tour-du-mont-blanc", true))}));
            }
            xi8 xi8Var = ji8Var.a;
            if (xi8Var.equals(f) || xi8Var.equals(g) || xi8Var.equals(h) || xi8Var.equals(i) || xi8Var.equals(j) || xi8Var.equals(k) || xi8Var.equals(l) || xi8Var.equals(m) || xi8Var.equals(n)) {
                return new rol(w52.X(new oul[]{new nrl(mg0.Unknown, null)}));
            }
            if (xi8Var.equals(o) || xi8Var.equals(p) || xi8Var.equals(q)) {
                return new rol(w52.X(new oul[]{new nrl(mg0.Unknown, new xb7(pjf.T(ji8Var, "<trail_slug>"), false))}));
            }
            if (!xi8Var.equals(r) && !xi8Var.equals(s) && !xi8Var.equals(t) && !xi8Var.equals(u) && !xi8Var.equals(v)) {
                k530.l("No matching path found. Should not be possible");
                return null;
            }
            String strT = pjf.T(ji8Var, "CUSTOM_ROUTE_SLUG");
            ut7Var.h = ji8Var;
            ut7Var.k = 1;
            objB0 = ((sfk) this.a).b0(strT, ut7Var);
            if (objB0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ji8Var = ut7Var.h;
            hzg.W(objB0);
        }
        ibk ibkVar = (ibk) objB0;
        if (!(ibkVar instanceof hbk)) {
            if (Intrinsics.f(ibkVar, fbk.a)) {
                k530.f("Unable to resolve map slug");
                return null;
            }
            if (!(ibkVar instanceof gbk)) {
                k530.a();
                return null;
            }
            vei veiVarB = a.b();
            veiVarB.add(new krl(null, null, v77.PrivateOrRemovedRoute, qd0.DeepLink));
            return new rol(a.a(veiVarB));
        }
        b40 b40Var = ((hbk) ibkVar).a;
        wq10 user = b40Var.getUser();
        Long lValueOf = user != null ? Long.valueOf(user.getRemoteId()) : null;
        vei veiVarB2 = a.b();
        veiVarB2.add(new srl(null, ezf.Default, kib.INSTANCE, true));
        ws10 ws10Var = this.b.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        if (lValueOf != null && jP == lValueOf.longValue()) {
            boolean zN = c.n(b40Var.getPresentationType(), "track", true);
            if (zN) {
                veiVarB2.add(new drl(sb5.INSTANCE, null));
                d(veiVarB2, b40Var, ji8Var);
            } else {
                if (zN) {
                    k530.a();
                    return null;
                }
                if (b40Var.getRoutes().isEmpty()) {
                    veiVarB2.add(new itl(qnl.DownloadedMaps, null));
                    isl islVar = ksl.Companion;
                    long remoteId = b40Var.getRemoteId();
                    islVar.getClass();
                    veiVarB2.add(new ksl(jsl.MAP_LOADED, null, mm0.DeepLinked, null, Long.valueOf(remoteId)));
                } else {
                    veiVarB2.add(new itl(qnl.Lists, new fzi(true, lValueOf.longValue())));
                    veiVarB2.add(new krl(Long.valueOf(b40Var.getLocalId()), Long.valueOf(b40Var.getRemoteId()), v77.Default, qd0.DeepLink));
                }
            }
        } else {
            veiVarB2.add(new btl(lValueOf, jer.Activities, null));
            boolean zN2 = c.n(b40Var.getPresentationType(), "track", true);
            if (zN2) {
                d(veiVarB2, b40Var, ji8Var);
            } else {
                if (zN2) {
                    k530.a();
                    return null;
                }
                if (b40Var.getRoutes().isEmpty()) {
                    isl islVar2 = ksl.Companion;
                    long remoteId2 = b40Var.getRemoteId();
                    islVar2.getClass();
                    veiVarB2.add(new ksl(jsl.MAP_LOADED, null, mm0.DeepLinked, null, Long.valueOf(remoteId2)));
                } else {
                    veiVarB2.add(new krl(Long.valueOf(b40Var.getLocalId()), Long.valueOf(b40Var.getRemoteId()), v77.Default, qd0.DeepLink));
                }
            }
        }
        return new rol(a.a(veiVarB2));
    }

    @Override // defpackage.oj8
    public final List b() {
        return this.e;
    }

    @Override // defpackage.oj8
    public final List c() {
        return this.c;
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "CustomRouteStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.d;
    }
}
