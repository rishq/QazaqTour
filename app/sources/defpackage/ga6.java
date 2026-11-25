package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ga6 implements ehj, uxm, h9c, o7t, c1g, yin, ga3, uvg, gw6 {
    public ga6(h2r h2rVar, g4y g4yVar, xg8 xg8Var) {
        h2rVar.getClass();
        g4yVar.getClass();
    }

    public static ii7 a() {
        jt7 jt7Var = jt7.RoutePreview;
        r57 r57Var = r57.a;
        ci7 ci7Var = new ci7(jt7Var, g(jt7Var, r57Var), r57Var);
        jt7 jt7Var2 = jt7.PhotoTour;
        return new ii7(isg.H(ci7Var, new ci7(jt7Var2, g(jt7Var2, r57Var), r57Var)));
    }

    public static sue c(Throwable th) {
        oue mueVar;
        Object fctVar;
        if (th instanceof ExecuteNetworkCall$ResponseFailureException) {
            if (((ExecuteNetworkCall$ResponseFailureException) th).b == 556) {
                mueVar = new mue(null, null, ir7.RoutingServiceTimeout);
            } else {
                try {
                    ect ectVar = gct.c;
                    String str = ((ExecuteNetworkCall$ResponseFailureException) th).d;
                    if (str != null) {
                        t8h t8hVar = u8h.d;
                        t8hVar.getClass();
                        dua duaVar = (dua) t8hVar.b(dua.Companion.serializer(), str);
                        String str2 = duaVar.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = duaVar.d;
                        hr7 hr7Var = ir7.Companion;
                        String str4 = duaVar.e;
                        hr7Var.getClass();
                        fctVar = new mue(str2, str3, hr7.a(str4));
                    } else {
                        oue.a.getClass();
                        fctVar = kue.b;
                    }
                } catch (Throwable th2) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th2);
                }
                if (gct.b(fctVar) == null) {
                    mueVar = (oue) fctVar;
                } else {
                    oue.a.getClass();
                    mueVar = kue.b;
                }
            }
        } else if (th instanceof NetworkDisconnectedException) {
            mueVar = lue.b;
        } else {
            oue.a.getClass();
            mueVar = kue.b;
        }
        return new sue(mueVar, th);
    }

    public static q57 g(jt7 jt7Var, v57 v57Var) {
        ax8 ax8Var = ax8.o;
        hx8 hx8Var = hx8.g;
        int i = cu7.a[jt7Var.ordinal()];
        u57 u57Var = u57.a;
        s57 s57Var = s57.a;
        t57 t57Var = t57.a;
        r57 r57Var = r57.a;
        if (i == 1) {
            if (v57Var.equals(t57Var) || v57Var.equals(r57Var)) {
                mx8 mx8Var = mx8.a;
                return new q57(ax8Var, new bpy(R.string.custom_routes_route_card_preview_empty_title), new bpy(R.string.custom_routes_route_card_preview_empty_description));
            }
            if (v57Var.equals(s57Var)) {
                mx8 mx8Var2 = mx8.a;
                return new q57(ax8Var, new bpy(R.string.custom_routes_route_card_preview_failed_to_load_title), new bpy(R.string.custom_routes_route_card_preview_failed_to_load_description));
            }
            if (v57Var.equals(u57Var)) {
                mx8 mx8Var3 = mx8.a;
                return new q57(ax8Var, new bpy(R.string.custom_routes_route_card_preview_offline_title), new bpy(R.string.custom_routes_route_card_preview_offline_description));
            }
            k530.a();
            return null;
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        if (v57Var.equals(r57Var)) {
            mx8 mx8Var4 = mx8.a;
            return new q57(hx8Var, new bpy(R.string.custom_routes_route_card_photo_tour_empty_title), new bpy(R.string.custom_routes_route_card_photo_tour_empty_description));
        }
        if (v57Var.equals(t57Var)) {
            mx8 mx8Var5 = mx8.a;
            return new q57(hx8Var, new bpy(R.string.custom_routes_route_card_photo_tour_no_photos_available_title), new bpy(R.string.custom_routes_route_card_photo_tour_no_photos_available_description));
        }
        if (v57Var.equals(s57Var)) {
            mx8 mx8Var6 = mx8.a;
            return new q57(hx8Var, new bpy(R.string.custom_routes_route_card_photo_tour_failed_to_load_title), new bpy(R.string.custom_routes_route_card_photo_tour_failed_to_load_description));
        }
        if (v57Var.equals(u57Var)) {
            mx8 mx8Var7 = mx8.a;
            return new q57(hx8Var, new bpy(R.string.custom_routes_route_card_photo_tour_offline_title), new bpy(R.string.custom_routes_route_card_photo_tour_offline_description));
        }
        k530.a();
        return null;
    }

    public static ExploreHeaderViewState h(ExploreHeaderViewState exploreHeaderViewState, boolean z) {
        exploreHeaderViewState.getClass();
        return ExploreHeaderViewState.c(exploreHeaderViewState, null, z, 0, false, false, 0.0f, false, null, 253);
    }

    public static y8p i(y8p y8pVar, v7p v7pVar) {
        y8pVar.getClass();
        return y8p.c(y8pVar, 0L, null, null, null, null, v7pVar, false, 191);
    }

    public static ExploreHeaderViewState l(ExploreHeaderViewState exploreHeaderViewState, String str) {
        exploreHeaderViewState.getClass();
        str.getClass();
        return ExploreHeaderViewState.c(exploreHeaderViewState, str, false, 0, false, false, 0.0f, false, null, 254);
    }

    public static y8p m(y8p y8pVar, List list, boolean z) {
        y8pVar.getClass();
        list.getClass();
        return y8p.c(y8pVar, 0L, null, null, null, isg.c0(list), null, z, 79);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        g36 g36Var = (g36) obj2;
        ((Number) obj).longValue();
        return g36Var;
    }

    @Override // defpackage.h9c
    public void b(Object obj) {
        ((List) obj).clear();
    }

    @Override // defpackage.ehj
    public ugj build() {
        return ep8.a;
    }

    @Override // defpackage.yin
    public bjn call() {
        return new ejn();
    }

    @Override // defpackage.uxm
    public boolean e() {
        return true;
    }

    @Override // defpackage.c1g
    public String f() {
        return null;
    }

    @Override // defpackage.c1g
    public void k(sxs sxsVar) {
        sxsVar.invoke();
    }

    @Override // defpackage.c1g
    public String r() {
        return null;
    }

    @Override // defpackage.c1g
    public String t() {
        return null;
    }

    @Override // defpackage.c1g
    public String v() {
        return null;
    }

    public /* synthetic */ ga6() {
    }

    @Override // defpackage.uxm
    public void shutdown() {
    }

    @Override // defpackage.ehj
    public ehj d(String str) {
        return this;
    }

    @Override // defpackage.c1g
    public void j(String str) {
    }

    @Override // defpackage.c1g
    public void n(String str) {
    }

    @Override // defpackage.c1g
    public void setJavaScriptPatchNumber(String str) {
    }

    @Override // defpackage.c1g
    public void w(String str) {
    }
}
