package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k8s implements m8s {
    public static final k8s a = new k8s();
    public static final bpy b = new bpy(R.string.turn_by_turn_banner_off_route);

    @Override // defpackage.m8s
    public final cpy a() {
        return b;
    }

    @Override // defpackage.m8s
    public final ris b() {
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof k8s);
    }

    public final int hashCode() {
        return 1719436400;
    }

    public final String toString() {
        return "OffRoute";
    }
}
