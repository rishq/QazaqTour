package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ii7 {
    public static final ii7 b;
    public static final ii7 c;
    public final tfg a;

    static {
        jt7 jt7Var = jt7.RoutePreview;
        ai7 ai7Var = new ai7(jt7Var);
        jt7 jt7Var2 = jt7.PhotoTour;
        b = new ii7(isg.H(ai7Var, new ai7(jt7Var2)));
        c = new ii7(isg.H(new bi7(jt7Var), new bi7(jt7Var2)));
    }

    public ii7(tfg tfgVar) {
        this.a = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ii7) && this.a.equals(((ii7) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "CustomRouteEditorRouteCardsViewState(cards=", ")");
    }
}
