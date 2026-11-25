package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wri extends hsi {
    public final kua b;

    /* JADX WARN: Illegal instructions before constructor call */
    public wri(kua kuaVar) {
        sh0 sh0Var;
        kuaVar.getClass();
        int i = vri.a[kuaVar.ordinal()];
        if (i == 1) {
            sh0Var = sh0.LiveShareEndTime;
        } else if (i == 2) {
            sh0Var = sh0.LiveShareLinkExpired;
        } else if (i == 3) {
            sh0Var = sh0.LiveShareOfflineAlert;
        } else {
            if (i != 4) {
                k530.a();
                throw null;
            }
            sh0Var = sh0.LiveShareDeactivation;
        }
        super(new ata(sh0Var));
        this.b = kuaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wri) && this.b == ((wri) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ErrorAlertViewed(errorType=" + this.b + ")";
    }
}
