package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ow7 {
    public final ftr a;
    public final boolean b;

    public ow7(ftr ftrVar, boolean z) {
        this.a = ftrVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ow7) {
            ow7 ow7Var = (ow7) obj;
            if (ow7Var.a.equals(this.a) && ow7Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
