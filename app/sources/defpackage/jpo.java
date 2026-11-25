package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jpo {
    public static final jpo d = new jpo(xjo.a, false, false);
    public final ako a;
    public final boolean b;
    public final boolean c;

    public jpo(ako akoVar, boolean z, boolean z2) {
        this.a = akoVar;
        this.b = z;
        this.c = z2;
    }

    public static jpo a(jpo jpoVar, ako akoVar, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            akoVar = jpoVar.a;
        }
        if ((i & 2) != 0) {
            z = jpoVar.b;
        }
        if ((i & 4) != 0) {
            z2 = jpoVar.c;
        }
        jpoVar.getClass();
        akoVar.getClass();
        return new jpo(akoVar, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jpo)) {
            return false;
        }
        jpo jpoVar = (jpo) obj;
        return this.a.equals(jpoVar.a) && this.b == jpoVar.b && this.c == jpoVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayViewState(scrubBarState=");
        sb.append(this.a);
        sb.append(", showOverlayTimeControls=");
        sb.append(this.b);
        sb.append(", showLegendContext=");
        return u.m(")", sb, this.c);
    }
}
