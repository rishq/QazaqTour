package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e3h {
    public final UpsellTrigger.Behavioral a;
    public final boolean b;
    public final String c;
    public final String d;

    public e3h(UpsellTrigger.Behavioral behavioral, boolean z, String str, String str2) {
        this.a = behavioral;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3h)) {
            return false;
        }
        e3h e3hVar = (e3h) obj;
        return this.a == e3hVar.a && this.b == e3hVar.b && Intrinsics.f(this.c, e3hVar.c) && Intrinsics.f(this.d, e3hVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DebugInfo(upsell=");
        sb.append(this.a);
        sb.append(", isOnCooloff=");
        sb.append(this.b);
        sb.append(", cooloffEnd=");
        return rr4.r(sb, this.c, ", snoozeEnd=", this.d, ")");
    }
}
