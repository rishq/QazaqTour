package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sp5 extends zp5 {
    public final i1r k;

    public sp5(i1r i1rVar) {
        super(new bpy(R.string.map_layer_menu_option_fall_foliage_title), new bpy(R.string.map_layer_menu_option_fall_foliage_subtitle), qlo.FallFoliageOverlay, 2131232532, null, i1rVar, 5, 224);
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
        return (obj instanceof sp5) && this.k == ((sp5) obj).k;
    }

    public final int hashCode() {
        i1r i1rVar = this.k;
        if (i1rVar == null) {
            return 0;
        }
        return i1rVar.hashCode();
    }

    public final String toString() {
        return "FallFoliage(premiumBadge=" + this.k + ")";
    }
}
