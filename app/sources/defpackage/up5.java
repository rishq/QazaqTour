package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class up5 extends zp5 {
    public final i1r k;

    public up5(i1r i1rVar) {
        super(new bpy(R.string.map_layer_menu_option_extra_community_heatmap_title), new bpy(R.string.map_layer_menu_option_extra_community_heatmap_subtitle), qlo.HeatmapOverlay, 2131232533, new bpy(R.string.map_detail_trail_heatmaps_name), true, true, i1rVar, 0);
        this.k = i1rVar;
    }

    @Override // defpackage.zp5, defpackage.w23
    public final i1r c() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof up5) && this.k == ((up5) obj).k;
    }

    public final int hashCode() {
        i1r i1rVar = this.k;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "Heatmaps(premiumBadge=" + this.k + ")";
    }
}
