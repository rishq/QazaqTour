package defpackage;

import com.alltrails.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mlq {
    public final hz0 a;

    public mlq(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public static kp0 a(hqq hqqVar) {
        if (hqqVar instanceof zpq) {
            return kp0.ExploreMapDefaultState;
        }
        if (hqqVar instanceof aqq) {
            return kp0.ExploreMapPoiFocusedState;
        }
        if (hqqVar instanceof cqq) {
            return kp0.NavigatorMapArea;
        }
        if (hqqVar instanceof dqq) {
            return kp0.NavigatorMapDrawer;
        }
        if (hqqVar instanceof eqq) {
            return kp0.NavigatorMapPoiPill;
        }
        if (hqqVar instanceof fqq) {
            return kp0.NavigatorMapPolyline;
        }
        if (hqqVar instanceof gqq) {
            return kp0.TapAnywhereMenu;
        }
        if (hqqVar instanceof PoiSelectionSource$Navigator$DeepLink.PushNotification) {
            return kp0.PushNotificationAlert;
        }
        if (hqqVar instanceof PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage) {
            return kp0.TrailCardLinkBelowRouteCard;
        }
        k530.a();
        return null;
    }

    public final void b(long j, double d, x0 x0Var, Long l) {
        x0Var.getClass();
        this.a.b(new hro(Double.valueOf(d), (kp0) x0Var.c, Long.valueOf(j), op0.NavigatorMap, l != null ? String.valueOf(l.longValue()) : null));
    }
}
