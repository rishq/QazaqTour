package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qnn implements snn {
    public static final qnn a = new qnn();
    public static final bpy b = new bpy(R.string.observation_error_timeout_title);
    public static final bpy c = new bpy(R.string.observation_error_timeout_subtitle);
    public static final onn d = new onn(null, new bpy(R.string.observation_save_to_logbook_cta));

    @Override // defpackage.snn
    public final bpy a() {
        return c;
    }

    @Override // defpackage.snn
    public final onn b() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof qnn);
    }

    @Override // defpackage.snn
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return -648822314;
    }

    public final String toString() {
        return "TimeoutNewObservation";
    }
}
