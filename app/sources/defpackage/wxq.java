package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wxq {
    public final tfg a;
    public final List b;
    public final vxq c;
    public final efo d;

    public wxq(tfg tfgVar, List list, vxq vxqVar, efo efoVar) {
        list.getClass();
        vxqVar.getClass();
        this.a = tfgVar;
        this.b = list;
        this.c = vxqVar;
        this.d = efoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wxq)) {
            return false;
        }
        wxq wxqVar = (wxq) obj;
        return this.a.equals(wxqVar.a) && Intrinsics.f(this.b, wxqVar.b) && Intrinsics.f(this.c, wxqVar.c) && this.d.equals(wxqVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.b(this.a.b.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "PreStartRouteControlsViewState(visibleOptions=" + this.a + ", overflowMenuItems=" + this.b + ", primaryButton=" + this.c + ", moreButton=" + this.d + ")";
    }
}
