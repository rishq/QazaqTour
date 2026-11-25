package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class w8u {
    public static final v8u Companion = new v8u();
    public static final w8u d = new w8u();
    public final int a;
    public final int b;
    public final int c;

    public /* synthetic */ w8u(int i, int i2, int i3, int i4) {
        if ((i & 1) == 0) {
            this.a = -1;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = -1;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = -1;
        } else {
            this.c = i4;
        }
    }

    public final bp6 a(vv vvVar) {
        vvVar.getClass();
        if (equals(d)) {
            return null;
        }
        int i = this.c;
        int i2 = this.b;
        int i3 = this.a;
        return new bp6(vvVar, i3, i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8u)) {
            return false;
        }
        w8u w8uVar = (w8u) obj;
        return this.a == w8uVar.a && this.b == w8uVar.b && this.c == w8uVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.q(d6e.s(this.a, this.b, "Option(default=", ", maximum=", ", minimum="), ")", this.c);
    }

    public w8u() {
        this.a = -1;
        this.b = -1;
        this.c = -1;
    }
}
