package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m000 implements q000 {
    public static final m000 a = new m000();
    public static final bpy b = new bpy(R.string.trail_details_button_directions_to_trailhead);

    @Override // defpackage.q000
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof m000);
    }

    @Override // defpackage.q000
    public final bpy getText() {
        return b;
    }

    public final int hashCode() {
        return 989092680;
    }

    public final String toString() {
        return "DirectionsToTrailhead";
    }
}
