package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pnn implements snn {
    public static final pnn a = new pnn();
    public static final bpy b = new bpy(R.string.observation_error_timeout_title);
    public static final bpy c = new bpy(R.string.observation_error_timeout_retry_subtitle);
    public static final onn d = new onn(null, new bpy(R.string.observation_retry));

    @Override // defpackage.snn
    public final bpy a() {
        return c;
    }

    @Override // defpackage.snn
    public final onn b() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof pnn);
    }

    @Override // defpackage.snn
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return -1033512841;
    }

    public final String toString() {
        return "TimeoutExistingObservation";
    }
}
