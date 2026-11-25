package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lh {
    public static final hh Companion = new hh();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final kh g;

    public /* synthetic */ lh(int i, long j, String str, String str2, String str3, String str4, boolean z, kh khVar) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, gh.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = khVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh)) {
            return false;
        }
        lh lhVar = (lh) obj;
        return this.a == lhVar.a && Intrinsics.f(this.b, lhVar.b) && Intrinsics.f(this.c, lhVar.c) && Intrinsics.f(this.d, lhVar.d) && Intrinsics.f(this.e, lhVar.e) && this.f == lhVar.f && Intrinsics.f(this.g, lhVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jg3.b(fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ActivityChallengeResponseItem(id=", ", uid=", this.b);
        rr4.B(sbS, ", logoUrl=", this.c, ", title=", this.d);
        sbS.append(", description=");
        sbS.append(this.e);
        sbS.append(", isCompleted=");
        sbS.append(this.f);
        sbS.append(", progress=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
