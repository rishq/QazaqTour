package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vbn extends ybn {
    public final ocn a;
    public final int b;
    public final boolean c;

    public vbn(ocn ocnVar, int i, boolean z) {
        ocnVar.getClass();
        this.a = ocnVar;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbn)) {
            return false;
        }
        vbn vbnVar = (vbn) obj;
        return this.a == vbnVar.a && this.b == vbnVar.b && this.c == vbnVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationItem(type=");
        sb.append(this.a);
        sb.append(", descriptionResId=");
        sb.append(this.b);
        sb.append(", enabled=");
        return u.m(")", sb, this.c);
    }
}
