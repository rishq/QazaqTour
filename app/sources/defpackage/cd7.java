package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cd7 implements dd7 {
    public static final cd7 a = new cd7();
    public static final bpy b = new bpy(R.string.custom_routes_menu_handle_unlink_from_previous);
    public static final fx8 c;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        c = fx8.s;
    }

    @Override // defpackage.ed7
    public final x8g a() {
        return c;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof cd7);
    }

    @Override // defpackage.ed7
    public final cpy getText() {
        return b;
    }

    public final int hashCode() {
        return 1589014158;
    }

    public final String toString() {
        return "UnlinkFromPrevious";
    }
}
