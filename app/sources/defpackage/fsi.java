package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fsi extends hsi {
    public final boolean b;

    public fsi(boolean z) {
        super(new cxi(z ? mk0.ConfirmTurnOff : mk0.CancelTurnOff));
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fsi) && this.b == ((fsi) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("LiveShareTurnOffDialogCtaTapped(confirmed=", ")", this.b);
    }
}
