package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fy60 {
    public static final fy60 d = new dd2().d();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ fy60(dd2 dd2Var) {
        this.a = dd2Var.a;
        this.b = dd2Var.b;
        this.c = dd2Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fy60.class != obj.getClass()) {
            return false;
        }
        fy60 fy60Var = (fy60) obj;
        return this.a == fy60Var.a && this.b == fy60Var.b && this.c == fy60Var.c;
    }

    public final int hashCode() {
        int i = (this.a ? 1 : 0) << 2;
        boolean z = this.b;
        return (z ? 1 : 0) + (z ? 1 : 0) + i + (this.c ? 1 : 0);
    }
}
