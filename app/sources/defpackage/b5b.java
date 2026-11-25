package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class b5b {
    public static final a5b Companion = new a5b();
    public static final xvh[] k;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final boolean g;
    public final String h;
    public final List i;
    public final Map j;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        k = new xvh[]{null, null, null, null, null, null, null, null, myh.a(f2iVar, new g4b((byte) 1)), myh.a(f2iVar, new g4b((byte) 2))};
    }

    public /* synthetic */ b5b(int i, String str, String str2, String str3, String str4, String str5, int i2, boolean z, String str6, List list, Map map) {
        if (1023 != (i & 1023)) {
            waj.j0(i, 1023, z4b.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i2;
        this.g = z;
        this.h = str6;
        this.i = list;
        this.j = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5b)) {
            return false;
        }
        b5b b5bVar = (b5b) obj;
        return Intrinsics.f(this.a, b5bVar.a) && Intrinsics.f(this.b, b5bVar.b) && Intrinsics.f(this.c, b5bVar.c) && Intrinsics.f(this.d, b5bVar.d) && Intrinsics.f(this.e, b5bVar.e) && this.f == b5bVar.f && this.g == b5bVar.g && Intrinsics.f(this.h, b5bVar.h) && Intrinsics.f(this.i, b5bVar.i) && Intrinsics.f(this.j, b5bVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + fbu.b(fbu.a(jg3.b(d6e.a(this.f, fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExperimentListItem(id=", this.a, ", key=", this.b, ", name=");
        rr4.B(sbW, this.c, ", description=", this.d, ", projectId=");
        fbu.s(this.f, this.e, ", rolloutPercentage=", ", enabled=", sbW);
        jg3.n(", state=", this.h, ", variants=", sbW, this.g);
        sbW.append(this.i);
        sbW.append(", rolloutWeights=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
