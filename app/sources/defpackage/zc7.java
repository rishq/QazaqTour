package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zc7 implements dd7 {
    public static final zc7 a = new zc7();
    public static final bpy b = new bpy(R.string.custom_routes_menu_handle_select_endpoint);
    public static final fx8 c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = fx8.h;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zc7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return 1141051307;
    }

    public final String toString() {
        return "SelectEndPoint";
    }
}
