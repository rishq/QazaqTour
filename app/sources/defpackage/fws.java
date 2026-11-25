package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fws implements gws {
    public final voy a;
    public final ews b;

    public fws(voy voyVar, ews ewsVar) {
        this.a = voyVar;
        this.b = ewsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fws)) {
            return false;
        }
        fws fwsVar = (fws) obj;
        return this.a.equals(fwsVar.a) && this.b.equals(fwsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WithRenewalDeadline(subtitle=" + this.a + ", renewalReminder=" + this.b + ")";
    }
}
