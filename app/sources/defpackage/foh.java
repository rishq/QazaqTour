package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class foh extends hoh {
    public final i1r j;
    public final boolean k;

    public foh(i1r i1rVar, boolean z) {
        super(new bpy(R.string.map_layer_menu_option_private_lands_title), new bpy(R.string.map_layer_menu_option_private_lands_subtitle), qlo.PrivateLandsOverlay, 2131232537, new bpy(R.string.map_layer_menu_section_land_boundaries), z, i1rVar, 2, (byte) 0);
        this.j = i1rVar;
        this.k = z;
    }

    @Override // defpackage.w23
    public final i1r c() {
        return this.j;
    }

    @Override // defpackage.hoh, defpackage.w23
    public final boolean e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof foh)) {
            return false;
        }
        foh fohVar = (foh) obj;
        return this.j == fohVar.j && this.k == fohVar.k;
    }

    public final int hashCode() {
        i1r i1rVar = this.j;
        return Boolean.hashCode(this.k) + ((i1rVar == null ? 0 : i1rVar.hashCode()) * 31);
    }

    public final String toString() {
        return "PrivateLands(premiumBadge=" + this.j + ", showHeaderText=" + this.k + ")";
    }
}
