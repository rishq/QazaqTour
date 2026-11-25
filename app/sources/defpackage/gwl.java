package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gwl {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public gwl(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gwl)) {
            return false;
        }
        gwl gwlVar = (gwl) obj;
        return this.a == gwlVar.a && this.b == gwlVar.b && this.c == gwlVar.c && this.d == gwlVar.d && this.e == gwlVar.e && this.f == gwlVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(jg3.b(jg3.b(d6e.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigationSettingsPreferences(isAutoPauseEnabled=");
        sb.append(this.a);
        sb.append(", autoPauseBadgeViewCount=");
        sb.append(this.b);
        sb.append(", isKeepScreenOnEnabled=");
        cy3.r(", isWrongTurnAlertEnabled=", ", isTurnByTurnEnabled=", sb, this.c, this.d);
        return rr4.m(", isAudioAlertsEnabled=", ")", sb, this.e, this.f);
    }
}
