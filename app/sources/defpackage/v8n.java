package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v8n {
    public final int a;
    public final lr10 b;

    public v8n(int i, lr10 lr10Var) {
        this.a = i;
        this.b = lr10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8n)) {
            return false;
        }
        v8n v8nVar = (v8n) obj;
        return this.a == v8nVar.a && this.b.equals(v8nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NotificationDetails(index=" + this.a + ", userConnection=" + this.b + ")";
    }
}
