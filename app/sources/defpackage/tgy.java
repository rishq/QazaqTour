package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tgy extends hoh {
    public final i1r j;

    public tgy(i1r i1rVar) {
        super(new bpy(R.string.map_layer_menu_option_slope_angle_title), new bpy(R.string.map_layer_menu_option_slope_angle_subtitle), qlo.SlopeAngleOverlay, 2131232539, new bpy(R.string.map_layer_menu_section_terrain), true, i1rVar, 2, (byte) 1);
        this.j = i1rVar;
    }

    @Override // defpackage.w23
    public final i1r c() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tgy) && this.j == ((tgy) obj).j;
    }

    public final int hashCode() {
        i1r i1rVar = this.j;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "SlopeAngle(premiumBadge=" + this.j + ")";
    }
}
