package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class re7 {
    public final me7 a;
    public final boolean b;
    public final nl7 c;

    public re7(me7 me7Var, boolean z, nl7 nl7Var) {
        me7Var.getClass();
        nl7Var.getClass();
        this.a = me7Var;
        this.b = z;
        this.c = nl7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re7)) {
            return false;
        }
        re7 re7Var = (re7) obj;
        return this.a == re7Var.a && this.b == re7Var.b && this.c == re7Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CustomRouteEditorCTAViewState(buttonState=" + this.a + ", clickEnabled=" + this.b + ", type=" + this.c + ")";
    }
}
