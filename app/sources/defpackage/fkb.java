package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fkb implements ikb {
    public final boolean b;

    public fkb(boolean z) {
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fkb) && this.b == ((fkb) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) * 31;
    }

    public final String toString() {
        return rr4.n("BaseUserEmpty(canRequestUpsellReminder=", ", userTierBadge=null)", this.b);
    }
}
