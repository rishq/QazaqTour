package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hyi {
    public final CharSequence a;
    public final Integer b;
    public final boolean c;
    public final Integer d;
    public final String e;

    public hyi(CharSequence charSequence, Integer num, boolean z, Integer num2, String str) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = num;
        this.c = z;
        this.d = num2;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hyi)) {
            return false;
        }
        hyi hyiVar = (hyi) obj;
        return Intrinsics.f(this.a, hyiVar.a) && Intrinsics.f(this.b, hyiVar.b) && this.c == hyiVar.c && Intrinsics.f(this.d, hyiVar.d) && Intrinsics.f(this.e, hyiVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iB = jg3.b((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iB + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LiveUpdateTurnByTurnState(content=");
        sb.append((Object) this.a);
        sb.append(", iconResId=");
        sb.append(this.b);
        sb.append(", inProgress=");
        sb.append(this.c);
        sb.append(", chipIconResId=");
        sb.append(this.d);
        sb.append(", chipText=");
        return u.p(sb, this.e, ")");
    }
}
