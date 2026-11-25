package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z0y implements e1y {
    public final int a;
    public final String b;
    public final boolean c;

    public z0y(int i, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0y)) {
            return false;
        }
        z0y z0yVar = (z0y) obj;
        return this.a == z0yVar.a && this.b.equals(z0yVar.b) && this.c == z0yVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", yjx.m(this.a, "Failed(failureMessageRes=", ", lastSyncTime=", this.b, ", showRerunListButton="), this.c);
    }
}
