package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class adv {
    public static final adv d;
    public final ufx a;
    public final apy b;
    public final boolean c;

    static {
        mx8 mx8Var = zfx.a;
        d = new adv(j09.d, new apy(""), false);
    }

    public adv(ufx ufxVar, apy apyVar, boolean z) {
        this.a = ufxVar;
        this.b = apyVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adv)) {
            return false;
        }
        adv advVar = (adv) obj;
        return this.a.equals(advVar.a) && this.b.equals(advVar.b) && this.c == advVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + cy3.b(this.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentSelectorPillViewState(selectedSegmentColor=");
        sb.append(this.a);
        sb.append(", selectedSegmentStats=");
        sb.append(this.b);
        sb.append(", isVisible=");
        return u.m(")", sb, this.c);
    }
}
