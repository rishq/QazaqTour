package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class av4 implements lv4 {
    public final long a;
    public final long b;
    public final boolean c;

    public av4(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av4)) {
            return false;
        }
        av4 av4Var = (av4) obj;
        return l220.b(this.a, av4Var.a) && j220.b(this.b, av4Var.b) && this.c == av4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", rr4.w("LeaveList(listRemoteId=", l220.d(this.a), ", listLocalId=", j220.c(this.b), ", wasTransferred="), this.c);
    }
}
