package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class asi extends hsi {
    public final hti b;
    public final v1l c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    public asi(hti htiVar, v1l v1lVar, int i) {
        qk0 qk0Var;
        ql0 ql0Var;
        v1lVar.getClass();
        int i2 = zri.a[htiVar.ordinal()];
        if (i2 == 1) {
            qk0Var = qk0.CheckIn;
        } else {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            qk0Var = qk0.Cheers;
        }
        long j = i;
        int i3 = zri.b[v1lVar.ordinal()];
        if (i3 == 1) {
            ql0Var = ql0.InAppMessage;
        } else {
            if (i3 != 2) {
                k530.a();
                throw null;
            }
            ql0Var = ql0.PushNotification;
        }
        super(new tri(qk0Var, j, ql0Var));
        this.b = htiVar;
        this.c = v1lVar;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof asi)) {
            return false;
        }
        asi asiVar = (asi) obj;
        return this.b == asiVar.b && this.c == asiVar.c && this.d == asiVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LiveShareEngagementReceived(type=");
        sb.append(this.b);
        sb.append(", delivery=");
        sb.append(this.c);
        sb.append(", numContacts=");
        return d6e.q(sb, ")", this.d);
    }
}
