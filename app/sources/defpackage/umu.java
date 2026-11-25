package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class umu {
    public static final umu g = new umu("", new apy(""), false, isg.c0(y9a.b), ymu.RecentlyAdded, true);
    public final String a;
    public final cpy b;
    public final boolean c;
    public final tfg d;
    public final ymu e;
    public final boolean f;

    public umu(String str, cpy cpyVar, boolean z, tfg tfgVar, ymu ymuVar, boolean z2) {
        ymuVar.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = z;
        this.d = tfgVar;
        this.e = ymuVar;
        this.f = z2;
    }

    public static umu a(umu umuVar, String str, boolean z, ymu ymuVar, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = umuVar.a;
        }
        String str2 = str;
        cpy cpyVar = umuVar.b;
        if ((i & 4) != 0) {
            z = umuVar.c;
        }
        boolean z3 = z;
        tfg tfgVar = umuVar.d;
        if ((i & 16) != 0) {
            ymuVar = umuVar.e;
        }
        ymu ymuVar2 = ymuVar;
        if ((i & 32) != 0) {
            z2 = umuVar.f;
        }
        str2.getClass();
        ymuVar2.getClass();
        return new umu(str2, cpyVar, z3, tfgVar, ymuVar2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umu)) {
            return false;
        }
        umu umuVar = (umu) obj;
        return this.a.equals(umuVar.a) && this.b.equals(umuVar.b) && this.c == umuVar.c && this.d.equals(umuVar.d) && this.e == umuVar.e && this.f == umuVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + fbu.b(jg3.b(rr4.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d.b)) * 31);
    }

    public final String toString() {
        return "SavedParksSearchViewState(searchText=" + this.a + ", searchHint=" + this.b + ", isFocused=" + this.c + ", sortOptions=" + this.d + ", selectedSortOption=" + this.e + ", showSearch=" + this.f + ")";
    }
}
