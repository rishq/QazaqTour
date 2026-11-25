package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r3i implements s3i {
    public final nnx a;
    public final q3i b;

    public r3i(nnx nnxVar, q3i q3iVar) {
        this.a = nnxVar;
        this.b = q3iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3i)) {
            return false;
        }
        r3i r3iVar = (r3i) obj;
        return this.a.equals(r3iVar.a) && this.b.equals(r3iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MemberMessaging(tier=" + this.a + ", content=" + this.b + ")";
    }
}
