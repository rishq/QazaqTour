package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jkb {
    public final z7b a;
    public final z7b b;
    public final z7b c;
    public final acb d;
    public final vi7 e;
    public final acb f;
    public final vi7 g;
    public final acb h;
    public final ybb i;
    public final z7b j;

    public jkb(z7b z7bVar, z7b z7bVar2, z7b z7bVar3, acb acbVar, vi7 vi7Var, acb acbVar2, vi7 vi7Var2, acb acbVar3, ybb ybbVar, z7b z7bVar4) {
        this.a = z7bVar;
        this.b = z7bVar2;
        this.c = z7bVar3;
        this.d = acbVar;
        this.e = vi7Var;
        this.f = acbVar2;
        this.g = vi7Var2;
        this.h = acbVar3;
        this.i = ybbVar;
        this.j = z7bVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jkb) {
            jkb jkbVar = (jkb) obj;
            if (this.a.equals(jkbVar.a) && this.b.equals(jkbVar.b) && this.c.equals(jkbVar.c) && this.d == jkbVar.d && this.e.equals(jkbVar.e) && this.f == jkbVar.f && this.g.equals(jkbVar.g) && this.h == jkbVar.h && this.i == jkbVar.i && this.j.equals(jkbVar.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreOverlayStackCallbacks(onShowOfflineMapsUpsell=" + this.a + ", onNavigateToDownloads=" + this.b + ", onGetSearchOrigin=" + this.c + ", onClearFocusState=" + this.d + ", onAppliedFilterChipClearClick=" + this.e + ", onGetAreaBoundsWithInsets=" + this.f + ", onSortOptionClick=" + this.g + ", onSortSheetView=" + this.h + ", onFilterSheetViewModelChange=" + this.i + ", onLocationPermissionRequest=" + this.j + ")";
    }
}
