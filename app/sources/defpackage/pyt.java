package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pyt {
    public final syt a;
    public final boolean b;
    public final boolean c;

    public pyt(syt sytVar, boolean z, boolean z2) {
        this.a = sytVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pyt)) {
            return false;
        }
        pyt pytVar = (pyt) obj;
        return this.a.equals(pytVar.a) && this.b == pytVar.b && this.c == pytVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartButton(buttonKey=");
        sb.append(this.a);
        sb.append(", isIconHidden=");
        sb.append(this.b);
        sb.append(", isWidthOnly=");
        return u.m(")", sb, this.c);
    }
}
