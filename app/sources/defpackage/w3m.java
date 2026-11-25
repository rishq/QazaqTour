package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w3m implements h4m {
    public final uhs b;
    public final boolean c;

    public w3m(uhs uhsVar, boolean z) {
        this.b = uhsVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3m)) {
            return false;
        }
        w3m w3mVar = (w3m) obj;
        return this.b == w3mVar.b && this.c == w3mVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "NavigationSettingsSettingClicked(setting=" + this.b + ", isEnabled=" + this.c + ")";
    }
}
