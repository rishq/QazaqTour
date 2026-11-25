package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class opw implements yu9 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public opw(int i) {
        this.a = i;
    }

    @Override // defpackage.te1
    public final yd20 a(o210 o210Var) {
        return new ee20(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof opw) && ((opw) obj).a == this.a;
    }

    public final int f() {
        return this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
