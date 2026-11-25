package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o3r extends zao {
    public final Object b;

    public o3r(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.zao
    public final Object a() {
        return this.b;
    }

    @Override // defpackage.zao
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o3r) {
            return this.b.equals(((o3r) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + 1502476572;
    }

    public final String toString() {
        return cy3.n(new StringBuilder("Optional.of("), ")", this.b);
    }
}
