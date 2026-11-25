package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lta implements ota {
    public static final lta a = new lta();
    public static final bpy b = new bpy(R.string.rei_connect_account_error_generic_title);
    public static final bpy c = new bpy(R.string.rei_connect_account_error_generic_message);
    public static final bpy d = new bpy(R.string.rei_connect_account_error_got_it);

    @Override // defpackage.ota
    public final bpy a() {
        return d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof lta);
    }

    @Override // defpackage.ota
    public final bpy getMessage() {
        return c;
    }

    @Override // defpackage.ota
    public final bpy getTitle() {
        return b;
    }

    public final int hashCode() {
        return 1019375372;
    }

    public final String toString() {
        return "GeneralError";
    }
}
