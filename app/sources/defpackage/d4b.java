package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class d4b {
    public static final c4b Companion = new c4b();
    public static final xvh[] h = {null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new qba(28))};
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final String f;
    public final List g;

    public /* synthetic */ d4b(int i, String str, String str2, String str3, int i2, boolean z, String str4, List list) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, b4b.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
        this.e = z;
        this.f = str4;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4b)) {
            return false;
        }
        d4b d4bVar = (d4b) obj;
        return Intrinsics.f(this.a, d4bVar.a) && Intrinsics.f(this.b, d4bVar.b) && Intrinsics.f(this.c, d4bVar.c) && this.d == d4bVar.d && this.e == d4bVar.e && Intrinsics.f(this.f, d4bVar.f) && Intrinsics.f(this.g, d4bVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a(jg3.b(d6e.a(this.d, fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExperimentDetails(key=", this.a, ", name=", this.b, ", description=");
        fbu.s(this.d, this.c, ", rolloutPercentage=", ", enabled=", sbW);
        jg3.n(", state=", this.f, ", variants=", sbW, this.e);
        return u.l(")", sbW, this.g);
    }

    public d4b(String str, String str2, String str3, int i, boolean z, String str4, List list) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = z;
        this.f = str4;
        this.g = list;
    }
}
