package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e600 extends f600 {
    public static final e600 f;

    static {
        bpy bpyVar = new bpy(R.string.trail_difficulty_strenuous);
        bpy bpyVar2 = new bpy(R.string.trail_difficulty_strenuous_description);
        mx8 mx8Var = zfx.a;
        tz8 tz8Var = tz8.d;
        zfx.a.getClass();
        mx8 mx8Var2 = mx8.a;
        f = new e600(7, bpyVar, bpyVar2, tz8Var, dx8.m);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof e600);
    }

    public final int hashCode() {
        return 1139917345;
    }

    public final String toString() {
        return "Strenuous";
    }
}
