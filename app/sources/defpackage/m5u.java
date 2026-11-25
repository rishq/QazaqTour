package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m5u implements n5u {
    public static final m5u a = new m5u();
    public static final bpy b = new bpy(R.string.custom_routes_split_method_suggested_title);
    public static final bpy c = new bpy(R.string.custom_routes_suggested_split_includes_description);

    @Override // defpackage.n5u
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof m5u);
    }

    @Override // defpackage.n5u
    public final cpy getDescription() {
        return c;
    }

    @Override // defpackage.n5u
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return 1675955840;
    }

    public final String toString() {
        return "SuggestedSplit";
    }
}
