package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rw2 implements tw2 {
    public final int a;

    public /* synthetic */ rw2(int i) {
        this.a = i;
    }

    @Override // defpackage.tw2
    public final Object a() {
        return Integer.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rw2) {
            return this.a == ((rw2) obj).a;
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
