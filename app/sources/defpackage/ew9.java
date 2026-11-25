package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ew9 implements gw9 {
    public final int a;

    public /* synthetic */ ew9(int i) {
        this.a = i;
    }

    @Override // defpackage.gw9
    public final Object a() {
        return Integer.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ew9) {
            return this.a == ((ew9) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "ResId(id=", ")");
    }
}
