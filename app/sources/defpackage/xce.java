package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xce implements yl5 {
    public final vl5 b;

    public xce(vl5 vl5Var) {
        this.b = vl5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xce) {
            return this.b.equals(((xce) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }
}
