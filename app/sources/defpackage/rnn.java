package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rnn implements snn {
    public static final rnn a = new rnn();
    public static final bpy b = new bpy(R.string.observation_error_unidentifiable_title);
    public static final bpy c = new bpy(R.string.observation_error_unidentifiable_subtitle);
    public static final onn d;

    static {
        bpy bpyVar = new bpy(R.string.observation_retake);
        mx8 mx8Var = mx8.a;
        d = new onn(gx8.j, bpyVar);
    }

    @Override // defpackage.snn
    public final bpy a() {
        return c;
    }

    @Override // defpackage.snn
    public final onn b() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rnn);
    }

    @Override // defpackage.snn
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return -1908121626;
    }

    public final String toString() {
        return "Unidentifiable";
    }
}
