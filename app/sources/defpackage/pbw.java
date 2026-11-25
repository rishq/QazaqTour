package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pbw {
    private final boolean isAuthenticated;

    public pbw(boolean z) {
        this.isAuthenticated = z;
    }

    public static /* synthetic */ pbw copy$default(pbw pbwVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pbwVar.isAuthenticated;
        }
        return pbwVar.copy(z);
    }

    public final boolean component1() {
        return this.isAuthenticated;
    }

    public final pbw copy(boolean z) {
        return new pbw(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pbw) && this.isAuthenticated == ((pbw) obj).isAuthenticated;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAuthenticated);
    }

    public final boolean isAuthenticated() {
        return this.isAuthenticated;
    }

    public String toString() {
        return rr4.n("SimpleAuthUpdate(isAuthenticated=", ")", this.isAuthenticated);
    }
}
