package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ljo00;", "Lw7l;", "Lno00;", "zoomable_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class jo00 extends w7l {
    public final gw7 c;
    public final f820 d;
    public final of30 e;

    public jo00(gw7 gw7Var, f820 f820Var, of30 of30Var) {
        gw7Var.getClass();
        this.c = gw7Var;
        this.d = f820Var;
        this.e = of30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jo00) {
            jo00 jo00Var = (jo00) obj;
            return Intrinsics.f(this.c, jo00Var.c) && this.d.equals(jo00Var.d) && this.e == jo00Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 31, false), 31, true);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new no00(this.c, this.d, this.e);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "transformable";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "state");
        v52Var.c(this.d, "canPan");
        v52Var.c(Boolean.TRUE, "enabled");
        v52Var.c(Boolean.FALSE, "lockRotationOnZoomPan");
        v52Var.c(this.e, "onTransformStopped");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        no00 no00Var = (no00) n7lVar;
        no00Var.getClass();
        no00Var.f1(this.c, this.d, this.e);
    }

    public final String toString() {
        return "TransformableElement(state=" + this.c + ", canPan=" + this.d + ", lockRotationOnZoomPan=false, enabled=true, onTransformStopped=" + this.e + ")";
    }
}
