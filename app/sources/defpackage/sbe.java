package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.alltrails.R;
import com.alltrails.shared.tooltips.domain.Tooltip;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.extension.compose.annotation.IconImage;
import io.netty.handler.codec.http.HttpConstants;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sbe implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sbe(n2m n2mVar, gh5 gh5Var) {
        this.b = (byte) 22;
        this.c = n2mVar;
        this.d = gh5Var;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        ncr ncrVar = (ncr) this.c;
        Function0 function0 = (Function0) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((jdu) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            szi.j(ncrVar, function0, c4z.c(l7l.b, a.c(Tooltip.ForYou.ProfileMoved.INSTANCE), new f4z(), "membership_header", false, 8), null, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        Function1 function1 = (Function1) this.c;
        ejd ejdVar = (ejd) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        byte b = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zH = wceVar.h(function1) | wceVar.h(ejdVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new dxk(function1, ejdVar, b);
                wceVar.R0(objO0);
            }
            uhj.g(null, null, false, null, null, (Function0) objO0, wceVar, 0, 31);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        pal palVar = (pal) this.c;
        Function1 function1 = (Function1) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((agd) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            for (oup oupVar : palVar.a) {
                x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                l7l l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                ybx ybxVar = oupVar.a;
                boolean z = oupVar.c;
                boolean zH = wceVar.h(function1) | wceVar.h(oupVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new xfi((Object) function1, (Object) oupVar, (byte) 23);
                    wceVar.R0(objO0);
                }
                f9j.n(ybxVar, z, (Function0) objO0, null, wceVar, 0);
                zfx.b.getClass();
                e78.d(wceVar, phw.n(l7lVar, y29.A));
                wce wceVar2 = wceVar;
                vlf.u.t(oupVar.b, uiy.Size50, null, false, null, null, null, oupVar.a == ybx.Future ? r29.d : l29.d, null, null, 0, 0, null, 0, wceVar2, 48, 0, 32508);
                wceVar = wceVar2;
                if (oupVar.d) {
                    wceVar.F0(1678650197);
                    e78.d(wceVar, phw.n(l7lVar, 2.0f));
                    rj3.a(yg8.n(hzg.i(phw.n(l7lVar, 4.0f), pwt.a), d09.d.d(wceVar), bb20.k), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1679257549);
                    wceVar.w(false);
                }
                wceVar.w(true);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        n2m n2mVar = (n2m) this.c;
        gh5 gh5Var = (gh5) this.d;
        a6a a6aVar = (a6a) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        a6aVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(a6aVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            boolean z = (iIntValue & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new ldb(a6aVar, (byte) 3);
                wceVar.R0(objO0);
            }
            f2m.c(n2mVar, (Function0) objO0, gh5Var, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        aum aumVar = (aum) this.c;
        w5x w5xVar = (w5x) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zJ = wceVar.j(aumVar) | wceVar.h(w5xVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new nam(aumVar, w5xVar, (byte) 5);
                wceVar.R0(objO0);
            }
            zfx.b.getClass();
            cd2.b(0, wceVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.E, 7), (Function0) objO0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        mom momVar = (mom) this.c;
        o7l o7lVar = (o7l) this.d;
        a6a a6aVar = (a6a) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        a6aVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((wce) rk5Var).h(a6aVar) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            boolean z = (iIntValue & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new ldb(a6aVar, (byte) 5);
                wceVar.R0(objO0);
            }
            gfj.j(momVar, (Function0) objO0, o7lVar, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        final Function1 function1 = (Function1) this.c;
        final crm crmVar = (crm) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((y05) obj).getClass();
        final byte b = 0;
        final byte b2 = 1;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            p2j.A(new apy("Show Navigator POI debug tools"), gqm.NavigatorPoiDebugToolsEnabled, null, wceVar, 48);
            syi.l(new apy("Live Share"), null, true, false, szr.K(-1287444745, wceVar, new de(function1, (byte) 25)), wceVar, 24960, 10);
            syi.l(new apy("Nav Usability"), null, true, false, cd2.f, wceVar, 24960, 10);
            syi.l(new apy("Trail Session Path Matching"), null, true, false, cd2.g, wceVar, 24960, 10);
            syi.l(new apy("GPS Observability"), null, true, false, szr.K(-1982712802, wceVar, new Function2() { // from class: jqm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    pk5 pk5Var;
                    boolean z;
                    byte b3 = b;
                    pk5 pk5Var2 = qk5.a;
                    Function1 function2 = function1;
                    crm crmVar2 = crmVar;
                    l7l l7lVar = l7l.b;
                    boolean z2 = false;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                p2j.A(new apy("Show raw gps line"), gqm.RawGpsPolylineEnabled, null, wceVar2, 48);
                                apy apyVar = new apy("Record raw gps (auto-off after session)");
                                boolean z3 = crmVar2.d.a;
                                boolean zH = wceVar2.h(function2);
                                Object objO0 = wceVar2.o0();
                                if (zH || objO0 == pk5Var2) {
                                    objO0 = new g5m(function2, (byte) 10);
                                    wceVar2.R0(objO0);
                                }
                                syi.p(apyVar, z3, (Function1) objO0, null, wceVar2, 0, 8);
                                yyr yyrVar = crmVar2.d.b;
                                if (yyrVar == null) {
                                    wceVar2.F0(1688665158);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(1688665159);
                                    jy9 jy9Var = jy9.r;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    String str = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss z").format(yyrVar.b);
                                    str.getClass();
                                    apy apyVar2 = new apy("Save to Downloads:\n".concat(str));
                                    boolean zH2 = wceVar2.h(function2);
                                    Object objO1 = wceVar2.o0();
                                    if (zH2 || objO1 == pk5Var2) {
                                        objO1 = new qhm(function2, (byte) 11);
                                        wceVar2.R0(objO1);
                                    }
                                    jy9Var.y(apyVar2, null, (Function0) objO1, o7lVarE, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        case 1:
                            rk5 rk5Var3 = (rk5) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                vlf vlfVar = vlf.u;
                                vlfVar.I(new apy("Deferred high-accuracy location requests are normally batched (window is tunable via an Amplitude experiment, 60s by default) to save battery. Disabling this forces AllTrails to use a Realtime request instead, any time a caller requests Deferred, collecting locations at 1hz in realtime, always."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar3 = new apy("Enable location batching for HighAccuracyDeferred");
                                boolean z4 = crmVar2.e;
                                int i = crmVar2.g;
                                boolean zH3 = wceVar3.h(function2);
                                Object objO2 = wceVar3.o0();
                                if (zH3 || objO2 == pk5Var2) {
                                    objO2 = new g5m(function2, (byte) 11);
                                    wceVar3.R0(objO2);
                                }
                                syi.p(apyVar3, z4, (Function1) objO2, null, wceVar3, 0, 8);
                                vlfVar.I(new apy("Override the batching window (maxUpdateDelayMillis) with a fixed value instead of the Amplitude experiment. Only applies while batching is enabled; leave off to use the experiment."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar4 = new apy("Override batching window");
                                boolean z5 = crmVar2.f;
                                boolean zH4 = wceVar3.h(function2);
                                Object objO3 = wceVar3.o0();
                                if (zH4 || objO3 == pk5Var2) {
                                    objO3 = new g5m(function2, (byte) 12);
                                    wceVar3.R0(objO3);
                                }
                                syi.p(apyVar4, z5, (Function1) objO3, null, wceVar3, 0, 8);
                                wce wceVar4 = wceVar3;
                                if (crmVar2.f) {
                                    wceVar4.F0(-1350621833);
                                    apy apyVar5 = new apy("Batching window: " + i + "s");
                                    float f = (float) i;
                                    or4 or4Var = new or4(1.0f, 60.0f);
                                    boolean zH5 = wceVar4.h(function2);
                                    Object objO4 = wceVar4.o0();
                                    if (zH5 || objO4 == pk5Var2) {
                                        objO4 = new g5m(function2, HttpConstants.CR);
                                        wceVar4.R0(objO4);
                                    }
                                    syi.o(apyVar5, f, or4Var, 1.0f, (Function1) objO4, null, wceVar4, 3072, 32);
                                    wceVar4 = wceVar4;
                                    wceVar4.w(false);
                                } else {
                                    wceVar4.F0(-1350177851);
                                    wceVar4.w(false);
                                }
                                wce wceVar5 = wceVar4;
                                vlfVar.I(new apy("The batching window experiment result is cached to disk and reused on the next app launch. Clear it to force a fresh fetch (and the Control default) on the next launch."), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                                p2j.b(new apy("Clear cached batching window XP value"), r8j.b, phw.e(l7lVar, 1.0f), wceVar5, 432, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var4 = (rk5) obj4;
                            int iIntValue4 = ((Integer) obj5).intValue();
                            jy9 jy9Var2 = jy9.r;
                            wce wceVar6 = (wce) rk5Var4;
                            if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                vlf vlfVar2 = vlf.u;
                                vlfVar2.I(new apy("This will emit transition events from a debug version of the Activity Transition API. Navigator uses the STILL event type to determine when the user comes to a standstill. After 30-60 seconds of being STILL, navigator automatically pauses (when auto-pause is enabled in the navigator toggles.)"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                vlfVar2.I(new apy("State: " + crmVar2.a), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                ym ymVar = crmVar2.c;
                                if (ymVar == null) {
                                    wceVar6.F0(-96618661);
                                    wceVar6.w(false);
                                } else {
                                    wceVar6.F0(-96618660);
                                    vlfVar2.I(new apy("Last transition: " + ymVar.a + " (" + ymVar.b + ")"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                    wceVar6.w(false);
                                }
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                apy apyVar6 = new apy("Emit STILL Enter");
                                boolean zH6 = wceVar6.h(function2);
                                Object objO5 = wceVar6.o0();
                                if (zH6 || objO5 == pk5Var2) {
                                    objO5 = new qhm(function2, (byte) 9);
                                    wceVar6.R0(objO5);
                                }
                                jy9Var2.y(apyVar6, null, (Function0) objO5, o7lVarE2, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                                apy apyVar7 = new apy("Emit STILL Exit");
                                boolean zH7 = wceVar6.h(function2);
                                Object objO6 = wceVar6.o0();
                                if (zH7 || objO6 == pk5Var2) {
                                    objO6 = new qhm(function2, (byte) 10);
                                    wceVar6.R0(objO6);
                                }
                                jy9Var2.y(apyVar7, null, (Function0) objO6, o7lVarE3, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                vlfVar2.I(new apy("Polling interval — overrides the Activity Recognition polling rate. Affects how quickly pause/resume reacts to STILL changes."), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                                idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar6, 0);
                                int iHashCode = Long.hashCode(wceVar6.T);
                                q2q q2qVarP = wceVar6.p();
                                o7l o7lVarF = e78.F(wceVar6, o7lVarE4);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar6.J0();
                                if (wceVar6.S) {
                                    wceVar6.o(vuhVar);
                                } else {
                                    wceVar6.U0();
                                }
                                h7z.f(wceVar6, iduVarA, ik5.g);
                                h7z.f(wceVar6, q2qVarP, ik5.f);
                                h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                                h7z.e(wceVar6, ik5.k);
                                h7z.f(wceVar6, o7lVarF, ik5.d);
                                wceVar6.F0(712027720);
                                Iterator it = kqm.a.iterator();
                                while (it.hasNext()) {
                                    long jLongValue = ((Number) it.next()).longValue();
                                    jy9 jy9Var3 = jy9Var2;
                                    if (crmVar2.b == jLongValue) {
                                        wceVar6.F0(1012091291);
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar = new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                                        apy apyVar8 = new apy((jLongValue / 1000) + "s");
                                        boolean zH8 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO7 = wceVar6.o0();
                                        if (zH8 || objO7 == pk5Var2) {
                                            objO7 = new iqm(function2, jLongValue, (byte) 0);
                                            wceVar6.R0(objO7);
                                        }
                                        jy9Var2 = jy9Var3;
                                        jy9Var2.E(apyVar8, null, (Function0) objO7, uvhVar, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                        pk5Var = pk5Var2;
                                    } else {
                                        jy9Var2 = jy9Var3;
                                        wceVar6.F0(1012520827);
                                        pk5Var = pk5Var2;
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar2 = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                        apy apyVar9 = new apy((jLongValue / 1000) + "s");
                                        boolean zH9 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO8 = wceVar6.o0();
                                        if (zH9 || objO8 == pk5Var) {
                                            objO8 = new iqm(function2, jLongValue, (byte) 1);
                                            wceVar6.R0(objO8);
                                        }
                                        jy9Var2.y(apyVar9, null, (Function0) objO8, uvhVar2, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                    }
                                    pk5Var2 = pk5Var;
                                    z2 = z;
                                }
                                wceVar6.w(z2);
                                wceVar6.w(true);
                            } else {
                                wceVar6.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 24960, 10);
            syi.l(new apy("Location Requests"), null, true, false, szr.K(1275137917, wceVar, new Function2() { // from class: jqm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    pk5 pk5Var;
                    boolean z;
                    byte b3 = b2;
                    pk5 pk5Var2 = qk5.a;
                    Function1 function2 = function1;
                    crm crmVar2 = crmVar;
                    l7l l7lVar = l7l.b;
                    boolean z2 = false;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                p2j.A(new apy("Show raw gps line"), gqm.RawGpsPolylineEnabled, null, wceVar2, 48);
                                apy apyVar = new apy("Record raw gps (auto-off after session)");
                                boolean z3 = crmVar2.d.a;
                                boolean zH = wceVar2.h(function2);
                                Object objO0 = wceVar2.o0();
                                if (zH || objO0 == pk5Var2) {
                                    objO0 = new g5m(function2, (byte) 10);
                                    wceVar2.R0(objO0);
                                }
                                syi.p(apyVar, z3, (Function1) objO0, null, wceVar2, 0, 8);
                                yyr yyrVar = crmVar2.d.b;
                                if (yyrVar == null) {
                                    wceVar2.F0(1688665158);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(1688665159);
                                    jy9 jy9Var = jy9.r;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    String str = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss z").format(yyrVar.b);
                                    str.getClass();
                                    apy apyVar2 = new apy("Save to Downloads:\n".concat(str));
                                    boolean zH2 = wceVar2.h(function2);
                                    Object objO1 = wceVar2.o0();
                                    if (zH2 || objO1 == pk5Var2) {
                                        objO1 = new qhm(function2, (byte) 11);
                                        wceVar2.R0(objO1);
                                    }
                                    jy9Var.y(apyVar2, null, (Function0) objO1, o7lVarE, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        case 1:
                            rk5 rk5Var3 = (rk5) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                vlf vlfVar = vlf.u;
                                vlfVar.I(new apy("Deferred high-accuracy location requests are normally batched (window is tunable via an Amplitude experiment, 60s by default) to save battery. Disabling this forces AllTrails to use a Realtime request instead, any time a caller requests Deferred, collecting locations at 1hz in realtime, always."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar3 = new apy("Enable location batching for HighAccuracyDeferred");
                                boolean z4 = crmVar2.e;
                                int i = crmVar2.g;
                                boolean zH3 = wceVar3.h(function2);
                                Object objO2 = wceVar3.o0();
                                if (zH3 || objO2 == pk5Var2) {
                                    objO2 = new g5m(function2, (byte) 11);
                                    wceVar3.R0(objO2);
                                }
                                syi.p(apyVar3, z4, (Function1) objO2, null, wceVar3, 0, 8);
                                vlfVar.I(new apy("Override the batching window (maxUpdateDelayMillis) with a fixed value instead of the Amplitude experiment. Only applies while batching is enabled; leave off to use the experiment."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar4 = new apy("Override batching window");
                                boolean z5 = crmVar2.f;
                                boolean zH4 = wceVar3.h(function2);
                                Object objO3 = wceVar3.o0();
                                if (zH4 || objO3 == pk5Var2) {
                                    objO3 = new g5m(function2, (byte) 12);
                                    wceVar3.R0(objO3);
                                }
                                syi.p(apyVar4, z5, (Function1) objO3, null, wceVar3, 0, 8);
                                wce wceVar4 = wceVar3;
                                if (crmVar2.f) {
                                    wceVar4.F0(-1350621833);
                                    apy apyVar5 = new apy("Batching window: " + i + "s");
                                    float f = (float) i;
                                    or4 or4Var = new or4(1.0f, 60.0f);
                                    boolean zH5 = wceVar4.h(function2);
                                    Object objO4 = wceVar4.o0();
                                    if (zH5 || objO4 == pk5Var2) {
                                        objO4 = new g5m(function2, HttpConstants.CR);
                                        wceVar4.R0(objO4);
                                    }
                                    syi.o(apyVar5, f, or4Var, 1.0f, (Function1) objO4, null, wceVar4, 3072, 32);
                                    wceVar4 = wceVar4;
                                    wceVar4.w(false);
                                } else {
                                    wceVar4.F0(-1350177851);
                                    wceVar4.w(false);
                                }
                                wce wceVar5 = wceVar4;
                                vlfVar.I(new apy("The batching window experiment result is cached to disk and reused on the next app launch. Clear it to force a fresh fetch (and the Control default) on the next launch."), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                                p2j.b(new apy("Clear cached batching window XP value"), r8j.b, phw.e(l7lVar, 1.0f), wceVar5, 432, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var4 = (rk5) obj4;
                            int iIntValue4 = ((Integer) obj5).intValue();
                            jy9 jy9Var2 = jy9.r;
                            wce wceVar6 = (wce) rk5Var4;
                            if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                vlf vlfVar2 = vlf.u;
                                vlfVar2.I(new apy("This will emit transition events from a debug version of the Activity Transition API. Navigator uses the STILL event type to determine when the user comes to a standstill. After 30-60 seconds of being STILL, navigator automatically pauses (when auto-pause is enabled in the navigator toggles.)"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                vlfVar2.I(new apy("State: " + crmVar2.a), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                ym ymVar = crmVar2.c;
                                if (ymVar == null) {
                                    wceVar6.F0(-96618661);
                                    wceVar6.w(false);
                                } else {
                                    wceVar6.F0(-96618660);
                                    vlfVar2.I(new apy("Last transition: " + ymVar.a + " (" + ymVar.b + ")"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                    wceVar6.w(false);
                                }
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                apy apyVar6 = new apy("Emit STILL Enter");
                                boolean zH6 = wceVar6.h(function2);
                                Object objO5 = wceVar6.o0();
                                if (zH6 || objO5 == pk5Var2) {
                                    objO5 = new qhm(function2, (byte) 9);
                                    wceVar6.R0(objO5);
                                }
                                jy9Var2.y(apyVar6, null, (Function0) objO5, o7lVarE2, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                                apy apyVar7 = new apy("Emit STILL Exit");
                                boolean zH7 = wceVar6.h(function2);
                                Object objO6 = wceVar6.o0();
                                if (zH7 || objO6 == pk5Var2) {
                                    objO6 = new qhm(function2, (byte) 10);
                                    wceVar6.R0(objO6);
                                }
                                jy9Var2.y(apyVar7, null, (Function0) objO6, o7lVarE3, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                vlfVar2.I(new apy("Polling interval — overrides the Activity Recognition polling rate. Affects how quickly pause/resume reacts to STILL changes."), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                                idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar6, 0);
                                int iHashCode = Long.hashCode(wceVar6.T);
                                q2q q2qVarP = wceVar6.p();
                                o7l o7lVarF = e78.F(wceVar6, o7lVarE4);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar6.J0();
                                if (wceVar6.S) {
                                    wceVar6.o(vuhVar);
                                } else {
                                    wceVar6.U0();
                                }
                                h7z.f(wceVar6, iduVarA, ik5.g);
                                h7z.f(wceVar6, q2qVarP, ik5.f);
                                h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                                h7z.e(wceVar6, ik5.k);
                                h7z.f(wceVar6, o7lVarF, ik5.d);
                                wceVar6.F0(712027720);
                                Iterator it = kqm.a.iterator();
                                while (it.hasNext()) {
                                    long jLongValue = ((Number) it.next()).longValue();
                                    jy9 jy9Var3 = jy9Var2;
                                    if (crmVar2.b == jLongValue) {
                                        wceVar6.F0(1012091291);
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar = new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                                        apy apyVar8 = new apy((jLongValue / 1000) + "s");
                                        boolean zH8 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO7 = wceVar6.o0();
                                        if (zH8 || objO7 == pk5Var2) {
                                            objO7 = new iqm(function2, jLongValue, (byte) 0);
                                            wceVar6.R0(objO7);
                                        }
                                        jy9Var2 = jy9Var3;
                                        jy9Var2.E(apyVar8, null, (Function0) objO7, uvhVar, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                        pk5Var = pk5Var2;
                                    } else {
                                        jy9Var2 = jy9Var3;
                                        wceVar6.F0(1012520827);
                                        pk5Var = pk5Var2;
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar2 = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                        apy apyVar9 = new apy((jLongValue / 1000) + "s");
                                        boolean zH9 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO8 = wceVar6.o0();
                                        if (zH9 || objO8 == pk5Var) {
                                            objO8 = new iqm(function2, jLongValue, (byte) 1);
                                            wceVar6.R0(objO8);
                                        }
                                        jy9Var2.y(apyVar9, null, (Function0) objO8, uvhVar2, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                    }
                                    pk5Var2 = pk5Var;
                                    z2 = z;
                                }
                                wceVar6.w(z2);
                                wceVar6.w(true);
                            } else {
                                wceVar6.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 24960, 10);
            final byte b3 = 2;
            syi.l(new apy("Auto-Pause"), null, true, false, szr.K(238021340, wceVar, new Function2() { // from class: jqm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    pk5 pk5Var;
                    boolean z;
                    byte b4 = b3;
                    pk5 pk5Var2 = qk5.a;
                    Function1 function2 = function1;
                    crm crmVar2 = crmVar;
                    l7l l7lVar = l7l.b;
                    boolean z2 = false;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                p2j.A(new apy("Show raw gps line"), gqm.RawGpsPolylineEnabled, null, wceVar2, 48);
                                apy apyVar = new apy("Record raw gps (auto-off after session)");
                                boolean z3 = crmVar2.d.a;
                                boolean zH = wceVar2.h(function2);
                                Object objO0 = wceVar2.o0();
                                if (zH || objO0 == pk5Var2) {
                                    objO0 = new g5m(function2, (byte) 10);
                                    wceVar2.R0(objO0);
                                }
                                syi.p(apyVar, z3, (Function1) objO0, null, wceVar2, 0, 8);
                                yyr yyrVar = crmVar2.d.b;
                                if (yyrVar == null) {
                                    wceVar2.F0(1688665158);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(1688665159);
                                    jy9 jy9Var = jy9.r;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    String str = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss z").format(yyrVar.b);
                                    str.getClass();
                                    apy apyVar2 = new apy("Save to Downloads:\n".concat(str));
                                    boolean zH2 = wceVar2.h(function2);
                                    Object objO1 = wceVar2.o0();
                                    if (zH2 || objO1 == pk5Var2) {
                                        objO1 = new qhm(function2, (byte) 11);
                                        wceVar2.R0(objO1);
                                    }
                                    jy9Var.y(apyVar2, null, (Function0) objO1, o7lVarE, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        case 1:
                            rk5 rk5Var3 = (rk5) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                vlf vlfVar = vlf.u;
                                vlfVar.I(new apy("Deferred high-accuracy location requests are normally batched (window is tunable via an Amplitude experiment, 60s by default) to save battery. Disabling this forces AllTrails to use a Realtime request instead, any time a caller requests Deferred, collecting locations at 1hz in realtime, always."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar3 = new apy("Enable location batching for HighAccuracyDeferred");
                                boolean z4 = crmVar2.e;
                                int i = crmVar2.g;
                                boolean zH3 = wceVar3.h(function2);
                                Object objO2 = wceVar3.o0();
                                if (zH3 || objO2 == pk5Var2) {
                                    objO2 = new g5m(function2, (byte) 11);
                                    wceVar3.R0(objO2);
                                }
                                syi.p(apyVar3, z4, (Function1) objO2, null, wceVar3, 0, 8);
                                vlfVar.I(new apy("Override the batching window (maxUpdateDelayMillis) with a fixed value instead of the Amplitude experiment. Only applies while batching is enabled; leave off to use the experiment."), null, null, null, null, 0, 0, null, null, null, wceVar3, 0, 0, 1022);
                                apy apyVar4 = new apy("Override batching window");
                                boolean z5 = crmVar2.f;
                                boolean zH4 = wceVar3.h(function2);
                                Object objO3 = wceVar3.o0();
                                if (zH4 || objO3 == pk5Var2) {
                                    objO3 = new g5m(function2, (byte) 12);
                                    wceVar3.R0(objO3);
                                }
                                syi.p(apyVar4, z5, (Function1) objO3, null, wceVar3, 0, 8);
                                wce wceVar4 = wceVar3;
                                if (crmVar2.f) {
                                    wceVar4.F0(-1350621833);
                                    apy apyVar5 = new apy("Batching window: " + i + "s");
                                    float f = (float) i;
                                    or4 or4Var = new or4(1.0f, 60.0f);
                                    boolean zH5 = wceVar4.h(function2);
                                    Object objO4 = wceVar4.o0();
                                    if (zH5 || objO4 == pk5Var2) {
                                        objO4 = new g5m(function2, HttpConstants.CR);
                                        wceVar4.R0(objO4);
                                    }
                                    syi.o(apyVar5, f, or4Var, 1.0f, (Function1) objO4, null, wceVar4, 3072, 32);
                                    wceVar4 = wceVar4;
                                    wceVar4.w(false);
                                } else {
                                    wceVar4.F0(-1350177851);
                                    wceVar4.w(false);
                                }
                                wce wceVar5 = wceVar4;
                                vlfVar.I(new apy("The batching window experiment result is cached to disk and reused on the next app launch. Clear it to force a fresh fetch (and the Control default) on the next launch."), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                                p2j.b(new apy("Clear cached batching window XP value"), r8j.b, phw.e(l7lVar, 1.0f), wceVar5, 432, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var4 = (rk5) obj4;
                            int iIntValue4 = ((Integer) obj5).intValue();
                            jy9 jy9Var2 = jy9.r;
                            wce wceVar6 = (wce) rk5Var4;
                            if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                vlf vlfVar2 = vlf.u;
                                vlfVar2.I(new apy("This will emit transition events from a debug version of the Activity Transition API. Navigator uses the STILL event type to determine when the user comes to a standstill. After 30-60 seconds of being STILL, navigator automatically pauses (when auto-pause is enabled in the navigator toggles.)"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                vlfVar2.I(new apy("State: " + crmVar2.a), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                ym ymVar = crmVar2.c;
                                if (ymVar == null) {
                                    wceVar6.F0(-96618661);
                                    wceVar6.w(false);
                                } else {
                                    wceVar6.F0(-96618660);
                                    vlfVar2.I(new apy("Last transition: " + ymVar.a + " (" + ymVar.b + ")"), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                    wceVar6.w(false);
                                }
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                apy apyVar6 = new apy("Emit STILL Enter");
                                boolean zH6 = wceVar6.h(function2);
                                Object objO5 = wceVar6.o0();
                                if (zH6 || objO5 == pk5Var2) {
                                    objO5 = new qhm(function2, (byte) 9);
                                    wceVar6.R0(objO5);
                                }
                                jy9Var2.y(apyVar6, null, (Function0) objO5, o7lVarE2, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                                apy apyVar7 = new apy("Emit STILL Exit");
                                boolean zH7 = wceVar6.h(function2);
                                Object objO6 = wceVar6.o0();
                                if (zH7 || objO6 == pk5Var2) {
                                    objO6 = new qhm(function2, (byte) 10);
                                    wceVar6.R0(objO6);
                                }
                                jy9Var2.y(apyVar7, null, (Function0) objO6, o7lVarE3, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                                vlfVar2.I(new apy("Polling interval — overrides the Activity Recognition polling rate. Affects how quickly pause/resume reacts to STILL changes."), null, null, null, null, 0, 0, null, null, null, wceVar6, 0, 0, 1022);
                                o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                                idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar6, 0);
                                int iHashCode = Long.hashCode(wceVar6.T);
                                q2q q2qVarP = wceVar6.p();
                                o7l o7lVarF = e78.F(wceVar6, o7lVarE4);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar6.J0();
                                if (wceVar6.S) {
                                    wceVar6.o(vuhVar);
                                } else {
                                    wceVar6.U0();
                                }
                                h7z.f(wceVar6, iduVarA, ik5.g);
                                h7z.f(wceVar6, q2qVarP, ik5.f);
                                h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                                h7z.e(wceVar6, ik5.k);
                                h7z.f(wceVar6, o7lVarF, ik5.d);
                                wceVar6.F0(712027720);
                                Iterator it = kqm.a.iterator();
                                while (it.hasNext()) {
                                    long jLongValue = ((Number) it.next()).longValue();
                                    jy9 jy9Var3 = jy9Var2;
                                    if (crmVar2.b == jLongValue) {
                                        wceVar6.F0(1012091291);
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar = new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                                        apy apyVar8 = new apy((jLongValue / 1000) + "s");
                                        boolean zH8 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO7 = wceVar6.o0();
                                        if (zH8 || objO7 == pk5Var2) {
                                            objO7 = new iqm(function2, jLongValue, (byte) 0);
                                            wceVar6.R0(objO7);
                                        }
                                        jy9Var2 = jy9Var3;
                                        jy9Var2.E(apyVar8, null, (Function0) objO7, uvhVar, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                        pk5Var = pk5Var2;
                                    } else {
                                        jy9Var2 = jy9Var3;
                                        wceVar6.F0(1012520827);
                                        pk5Var = pk5Var2;
                                        if (1.0f <= 0.0d) {
                                            emg.a("invalid weight; must be greater than zero");
                                        }
                                        uvh uvhVar2 = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                        apy apyVar9 = new apy((jLongValue / 1000) + "s");
                                        boolean zH9 = wceVar6.h(function2) | wceVar6.g(jLongValue);
                                        Object objO8 = wceVar6.o0();
                                        if (zH9 || objO8 == pk5Var) {
                                            objO8 = new iqm(function2, jLongValue, (byte) 1);
                                            wceVar6.R0(objO8);
                                        }
                                        jy9Var2.y(apyVar9, null, (Function0) objO8, uvhVar2, null, false, false, null, null, 0, 0, wceVar6, 48, 4080);
                                        z = false;
                                        wceVar6.w(false);
                                    }
                                    pk5Var2 = pk5Var;
                                    z2 = z;
                                }
                                wceVar6.w(z2);
                                wceVar6.w(true);
                            } else {
                                wceVar6.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 24960, 10);
            syi.l(new apy("Blue Dot Detection"), null, true, false, szr.K(-799095237, wceVar, new de(function1, (byte) 26)), wceVar, 24960, 10);
            syi.l(new apy("Data Management"), null, true, false, szr.K(-1836211814, wceVar, new de(function1, (byte) 27)), wceVar, 24960, 10);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        ffp ffpVar = (ffp) this.c;
        Function1 function1 = (Function1) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gsv gsvVar = gsv.o;
            zfx.b.getClass();
            gsvVar.n(ffpVar, function1, ut3.F0(l7lVar, y29.C), wceVar, 3072);
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, y29.J, 0.0f, 0.0f, 13));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object j(Object obj, Object obj2, Object obj3) {
        gh5 gh5Var = (gh5) this.d;
        od1 od1Var = (od1) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        od1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(od1Var) : ((wce) rk5Var).j(od1Var) ? 4 : 2;
        }
        boolean z = true;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            int i = iIntValue & 14;
            if (i != 4 && ((iIntValue & 8) == 0 || !wceVar.h(od1Var))) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            Object obj4 = this.c;
            if (z || objO0 == qk5.a) {
                objO0 = b.d(obj4, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (obj4 != null) {
                uhlVar.setValue(obj4);
            }
            Object value = uhlVar.getValue();
            if (value == null) {
                wceVar.F0(1642648471);
                wceVar.w(false);
            } else {
                wceVar.F0(1642648472);
                gh5Var.invoke(od1Var, value, wceVar, Integer.valueOf(i));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        xtn xtnVar = (xtn) this.c;
        Function0 function0 = (Function0) this.d;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((od1) obj).getClass();
        wce wceVar = (wce) rk5Var;
        if (!wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
            wceVar.w0();
        } else if (xtnVar == null) {
            wceVar.F0(136506854);
            wceVar.w(false);
        } else {
            wceVar.F0(136506855);
            e3o.u.g(xtnVar.getMessage(), function0, null, null, xtnVar.getIcon(), null, null, null, null, null, null, false, wceVar, 0, 0, 4076);
            wceVar.w(false);
        }
        return Unit.a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = 8;
        byte b3 = 2;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                g800 g800Var = (g800) obj5;
                w5x w5xVar = (w5x) obj4;
                ebi ebiVar = (ebi) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ebiVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(ebiVar) : ((wce) rk5Var).j(ebiVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 19) != 18)) {
                    e3o.i.B(g800Var.a, g800Var.g, phw.d(l7lVar, 1.0f), (tfg) w5xVar.getValue(), g800Var.b, null, g800Var.c, null, g800Var.d, g800Var.e, null, ebiVar.a, wceVar, 384, 1184);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                z2f z2fVar = (z2f) obj5;
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 17) != 16)) {
                    ml6.i(z2fVar, function0, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                tfg tfgVar = (tfg) obj5;
                a4e a4eVar = (a4e) obj4;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 17) != 16)) {
                    cvt.g(tfgVar, a4eVar, null, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                h0p h0pVar = (h0p) obj5;
                gpf gpfVar = (gpf) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ofj.v.k(h0pVar, null, gpfVar.c.b.size(), null, gzo.a, 0.0f, 0.0f, wceVar4, 24576, 106);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                eqg eqgVar = (eqg) obj5;
                pog pogVar = (pog) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(1 & iIntValue5, (iIntValue5 & 17) != 16)) {
                    boolean zJ = wceVar5.j(pogVar);
                    Object objO0 = wceVar5.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new xef(1, pogVar, pog.class, "onCtaClick", "onCtaClick(Ljava/lang/String;)V", 0, (byte) 10);
                        wceVar5.R0(objO0);
                    }
                    zfx.b.getClass();
                    z0v.q(eqgVar, (Function1) ((dfh) objO0), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                mqg mqgVar = (mqg) obj5;
                pog pogVar2 = (pog) obj4;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                boolean z2 = (iIntValue6 & 17) != 16;
                int i = iIntValue6 & 1;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(i, z2)) {
                    boolean zJ2 = wceVar6.j(pogVar2);
                    Object objO1 = wceVar6.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new xef(1, pogVar2, pog.class, "onTrailItemClick", "onTrailItemClick-gfrnxcY(J)V", 0, (byte) 11);
                        wceVar6.R0(objO1);
                    }
                    Function1 function1 = (Function1) ((dfh) objO1);
                    boolean zJ3 = wceVar6.j(pogVar2);
                    Object objO2 = wceVar6.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new xef(1, pogVar2, pog.class, "onTrailSavedIconClick", "onTrailSavedIconClick-gfrnxcY(J)V", 0, (byte) 12);
                        wceVar6.R0(objO2);
                    }
                    zfx.b.getClass();
                    kf60.k(mqgVar, function1, (Function1) ((dfh) objO2), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.I, 7), wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                Function0 function2 = (Function0) obj4;
                o7l o7lVarD = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVarD.getClass();
                wce wceVar7 = (wce) ((rk5) obj2);
                wceVar7.F0(244280081);
                Object[] objArr = {(pal) obj5};
                Object objO3 = wceVar7.o0();
                Object obj6 = objO3;
                if (objO3 == pk5Var) {
                    alg algVar = new alg((byte) 8);
                    wceVar7.R0(algVar);
                    obj6 = algVar;
                }
                uhl uhlVar = (uhl) al6.M0(objArr, (Function0) obj6, wceVar7, 48);
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    boolean zH = wceVar7.h(uhlVar) | wceVar7.h(function2);
                    Object objO4 = wceVar7.o0();
                    Object obj7 = objO4;
                    if (zH || objO4 == pk5Var) {
                        cg1 cg1Var = new cg1(function2, uhlVar, b3);
                        wceVar7.R0(cg1Var);
                        obj7 = cg1Var;
                    }
                    o7lVarD = o7lVarD.d(eo1.F(l7lVar, (Function1) obj7));
                }
                wceVar7.w(false);
                return o7lVarD;
            case 7:
                az1 az1Var = (az1) obj5;
                Function1 function3 = (Function1) obj4;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ja3 ja3Var = jy9.m;
                    ofj ofjVar = al6.h;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                    idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar8, 54);
                    int iHashCode = Long.hashCode(wceVar8.T);
                    q2q q2qVarP = wceVar8.p();
                    o7l o7lVarF = e78.F(wceVar8, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, iduVarA, ik5.g);
                    h7z.f(wceVar8, q2qVarP, ik5.f);
                    h7z.b(wceVar8, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar8, ik5.k);
                    h7z.f(wceVar8, o7lVarF, ik5.d);
                    vlf.u.J(new apy("Show DEM terrain"), ut3.J0(l7lVar2, 0.0f, 0.0f, 8.0f, 0.0f, 11), null, null, null, 0, 0, null, null, null, wceVar8, 48, 1020);
                    evg evgVar = evg.t;
                    yy1 yy1Var = az1Var instanceof yy1 ? (yy1) az1Var : null;
                    boolean z3 = yy1Var != null ? yy1Var.d : false;
                    boolean zH2 = wceVar8.h(function3);
                    Object objO5 = wceVar8.o0();
                    if (zH2 || objO5 == pk5Var) {
                        objO5 = new k5a(function3, (byte) 14);
                        wceVar8.R0(objO5);
                    }
                    evgVar.j(z3, (Function1) objO5, null, wceVar8, 0, 4);
                    wceVar8.w(true);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                os1 os1Var = (os1) obj5;
                Function1 function4 = (Function1) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    vlf.u.J(new apy("Date source"), null, null, null, null, 0, 0, null, null, null, wceVar9, 0, 1022);
                    ja3 ja3Var2 = jy9.m;
                    vlf vlfVar = al6.i;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    idu iduVarA2 = hdu.a(vlfVar, ja3Var2, wceVar9, 54);
                    int iHashCode2 = Long.hashCode(wceVar9.T);
                    q2q q2qVarP2 = wceVar9.p();
                    o7l o7lVarF2 = e78.F(wceVar9, o7lVarE2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar2);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, iduVarA2, ik5.g);
                    h7z.f(wceVar9, q2qVarP2, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF2, ik5.d);
                    wceVar9.F0(106897978);
                    for (ls1 ls1Var : ls1.getEntries()) {
                        fb20 fb20Var = fb20.n;
                        boolean z4 = ls1Var == os1Var.b();
                        boolean zH3 = wceVar9.h(function4) | wceVar9.f(ls1Var.ordinal());
                        Object objO6 = wceVar9.o0();
                        if (zH3 || objO6 == pk5Var) {
                            objO6 = new y2e((byte) 24, (Object) ls1Var, function4);
                            wceVar9.R0(objO6);
                        }
                        fb20Var.u(z4, (Function0) objO6, null, false, null, null, false, szr.K(119779156, wceVar9, new pbf(ls1Var, b2)), wceVar9, 12582912, 124);
                    }
                    wceVar9.w(false);
                    wceVar9.w(true);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                pph pphVar = (pph) obj5;
                uhl uhlVar2 = (uhl) obj4;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    Object objO7 = wceVar10.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new dmf(uhlVar2, (byte) 7);
                        wceVar10.R0(objO7);
                    }
                    p9q.k(pphVar, (Function0) objO7, wceVar10, 48);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                efi efiVar = (efi) obj5;
                Function0 function5 = (Function0) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? ((wce) rk5Var10).h(s6wVar) : ((wce) rk5Var10).j(s6wVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar11 = (wce) rk5Var10;
                if (wceVar11.t0(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    u8o.o(efiVar, function5, null, wceVar11, 0);
                    boolean z5 = (iIntValue10 & 14) == 4 || ((iIntValue10 & 8) != 0 && wceVar11.j(s6wVar));
                    Object objO8 = wceVar11.o0();
                    if (z5 || objO8 == pk5Var) {
                        objO8 = new fc4(s6wVar, (byte) 5);
                        wceVar11.R0(objO8);
                    }
                    yg8.b(0, 1, wceVar11, (Function0) objO8, false);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                gz10 gz10Var = (gz10) obj5;
                Function1 function6 = (Function1) obj4;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar12 = (wce) rk5Var11;
                if (wceVar12.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(o7lVarE3, y29.G, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar12, 0);
                    int iHashCode3 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP3 = wceVar12.p();
                    o7l o7lVarF3 = e78.F(wceVar12, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, x05VarA, ik5.g);
                    h7z.f(wceVar12, q2qVarP3, ik5.f);
                    h7z.b(wceVar12, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar12, ik5.k);
                    h7z.f(wceVar12, o7lVarF3, ik5.d);
                    float f = y29.E;
                    e78.d(wceVar12, phw.g(l7lVar, f));
                    vlf.u.y(new bpy(R.string.menu_sort_by), null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar12, 24576, 0, 998);
                    e78.d(wceVar12, phw.g(l7lVar, f));
                    wceVar12.F0(-2137100957);
                    for (gz10 gz10Var2 : gz10.getEntries()) {
                        boolean z6 = gz10Var2 == gz10Var;
                        boolean zH4 = wceVar12.h(function6) | wceVar12.f(gz10Var2.ordinal());
                        Object objO9 = wceVar12.o0();
                        if (zH4 || objO9 == pk5Var) {
                            objO9 = new xfi(function6, gz10Var2, z ? (byte) 1 : (byte) 0);
                            wceVar12.R0(objO9);
                        }
                        zfx.b.getClass();
                        k4q.t(gz10Var2, z6, (Function0) objO9, ut3.H0(l7lVar, 0.0f, y29.A, 1), wceVar12, 0);
                    }
                    wceVar12.w(false);
                    zfx.b.getClass();
                    jwo.t(l7lVar, y29.G, wceVar12, true);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                vli vliVar = (vli) obj5;
                Function0 function7 = (Function0) obj4;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((iwh) obj).getClass();
                wce wceVar13 = (wce) rk5Var12;
                if (wceVar13.t0(1 & iIntValue12, (iIntValue12 & 17) != 16)) {
                    tb20.r(vliVar, function7, null, wceVar13, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 13:
                vli vliVar2 = (vli) obj5;
                Function1 function8 = (Function1) obj4;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar14 = (wce) rk5Var13;
                if (wceVar14.t0(1 & iIntValue13, (iIntValue13 & 17) != 16)) {
                    cb60.k(vliVar2, function8, null, wceVar14, 0);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 14:
                x8g x8gVar = (x8g) obj5;
                bpy bpyVar = (bpy) obj4;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar15 = (wce) rk5Var14;
                if (wceVar15.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    ja3 ja3Var3 = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA3 = hdu.a(new j42(y29.D, true, new b31((byte) 25)), ja3Var3, wceVar15, 48);
                    int iHashCode4 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP4 = wceVar15.p();
                    o7l o7lVarF4 = e78.F(wceVar15, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar4);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, iduVarA3, ik5.g);
                    h7z.f(wceVar15, q2qVarP4, ik5.f);
                    h7z.b(wceVar15, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar15, ik5.k);
                    h7z.f(wceVar15, o7lVarF4, ik5.d);
                    ofj ofjVar2 = ofj.p;
                    m8g m8gVar = m8g.Small;
                    ofjVar2.o(x8gVar, null, null, m8gVar, null, wceVar15, 3120, 20);
                    vlf.u.y(bpyVar, new uvh(1.0f, true), new uhy(5), null, riy.Size200, null, null, 0, 0, null, wceVar15, 24576, 0, 1000);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    ofjVar2.o(bx8.k, null, null, m8gVar, null, wceVar15, 3120, 20);
                    wceVar15.w(true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 15:
                yt20 yt20Var = (yt20) obj5;
                o7l o7lVar = (o7l) obj4;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar16 = (wce) rk5Var15;
                if (wceVar16.t0(1 & iIntValue15, (iIntValue15 & 17) != 16)) {
                    r9j.c(yt20Var, o7lVar, wceVar16, 0, 0);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 16:
                Integer num = (Integer) obj5;
                bpy bpyVar2 = (bpy) obj4;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar17 = (wce) rk5Var16;
                if (wceVar17.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    idu iduVarA4 = hdu.a(al6.h, jy9.m, wceVar17, 54);
                    int iHashCode5 = Long.hashCode(wceVar17.T);
                    q2q q2qVarP5 = wceVar17.p();
                    o7l o7lVarF5 = e78.F(wceVar17, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar5 = ik5.b;
                    wceVar17.J0();
                    if (wceVar17.S) {
                        wceVar17.o(vuhVar5);
                    } else {
                        wceVar17.U0();
                    }
                    h7z.f(wceVar17, iduVarA4, ik5.g);
                    h7z.f(wceVar17, q2qVarP5, ik5.f);
                    h7z.b(wceVar17, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar17, ik5.k);
                    h7z.f(wceVar17, o7lVarF5, ik5.d);
                    if (num == null) {
                        wceVar17.F0(-199438315);
                        wceVar17.w(false);
                    } else {
                        wceVar17.F0(-199438314);
                        oo3.h(cn3.o0(num.intValue(), wceVar17, 0), null, null, null, null, 0.0f, null, wceVar17, 56, 124);
                        wceVar17.w(false);
                    }
                    vlf vlfVar2 = vlf.u;
                    uvh uvhVar = new uvh(1.0f, true);
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar2.I(bpyVar2, uvhVar, new uhy(3), e19.d, uiyVar, 0, 0, null, null, null, wceVar17, 24576, 0, 992);
                    wceVar17.w(true);
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            case 17:
                rek rekVar = (rek) obj5;
                vie vieVar = (vie) obj4;
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((gik) obj).getClass();
                wce wceVar18 = (wce) rk5Var17;
                if (wceVar18.t0(1 & iIntValue17, (iIntValue17 & 17) != 16)) {
                    CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(tsi.R(vieVar)).build();
                    cameraOptionsBuild.getClass();
                    rek.e(rekVar, cameraOptionsBuild, null, 6);
                    IconImage iconImageG = wv7.G(Integer.valueOf(R.drawable.map_pin_trail_route_round_selected), cn3.o0(R.drawable.map_pin_trail_route_round_selected, wceVar18, 0), wceVar18);
                    Point pointR = tsi.R(vieVar);
                    wceVar18.G0(593153859);
                    wceVar18.G0(-492369756);
                    Object objO10 = wceVar18.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new hsq();
                        wceVar18.R0(objO10);
                    }
                    wceVar18.w(false);
                    hsq hsqVar = (hsq) objO10;
                    ((nqw) hsqVar.c).setValue(iconImageG);
                    p2j.o(pointR, hsqVar, wceVar18, 8);
                    wceVar18.w(false);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 18:
                Function1 function9 = (Function1) obj5;
                lsk lskVar = (lsk) obj4;
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar19 = (wce) rk5Var18;
                if (wceVar19.t0(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    wj wjVar = new wj((byte) 7);
                    boolean zH5 = wceVar19.h(function9);
                    Object objO11 = wceVar19.o0();
                    Object obj8 = objO11;
                    if (zH5 || objO11 == pk5Var) {
                        k5a k5aVar = new k5a(function9, (byte) 21);
                        wceVar19.R0(k5aVar);
                        obj8 = k5aVar;
                    }
                    foj fojVarT = nh60.t(wjVar, (Function1) obj8, wceVar19, 0);
                    vlf vlfVar3 = vlf.u;
                    vlfVar3.I(new apy("Copies each picked video into filesDir/review-videos and reads it with MediaMetadataRetriever; copies each picked image into cacheDir/metadata-toolbox and reads it with ExifInterface. Check the authority line: only a media/external Uri can be asked for its original, and everything else comes back location-redacted. The two buttons below reach the same photo through different authorities, so pick one image with each to compare."), null, null, null, uiy.Size50, 0, 0, null, null, null, wceVar19, 24576, 0, 1006);
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Pick media (GET_CONTENT, images + video)");
                    boolean zJ4 = wceVar19.j(fojVarT);
                    Object objO12 = wceVar19.o0();
                    Object obj9 = objO12;
                    if (zJ4 || objO12 == pk5Var) {
                        jsk jskVar = new jsk(fojVarT, (byte) 0);
                        wceVar19.R0(jskVar);
                        obj9 = jskVar;
                    }
                    jy9Var.E(apyVar, null, (Function0) obj9, o7lVarE4, null, false, false, null, null, 0, 0, wceVar19, 3120, 4080);
                    o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                    apy apyVar2 = new apy("Pick images (ACTION_PICK, MediaStore)");
                    boolean zJ5 = wceVar19.j(fojVarT);
                    Object objO13 = wceVar19.o0();
                    Object obj10 = objO13;
                    if (zJ5 || objO13 == pk5Var) {
                        jsk jskVar2 = new jsk(fojVarT, (byte) 1);
                        wceVar19.R0(jskVar2);
                        obj10 = jskVar2;
                    }
                    jy9Var.y(apyVar2, null, (Function0) obj10, o7lVarE5, null, false, false, null, null, 0, 0, wceVar19, 3120, 4080);
                    o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                    apy apyVar3 = new apy(d6e.h(lskVar.a().size(), "Delete copies from this session (", ")"));
                    boolean zH6 = wceVar19.h(function9);
                    Object objO14 = wceVar19.o0();
                    Object obj11 = objO14;
                    if (zH6 || objO14 == pk5Var) {
                        ksk kskVar = new ksk(function9, z ? (byte) 1 : (byte) 0);
                        wceVar19.R0(kskVar);
                        obj11 = kskVar;
                    }
                    jy9Var.y(apyVar3, null, (Function0) obj11, o7lVarE6, null, false, false, null, null, 0, 0, wceVar19, 3120, 4080);
                    if (lskVar.a) {
                        vlfVar3.I(jg3.d(wceVar19, -1926585574, "Copying and reading metadata..."), null, null, null, null, 0, 0, null, null, null, wceVar19, 0, 0, 1022);
                        wceVar19.w(false);
                    } else {
                        wceVar19.F0(-1926491396);
                        wceVar19.w(false);
                    }
                    for (oqk oqkVar : lskVar.b) {
                        jy9.t.D(null, null, 0.0f, wceVar19, 0, 7);
                        x9j.m(oqkVar, wceVar19, 0);
                    }
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 19:
                return a(obj, obj2, obj3);
            case 20:
                return b(obj, obj2, obj3);
            case 21:
                return c(obj, obj2, obj3);
            case 22:
                return e(obj, obj2, obj3);
            case 23:
                return f(obj, obj2, obj3);
            case 24:
                return g(obj, obj2, obj3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return h(obj, obj2, obj3);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return i(obj, obj2, obj3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return j(obj, obj2, obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return k(obj, obj2, obj3);
            default:
                o7l o7lVar2 = (o7l) obj5;
                qtn qtnVar = (qtn) obj4;
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar20 = (wce) rk5Var19;
                if (wceVar20.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    zfx.b.getClass();
                    o7l o7lVarH1 = ut3.H0(o7lVar2, y29.G, 0.0f, 2);
                    Object objO15 = wceVar20.o0();
                    if (objO15 == pk5Var) {
                        objO15 = new s2n((byte) 9);
                        wceVar20.R0(objO15);
                    }
                    o7l o7lVarC = yhv.c(o7lVarH1, true, (Function1) objO15);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar20, 48);
                    int iHashCode6 = Long.hashCode(wceVar20.T);
                    q2q q2qVarP6 = wceVar20.p();
                    o7l o7lVarF6 = e78.F(wceVar20, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar6 = ik5.b;
                    wceVar20.J0();
                    if (wceVar20.S) {
                        wceVar20.o(vuhVar6);
                    } else {
                        wceVar20.U0();
                    }
                    h7z.f(wceVar20, x05VarA2, ik5.g);
                    h7z.f(wceVar20, q2qVarP6, ik5.f);
                    h7z.b(wceVar20, Integer.valueOf(iHashCode6), ik5.j);
                    h7z.e(wceVar20, ik5.k);
                    h7z.f(wceVar20, o7lVarF6, ik5.d);
                    iaj.x(qtnVar.b, qtnVar.c, qtnVar.d, wceVar20, 0);
                    e78.d(wceVar20, phw.g(l7lVar, y29.E));
                    vlf vlfVar4 = vlf.u;
                    vlfVar4.y(dpy.f(qtnVar.e), null, null, null, riy.Size500, null, null, 0, 0, null, wceVar20, 24576, 0, 1006);
                    e78.d(wceVar20, phw.g(l7lVar, y29.A));
                    String str = qtnVar.f;
                    if (str == null) {
                        wceVar20.F0(-1059092065);
                        wceVar20.w(false);
                    } else {
                        vlfVar4.t(jg3.d(wceVar20, -1059092064, str), uiy.Size200, null, false, null, null, null, o29.d, null, null, 0, 0, null, 0, wceVar20, 48, 0, 32508);
                        wceVar20.w(false);
                    }
                    wceVar20.w(true);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ sbe(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
