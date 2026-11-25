package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kpl {
    public static final kpl d;
    public final t1m a;
    public final boolean b;
    public final wxq c;

    static {
        t1m t1mVar = t1m.PreStart;
        tfg tfgVarH = isg.H(new sxq[0]);
        y9a y9aVar = y9a.b;
        uxq uxqVar = new uxq();
        bpy bpyVar = new bpy(R.string.navigator_bottom_sheet_more);
        mx8 mx8Var = mx8.a;
        d = new kpl(t1mVar, false, new wxq(tfgVarH, y9aVar, uxqVar, new efo(bpyVar)));
    }

    public kpl(t1m t1mVar, boolean z, wxq wxqVar) {
        t1mVar.getClass();
        this.a = t1mVar;
        this.b = z;
        this.c = wxqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kpl)) {
            return false;
        }
        kpl kplVar = (kpl) obj;
        return this.a == kplVar.a && this.b == kplVar.b && this.c.equals(kplVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "NavigationActivationButtonsViewState(activationState=" + this.a + ", hasSelectedRoute=" + this.b + ", preStartRouteControlsViewState=" + this.c + ")";
    }
}
