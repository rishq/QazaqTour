package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fl7 extends gl7 {
    public static final fl7 f;

    static {
        mx8 mx8Var = mx8.a;
        f = new fl7("too_far_from_handle_error", ax8.D, null, new bpy(R.string.custom_routes_free_draw_toast_distance_exceeded), true, 0);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof fl7);
    }

    public final int hashCode() {
        return 1761075012;
    }

    public final String toString() {
        return "TooFarFromHandleError";
    }
}
