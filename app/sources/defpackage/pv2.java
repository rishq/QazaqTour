package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pv2 {
    public static final pv2 b = new pv2(true);
    public final boolean a;

    public pv2(boolean z) {
        this.a = z;
    }

    public static phm a() {
        return new phm((exu) null);
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof pv2) && this.a == ((pv2) obj).a;
    }

    public final int hashCode() {
        return (this.a ? 1231 : 1237) ^ 1000003;
    }

    public final String toString() {
        return u.m("}", new StringBuilder("TracerConfig{enabled="), this.a);
    }
}
