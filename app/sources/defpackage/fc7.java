package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fc7 implements hc7 {
    public static final fc7 a = new fc7();
    public static final bpy b = new bpy(R.string.custom_routes_advanced_routing_menu_shorten_route);
    public static final cx8 c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = cx8.E;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof fc7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return -1319456540;
    }

    public final String toString() {
        return "ShortenRoute";
    }
}
