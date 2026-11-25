package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sxj implements zxj {
    public final boolean a;
    public final i43 b;
    public final MapPageContext c;
    public final MapOptionsArgs.InitialTab d;

    public sxj(boolean z, i43 i43Var, MapPageContext mapPageContext, MapOptionsArgs.InitialTab initialTab) {
        i43Var.getClass();
        mapPageContext.getClass();
        this.a = z;
        this.b = i43Var;
        this.c = mapPageContext;
        this.d = initialTab;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sxj)) {
            return false;
        }
        sxj sxjVar = (sxj) obj;
        return this.a == sxjVar.a && this.b == sxjVar.b && this.c == sxjVar.c && this.d == sxjVar.d;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31;
        MapOptionsArgs.InitialTab initialTab = this.d;
        return iHashCode + (initialTab == null ? 0 : initialTab.hashCode());
    }

    public final String toString() {
        return "OnShowMapOptionsEvent(is3dTerrainAvailableOnAnyMapLayer=" + this.a + ", baseLayerType=" + this.b + ", mapPageContext=" + this.c + ", initialTab=" + this.d + ")";
    }
}
