package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class igj extends o7 {
    public static final igj c = new igj((byte) 5);
    public static final z4r d;

    static {
        bpy bpyVar = new bpy(R.string.observation_logbook_welcome_identify_cta);
        bpy bpyVar2 = new bpy(R.string.observation_camera_entry_click_action);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        d = new z4r(bpyVar, bpyVar2, gx8.j, false, true);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof igj);
    }

    public final int hashCode() {
        return 319750468;
    }

    @Override // defpackage.o7
    public final o7v m() {
        return null;
    }

    public final String toString() {
        return "PeakIntro";
    }
}
