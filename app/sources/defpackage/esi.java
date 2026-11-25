package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class esi extends hsi {
    public final tz6 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public esi(tz6 tz6Var) {
        mk0 mk0Var;
        tz6Var.getClass();
        int i = dsi.a[tz6Var.ordinal()];
        if (i == 1) {
            mk0Var = mk0.Exited;
        } else if (i == 2) {
            mk0Var = mk0.TurnOff;
        } else if (i == 3) {
            mk0Var = mk0.ShareActivityLink;
        } else {
            if (i != 4) {
                k530.a();
                throw null;
            }
            mk0Var = mk0.EstimatedEndTimeUpdated;
        }
        super(new vsi(mk0Var));
        this.b = tz6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof esi) && this.b == ((esi) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "LiveShareSettingsCtaTapped(ctaType=" + this.b + ")";
    }
}
