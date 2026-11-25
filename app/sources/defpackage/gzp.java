package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gzp implements izp {
    public final String a;
    public final String b;
    public final ayp c;
    public final tfg d;
    public final k1q e;
    public final p0q f;
    public final boolean g;

    public gzp(String str, String str2, ayp aypVar, tfg tfgVar, k1q k1qVar, p0q p0qVar, boolean z) {
        p0qVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = aypVar;
        this.d = tfgVar;
        this.e = k1qVar;
        this.f = p0qVar;
        this.g = z;
    }

    public static gzp a(gzp gzpVar, k1q k1qVar, p0q p0qVar, boolean z, int i) {
        String str = gzpVar.a;
        String str2 = gzpVar.b;
        ayp aypVar = gzpVar.c;
        tfg tfgVar = gzpVar.d;
        if ((i & 16) != 0) {
            k1qVar = gzpVar.e;
        }
        k1q k1qVar2 = k1qVar;
        if ((i & 32) != 0) {
            p0qVar = gzpVar.f;
        }
        p0q p0qVar2 = p0qVar;
        if ((i & 64) != 0) {
            z = gzpVar.g;
        }
        p0qVar2.getClass();
        return new gzp(str, str2, aypVar, tfgVar, k1qVar2, p0qVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gzp)) {
            return false;
        }
        gzp gzpVar = (gzp) obj;
        return Intrinsics.f(this.a, gzpVar.a) && Intrinsics.f(this.b, gzpVar.b) && Intrinsics.f(this.c, gzpVar.c) && this.d.equals(gzpVar.d) && this.e.equals(gzpVar.e) && Intrinsics.f(this.f, gzpVar.f) && this.g == gzpVar.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ayp aypVar = this.c;
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + fbu.b((iHashCode2 + (aypVar != null ? aypVar.hashCode() : 0)) * 31, 31, this.d.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(description=", this.a, ", permitName=", this.b, ", booking=");
        sbW.append(this.c);
        sbW.append(", lotterySchedule=");
        sbW.append(this.d);
        sbW.append(", tripDates=");
        sbW.append(this.e);
        sbW.append(", reminderSection=");
        sbW.append(this.f);
        sbW.append(", isReminderSetDialogVisible=");
        return u.m(")", sbW, this.g);
    }
}
