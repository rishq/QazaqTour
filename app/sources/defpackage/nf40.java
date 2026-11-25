package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nf40 implements jf40 {
    public static final Map e = eg4.Q(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    public final v740 b;
    public final pk40 c;
    public final vp40 d;

    public nf40(v740 v740Var, pk40 pk40Var, vp40 vp40Var) {
        this.b = v740Var;
        this.c = pk40Var;
        this.d = vp40Var;
    }

    @Override // defpackage.jf40
    public final /* bridge */ /* synthetic */ void f(Object obj, Map map) {
        gt40 gt40Var = (gt40) obj;
        int iIntValue = ((Integer) e.get((String) map.get("a"))).intValue();
        int i = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                v740 v740Var = this.b;
                if (!v740Var.b()) {
                    v740Var.a(null);
                    return;
                }
                pk40 pk40Var = this.c;
                if (iIntValue == 1) {
                    pk40Var.Z(map);
                    return;
                }
                if (iIntValue == 3) {
                    new qk40(gt40Var, map).g();
                    return;
                }
                if (iIntValue == 4) {
                    new jk40(gt40Var, map).i();
                    return;
                } else if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        pk40Var.Y(true);
                        return;
                    } else if (iIntValue != 7) {
                        zvz.V("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.d.e();
            return;
        }
        String str = (String) map.get("forceOrientation");
        boolean z = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if ("portrait".equalsIgnoreCase(str)) {
            i = 7;
        } else if (!"landscape".equalsIgnoreCase(str)) {
            i = z ? -1 : 14;
        }
        gt40Var.x(i);
    }
}
