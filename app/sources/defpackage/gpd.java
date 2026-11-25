package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gpd extends hpd {
    public final int a;
    public final boolean b;

    public gpd(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.hpd
    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpd)) {
            return false;
        }
        gpd gpdVar = (gpd) obj;
        return this.a == gpdVar.a && this.b == gpdVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Success(text=" + this.a + ", isFollowing=" + this.b + ")";
    }
}
