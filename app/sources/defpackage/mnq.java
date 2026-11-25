package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mnq implements qnq {
    public final long a;
    public final mpq b;

    public mnq(long j, mpq mpqVar) {
        this.a = j;
        this.b = mpqVar;
    }

    public final String a(rk5 rk5Var) {
        ri1 ri1Var = ri1.a;
        Context context = (Context) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.b);
        ri1Var.getClass();
        return new oeg(ri1.a(context), d6e.j(this.a, "points_of_interest/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mnq)) {
            return false;
        }
        mnq mnqVar = (mnq) obj;
        return ulq.b(this.a, mnqVar.a) && Intrinsics.f(this.b, mnqVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mpq mpqVar = this.b;
        return iHashCode + (mpqVar == null ? 0 : mpqVar.hashCode());
    }

    public final String toString() {
        return "InlineImage(poiId=" + ulq.c(this.a) + ", profilePhoto=" + this.b + ")";
    }
}
