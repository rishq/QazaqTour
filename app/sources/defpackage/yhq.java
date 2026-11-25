package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yhq {
    public final Object a;
    public final int b;
    public final hqk c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;

    static {
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
        va20.L(6);
    }

    public yhq(Object obj, int i, hqk hqkVar, Object obj2, int i2, long j, long j2, int i3, int i4) {
        ln1.w(i >= 0);
        ln1.w(i2 >= 0);
        this.a = obj;
        this.b = i;
        this.c = hqkVar;
        this.d = obj2;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = i3;
        this.i = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yhq.class == obj.getClass()) {
            yhq yhqVar = (yhq) obj;
            if (this.b == yhqVar.b && this.e == yhqVar.e && this.f == yhqVar.f && this.g == yhqVar.g && this.h == yhqVar.h && this.i == yhqVar.i && Objects.equals(this.c, yhqVar.c) && Objects.equals(this.a, yhqVar.a) && Objects.equals(this.d, yhqVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.b + ", period=" + this.e + ", pos=" + this.f;
        int i = this.h;
        if (i == -1) {
            return str;
        }
        StringBuilder sbV = d6e.v(str, ", contentPos=");
        sbV.append(this.g);
        sbV.append(", adGroup=");
        sbV.append(i);
        sbV.append(", ad=");
        sbV.append(this.i);
        return sbV.toString();
    }
}
