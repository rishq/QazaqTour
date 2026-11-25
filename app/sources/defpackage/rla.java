package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class rla {
    public static final wja Companion = new wja();
    public final String a;
    public final String b;
    public final zja c;
    public final List d;

    public /* synthetic */ rla(int i, String str, String str2, zja zjaVar, List list) {
        if (9 != (i & 9)) {
            waj.j0(i, 9, vja.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = zjaVar;
        }
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rla)) {
            return false;
        }
        rla rlaVar = (rla) obj;
        return Intrinsics.f(this.a, rlaVar.a) && Intrinsics.f(this.b, rlaVar.b) && Intrinsics.f(this.c, rlaVar.c) && Intrinsics.f(this.d, rlaVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        zja zjaVar = this.c;
        return this.d.hashCode() + ((iHashCode2 + (zjaVar != null ? zjaVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Response(reelId=", this.a, ", gridTitle=", this.b, ", footer=");
        sbW.append(this.c);
        sbW.append(", slides=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
