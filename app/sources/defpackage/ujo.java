package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ujo {
    public static final Set a = w52.a0(new qlo[]{qlo.WaypointOverlay, qlo.YourWaypointsOverlay, qlo.LastSavedRouteOverlay});

    public static final sjo a(qlo qloVar) {
        switch (tjo.a[qloVar.ordinal()]) {
            case 1:
                return blo.d;
            case 2:
                return blo.f;
            case 3:
                return blo.e;
            case 4:
                return blo.a;
            case 5:
                return blo.b;
            case 6:
                return blo.c;
            case 7:
                return blo.i;
            case 8:
                return blo.h;
            case 9:
                return blo.g;
            case 10:
                return blo.j;
            case 11:
            case 12:
                return njo.a;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                return mjo.a;
            case 24:
                k530.f("LegacyHeatmapOverlay is not a menu-relevant overlay");
                return null;
            default:
                k530.a();
                return null;
        }
    }
}
