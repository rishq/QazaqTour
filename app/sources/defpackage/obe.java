package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class obe {
    public final i8e a;
    public final boolean b;
    public final boolean c;

    public obe(i8e i8eVar, boolean z, boolean z2) {
        i8eVar.getClass();
        this.a = i8eVar;
        this.b = z;
        this.c = z2;
    }

    public static obe a(obe obeVar, i8e i8eVar, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            i8eVar = obeVar.a;
        }
        obeVar.getClass();
        if ((i & 4) != 0) {
            z = obeVar.b;
        }
        if ((i & 8) != 0) {
            z2 = obeVar.c;
        }
        obeVar.getClass();
        i8eVar.getClass();
        return new obe(i8eVar, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof obe)) {
            return false;
        }
        obe obeVar = (obe) obj;
        return this.a == obeVar.a && this.b == obeVar.b && this.c == obeVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, false), 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryToolbarViewState(layoutMode=");
        sb.append(this.a);
        sb.append(", showShareIcon=false, showAddIcon=");
        sb.append(this.b);
        sb.append(", showGalleryLayoutIcon=");
        return u.m(")", sb, this.c);
    }
}
