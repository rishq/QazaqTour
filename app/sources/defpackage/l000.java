package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l000 implements q000 {
    public static final l000 a = new l000();
    public static final bpy b = new bpy(R.string.trail_details_button_text_customize_route);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof l000);
    }

    @Override // defpackage.q000
    public final bpy getText() {
        return b;
    }

    public final int hashCode() {
        return 1172945109;
    }

    public final String toString() {
        return "CustomizeRoute";
    }
}
