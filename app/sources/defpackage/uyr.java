package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uyr implements wyr {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public uyr(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uyr)) {
            return false;
        }
        uyr uyrVar = (uyr) obj;
        return this.a == uyrVar.a && this.b == uyrVar.b && this.c == uyrVar.c && this.d == uyrVar.d && this.e == uyrVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "PrePromptContent(titleResId=", ", descriptionResId=", ", iconResId=");
        h18.o(this.c, this.d, ", primaryButtonTextResId=", ", secondaryButtonTextResId=", sbS);
        return d6e.q(sbS, ")", this.e);
    }
}
