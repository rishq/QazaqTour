package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Liuh;", "Lw7l;", "Lruh;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class iuh extends w7l {
    public final y3e c;

    public iuh(y3e y3eVar) {
        this.c = y3eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iuh) {
            return this.c == ((iuh) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ruh ruhVar = new ruh();
        ruhVar.p = this.c;
        return ruhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("layout");
        logVar.b().c(this.c, "measure");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((ruh) n7lVar).p = this.c;
    }
}
