package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ra10 {
    public final ta10 a;
    public final wks b;

    public ra10(ta10 ta10Var, wks wksVar) {
        this.a = ta10Var;
        this.b = wksVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra10)) {
            return false;
        }
        ra10 ra10Var = (ra10) obj;
        return this.a.equals(ra10Var.a) && this.b.equals(ra10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UndoRedo(undoable=" + this.a + ", redoable=" + this.b + ")";
    }
}
