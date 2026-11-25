package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xtd {
    public static final xtd d = new xtd(vtd.a, ncr.c, false);
    public final wtd a;
    public final ncr b;
    public final boolean c;

    public xtd(wtd wtdVar, ncr ncrVar, boolean z) {
        this.a = wtdVar;
        this.b = ncrVar;
        this.c = z;
    }

    public static xtd a(xtd xtdVar, wtd wtdVar, ncr ncrVar, boolean z, int i) {
        if ((i & 1) != 0) {
            wtdVar = xtdVar.a;
        }
        if ((i & 2) != 0) {
            ncrVar = xtdVar.b;
        }
        if ((i & 4) != 0) {
            z = xtdVar.c;
        }
        return new xtd(wtdVar, ncrVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xtd)) {
            return false;
        }
        xtd xtdVar = (xtd) obj;
        return this.a.equals(xtdVar.a) && this.b.equals(xtdVar.b) && this.c == xtdVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForYouUiState(content=");
        sb.append(this.a);
        sb.append(", profileAvatar=");
        sb.append(this.b);
        sb.append(", showErrorToast=");
        return u.m(")", sb, this.c);
    }
}
