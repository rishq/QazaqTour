package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ltl extends oul {
    public static final ktl Companion = new ktl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(17))};
    public final ier b;

    public /* synthetic */ ltl(int i, ier ierVar) {
        if (1 == (i & 1)) {
            this.b = ierVar;
        } else {
            waj.j0(i, 1, jtl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ltl) && this.b == ((ltl) obj).b;
    }

    public final int hashCode() {
        ier ierVar = this.b;
        if (ierVar == null) {
            return 0;
        }
        return ierVar.hashCode();
    }

    public final String toString() {
        return "Settings(child=" + this.b + ")";
    }

    public ltl(ier ierVar) {
        this.b = ierVar;
    }
}
