package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wim {
    public final boolean a;
    public final boolean b;
    public final u1o c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public wim(boolean z, boolean z2, u1o u1oVar, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = u1oVar;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z && (!z2 || u1oVar.c);
    }

    public static wim a(wim wimVar, boolean z, boolean z2, u1o u1oVar, boolean z3, boolean z4, boolean z5, int i) {
        if ((i & 1) != 0) {
            z = wimVar.a;
        }
        boolean z6 = z;
        if ((i & 2) != 0) {
            z2 = wimVar.b;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            u1oVar = wimVar.c;
        }
        u1o u1oVar2 = u1oVar;
        if ((i & 8) != 0) {
            z3 = wimVar.d;
        }
        boolean z8 = z3;
        if ((i & 16) != 0) {
            z4 = wimVar.e;
        }
        boolean z9 = z4;
        if ((i & 32) != 0) {
            z5 = wimVar.f;
        }
        wimVar.getClass();
        u1oVar2.getClass();
        return new wim(z6, z7, u1oVar2, z8, z9, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wim)) {
            return false;
        }
        wim wimVar = (wim) obj;
        return this.a == wimVar.a && this.b == wimVar.b && this.c.equals(wimVar.c) && this.d == wimVar.d && this.e == wimVar.e && this.f == wimVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + jg3.b(jg3.b((this.c.hashCode() + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("NavigatorOfflineBaseModeViewState(isMapInOfflineBaseMode=", this.a, ", isForcedOffline=", this.b, ", offlineRetryState=");
        sbE.append(this.c);
        sbE.append(", isRemindMeDialogVisible=");
        sbE.append(this.d);
        sbE.append(", isReminderRequested=");
        return rr4.m(", reminderConfirmationVisible=", ")", sbE, this.e, this.f);
    }
}
