package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l5u implements n5u {
    public static final l5u a = new l5u();
    public static final bpy b = new bpy(R.string.custom_routes_split_method_equally_title);

    @Override // defpackage.n5u
    public final boolean a() {
        return false;
    }

    @Override // defpackage.n5u
    public final int b() {
        return 1;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof l5u);
    }

    @Override // defpackage.n5u
    public final cpy getDescription() {
        return null;
    }

    @Override // defpackage.n5u
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return -662384048;
    }

    public final String toString() {
        return "SplitEqually";
    }
}
