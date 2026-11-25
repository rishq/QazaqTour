package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mcn {
    public final ocn a;
    public final boolean b;

    public mcn(ocn ocnVar, boolean z) {
        ocnVar.getClass();
        this.a = ocnVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mcn)) {
            return false;
        }
        mcn mcnVar = (mcn) obj;
        return this.a == mcnVar.a && this.b == mcnVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NotificationSubscription(type=" + this.a + ", enabled=" + this.b + ")";
    }
}
