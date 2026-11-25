package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n000 implements q000 {
    public static final n000 a = new n000();
    public static final bpy b = new bpy(R.string.trail_details_link_driving_directions);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof n000);
    }

    @Override // defpackage.q000
    public final bpy getText() {
        return b;
    }

    public final int hashCode() {
        return -1552460660;
    }

    public final String toString() {
        return "DrivingDirections";
    }
}
