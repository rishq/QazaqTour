package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qu7 {
    public static final qu7 c = new qu7(0);
    public final int a;
    public final tfg b = isg.H(new mbv(new bpy(R.string.custom_routes_free_draw_toggle_tap)), new mbv(new bpy(R.string.custom_routes_free_draw_toggle_draw)));

    public qu7(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qu7) && this.a == ((qu7) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "CustomRoutesEditorPathDrawToggleViewState(selectedSegmentIndex=", ")");
    }
}
