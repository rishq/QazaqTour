package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vp5 extends zp5 {
    public final i1r k;

    public vp5(i1r i1rVar) {
        super(new bpy(R.string.map_detail_tile_precipitation_name), new bpy(R.string.map_layer_menu_option_conditions_precipitation_subtitle), qlo.PrecipitationOverlay, 2131232536, new bpy(R.string.map_layer_menu_tab_title_conditions), i1rVar, 1, 128);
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
        return (obj instanceof vp5) && this.k == ((vp5) obj).k;
    }

    public final int hashCode() {
        i1r i1rVar = this.k;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "Precipitation(premiumBadge=" + this.k + ")";
    }
}
