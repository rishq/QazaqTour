package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lwl {
    public final boolean a;
    public final bgg b;

    public lwl(boolean z, bgg bggVar) {
        this.a = z;
        this.b = bggVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwl)) {
            return false;
        }
        lwl lwlVar = (lwl) obj;
        return this.a == lwlVar.a && this.b.equals(lwlVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "NavigationSettingsViewState(isShowingSettingsBottomSheet=" + this.a + ", settings=" + this.b + ")";
    }
}
