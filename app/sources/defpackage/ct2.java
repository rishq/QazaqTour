package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ct2 extends z6c {
    public final y6c a;

    public ct2(bt2 bt2Var) {
        this.a = bt2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z6c)) {
            return false;
        }
        y6c y6cVar = this.a;
        ct2 ct2Var = (ct2) ((z6c) obj);
        if (y6cVar == null) {
            return ct2Var.a == null;
        }
        return y6cVar.equals(ct2Var.a);
    }

    public final int hashCode() {
        y6c y6cVar = this.a;
        return (y6cVar == null ? 0 : y6cVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + "}";
    }
}
