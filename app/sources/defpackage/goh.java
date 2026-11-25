package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class goh extends hoh {
    public final i1r j;

    public goh(i1r i1rVar) {
        super(new bpy(R.string.map_layer_menu_option_land_boundaries_title), new bpy(R.string.map_layer_menu_option_land_boundaries_subtitle), qlo.LandBoundariesOverlay, 2131232538, new bpy(R.string.map_layer_menu_section_land_boundaries), true, i1rVar, 1, (byte) 0);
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
        return (obj instanceof goh) && this.j == ((goh) obj).j;
    }

    public final int hashCode() {
        i1r i1rVar = this.j;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "PublicLands(premiumBadge=" + this.j + ")";
    }
}
