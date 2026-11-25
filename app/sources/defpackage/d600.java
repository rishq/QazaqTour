package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d600 extends f600 {
    public static final d600 f;

    static {
        bpy bpyVar = new bpy(R.string.trail_difficulty_medium);
        bpy bpyVar2 = new bpy(R.string.trail_difficulty_medium_description);
        mx8 mx8Var = zfx.a;
        sz8 sz8Var = sz8.d;
        zfx.a.getClass();
        mx8 mx8Var2 = mx8.a;
        f = new d600(3, bpyVar, bpyVar2, sz8Var, dx8.l);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof d600);
    }

    public final int hashCode() {
        return 258984276;
    }

    public final String toString() {
        return "Moderate";
    }
}
