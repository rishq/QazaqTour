package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ltdy;", "Lw7l;", "Lxdy;", "zoomable_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class tdy extends w7l {
    public final of30 c;
    public final of30 d;
    public final zb10 e;
    public final gw7 f;

    public tdy(of30 of30Var, of30 of30Var2, zb10 zb10Var, gw7 gw7Var) {
        gw7Var.getClass();
        this.c = of30Var;
        this.d = of30Var2;
        this.e = zb10Var;
        this.f = gw7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tdy) {
            tdy tdyVar = (tdy) obj;
            if (this.c == tdyVar.c && this.d == tdyVar.d && this.e == tdyVar.e && Intrinsics.f(this.f, tdyVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 29791)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new xdy(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        xdy xdyVar = (xdy) n7lVar;
        xdyVar.getClass();
        xdyVar.f1(this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        return "TappableAndQuickZoomableElement(onPress=" + this.c + ", onTap=null, onLongPress=null, onDoubleTap=" + this.d + ", onQuickZoomStopped=" + this.e + ", transformableState=" + this.f + ", gesturesEnabled=true)";
    }
}
