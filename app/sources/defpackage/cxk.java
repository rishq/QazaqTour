package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cxk {
    public final int a;
    public final int b;
    public final boolean c;
    public final axk d;

    public cxk(int i, int i2, boolean z, axk axkVar) {
        axkVar.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = axkVar;
    }

    public static cxk a(cxk cxkVar, int i, axk axkVar, int i2) {
        int i3 = cxkVar.a;
        if ((i2 & 2) != 0) {
            i = cxkVar.b;
        }
        boolean z = cxkVar.c;
        if ((i2 & 8) != 0) {
            axkVar = cxkVar.d;
        }
        axkVar.getClass();
        return new cxk(i3, i, z, axkVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cxk)) {
            return false;
        }
        cxk cxkVar = (cxk) obj;
        return this.a == cxkVar.a && this.b == cxkVar.b && this.c == cxkVar.c && this.d == cxkVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "MemoriesCarouselLayoutState(itemCount=", ", selectedPage=", ", isGridLayoutEnabled=");
        sbS.append(this.c);
        sbS.append(", layout=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
