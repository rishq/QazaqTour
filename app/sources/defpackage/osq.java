package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Losq;", "Lw7l;", "Lpsq;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class osq extends w7l {
    public final f81 c;

    public osq(f81 f81Var) {
        this.c = f81Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof osq) && this.c.equals(((osq) obj).c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new psq(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("pointerHoverIcon");
        logVar.b().c(this.c, "icon");
        logVar.b().c(Boolean.FALSE, "overrideDescendants");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((psq) n7lVar).i1(this.c);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.c + ", overrideDescendants=false)";
    }
}
