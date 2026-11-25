package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jur implements mur {
    public static final jur a = new jur();

    @Override // defpackage.mur
    public final int a() {
        return R.raw.custom_routes_quick_action_menu_cta_tapped;
    }

    @Override // defpackage.our
    public final int b() {
        return R.string.accessibility_custom_routes_quick_action_menu_button_close_onclicklabel;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof jur);
    }

    public final int hashCode() {
        return 594075023;
    }

    public final String toString() {
        return "CloseMenu";
    }
}
