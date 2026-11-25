package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b16 {
    public final ye0 a;
    public final we0 b;

    public b16(ye0 ye0Var, we0 we0Var) {
        ye0Var.getClass();
        we0Var.getClass();
        this.a = ye0Var;
        this.b = we0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b16)) {
            return false;
        }
        b16 b16Var = (b16) obj;
        return this.a == b16Var.a && this.b == b16Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(-1L) + u.b(jg3.b(jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, false), 31, false), 31, -1L);
    }

    public final String toString() {
        return "ConnectionIntegrationContext(contactSource=" + this.a + ", syncLocation=" + this.b + ", isDisconnected=false, isRefreshed=false, numContacts=-1, numRegisteredContacts=-1)";
    }
}
