package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ylt {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final float d;

    public ylt(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z2 ? 0.5f : 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ylt)) {
            return false;
        }
        ylt yltVar = (ylt) obj;
        return this.a == yltVar.a && this.b == yltVar.b && this.c == yltVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewItemHelpfulViewState(helpfulCount=");
        sb.append(this.a);
        sb.append(", isMarkedByCurrentUser=");
        sb.append(this.b);
        sb.append(", isUpdating=");
        return u.m(")", sb, this.c);
    }
}
