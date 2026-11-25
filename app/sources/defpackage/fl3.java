package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lfl3;", "Lw7l;", "Lhl3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class fl3 extends w7l {
    public final gp c;

    public fl3(gp gpVar) {
        this.c = gpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fl3) {
            return this.c == ((fl3) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new hl3(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "requestRectangleBringIntoViewBridge";
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        hl3 hl3Var = (hl3) n7lVar;
        gp gpVar = this.c;
        hl3Var.p = gpVar;
        if (hl3Var.o) {
            gpVar.invoke(hl3Var.q);
        }
    }
}
