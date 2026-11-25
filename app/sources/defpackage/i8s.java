package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i8s implements m8s {
    public static final i8s a = new i8s();
    public static final ris b = ris.Medium;
    public static final bpy c = new bpy(R.string.turn_by_turn_banner_auto_pause);

    @Override // defpackage.m8s
    public final cpy a() {
        return c;
    }

    @Override // defpackage.m8s
    public final ris b() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof i8s);
    }

    public final int hashCode() {
        return -2083436397;
    }

    public final String toString() {
        return "AutoPaused";
    }
}
