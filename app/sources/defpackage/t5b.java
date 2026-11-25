package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t5b {
    public final o5b a;
    public final boolean b;
    public final String c;
    public final List d;
    public final s5b e;
    public final boolean f;
    public final String g;
    public final boolean h;

    public t5b(o5b o5bVar, boolean z, String str, List list, s5b s5bVar, boolean z2, String str2) {
        str.getClass();
        list.getClass();
        this.a = o5bVar;
        this.b = z;
        this.c = str;
        this.d = list;
        this.e = s5bVar;
        this.f = z2;
        this.g = str2;
        q5b q5bVar = s5bVar instanceof q5b ? (q5b) s5bVar : null;
        this.h = (q5bVar != null ? q5bVar.a : null) instanceof isp;
    }

    public static t5b a(t5b t5bVar, ArrayList arrayList, boolean z) {
        o5b o5bVar = t5bVar.a;
        boolean z2 = t5bVar.b;
        String str = t5bVar.c;
        s5b s5bVar = t5bVar.e;
        String str2 = t5bVar.g;
        o5bVar.getClass();
        str.getClass();
        s5bVar.getClass();
        return new t5b(o5bVar, z2, str, arrayList, s5bVar, z, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5b)) {
            return false;
        }
        t5b t5bVar = (t5b) obj;
        return Intrinsics.f(this.a, t5bVar.a) && this.b == t5bVar.b && Intrinsics.f(this.c, t5bVar.c) && Intrinsics.f(this.d, t5bVar.d) && Intrinsics.f(this.e, t5bVar.e) && this.f == t5bVar.f && Intrinsics.f(this.g, t5bVar.g);
    }

    public final int hashCode() {
        int iB = jg3.b((this.e.hashCode() + fbu.b(fbu.a(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31, 31, this.f);
        String str = this.g;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentState(experiment=");
        sb.append(this.a);
        sb.append(", hasOverride=");
        sb.append(this.b);
        sb.append(", displayName=");
        yjx.w(sb, this.c, ", options=", this.d, ", type=");
        sb.append(this.e);
        sb.append(", isLoading=");
        sb.append(this.f);
        sb.append(", overrideKey=");
        return u.p(sb, this.g, ")");
    }

    public /* synthetic */ t5b(o5b o5bVar, boolean z, String str, List list, s5b s5bVar, String str2, int i) {
        this(o5bVar, z, str, list, s5bVar, false, (i & 64) != 0 ? null : str2);
    }
}
