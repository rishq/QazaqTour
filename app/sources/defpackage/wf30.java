package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wf30 {
    public final ni30 a;
    public final String b;

    public wf30(ni30 ni30Var, String str) {
        ni30Var.getClass();
        this.a = ni30Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf30)) {
            return false;
        }
        wf30 wf30Var = (wf30) obj;
        return this.a == wf30Var.a && this.b.equals(wf30Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingShutDown(reason=" + this.a + ", details=" + this.b + ")";
    }
}
