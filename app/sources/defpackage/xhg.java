package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class xhg implements lb10 {
    public static final whg Companion = new whg();
    public final double a;

    public /* synthetic */ xhg(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xhg) {
            return Double.compare(this.a, ((xhg) obj).a) == 0;
        }
        return false;
    }

    @Override // defpackage.lb10
    public final double f() {
        return this.a / 39.37007874d;
    }

    @Override // defpackage.lb10
    public final double getValue() {
        return this.a;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return this.a + " inches";
    }
}
