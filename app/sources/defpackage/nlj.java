package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nlj {
    public final int a;

    public /* synthetic */ nlj(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nlj) {
            return this.a == ((nlj) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "RawRes(resId=", ")");
    }
}
