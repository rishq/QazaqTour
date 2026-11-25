package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ecn implements p73 {
    public static final ecn h = new ecn(new nyi(), false, false, false, false, fbn.a);
    public final qyi b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final hbn g;

    public ecn(qyi qyiVar, boolean z, boolean z2, boolean z3, boolean z4, hbn hbnVar) {
        this.b = qyiVar;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = hbnVar;
    }

    public static ecn c(ecn ecnVar, qyi qyiVar, boolean z, boolean z2, boolean z3, boolean z4, hbn hbnVar, int i) {
        if ((i & 1) != 0) {
            qyiVar = ecnVar.b;
        }
        qyi qyiVar2 = qyiVar;
        if ((i & 2) != 0) {
            z = ecnVar.c;
        }
        boolean z5 = z;
        if ((i & 4) != 0) {
            z2 = ecnVar.d;
        }
        boolean z6 = z2;
        if ((i & 8) != 0) {
            z3 = ecnVar.e;
        }
        boolean z7 = z3;
        if ((i & 16) != 0) {
            z4 = ecnVar.f;
        }
        boolean z8 = z4;
        if ((i & 32) != 0) {
            hbnVar = ecnVar.g;
        }
        return new ecn(qyiVar2, z5, z6, z7, z8, hbnVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ecn)) {
            return false;
        }
        ecn ecnVar = (ecn) obj;
        return this.b.equals(ecnVar.b) && this.c == ecnVar.c && this.d == ecnVar.d && this.e == ecnVar.e && this.f == ecnVar.f && this.g.equals(ecnVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b(this.b.hashCode() * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationSettingsViewState(notificationSubscriptions=");
        sb.append(this.b);
        sb.append(", showNotificationsDisabledAlert=");
        sb.append(this.c);
        sb.append(", areAllNotificationChannelsEnabled=");
        cy3.r(", showPermitAvailability=", ", isPermitAvailabilityEnabled=", sb, this.d, this.e);
        sb.append(this.f);
        sb.append(", error=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
