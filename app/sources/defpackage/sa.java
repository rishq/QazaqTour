package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sa implements va {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final double e;
    public final List f;

    public sa(String str, String str2, String str3, boolean z, double d, List list) {
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = d;
        this.f = list;
    }

    @Override // defpackage.va
    public final boolean a() {
        return this.d;
    }

    @Override // defpackage.va
    public final String b() {
        return this.c;
    }

    @Override // defpackage.va
    public final String c() {
        return "most_elevation_gain";
    }

    @Override // defpackage.va
    public final List d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa)) {
            return false;
        }
        sa saVar = (sa) obj;
        return this.a.equals(saVar.a) && this.b.equals(saVar.b) && odg.m582equalsimpl0(this.c, saVar.c) && this.d == saVar.d && n3l.g(this.e, saVar.e) && Intrinsics.f(this.f, saVar.f);
    }

    @Override // defpackage.va
    public final String getBackgroundColor() {
        return this.b;
    }

    @Override // defpackage.va
    public final String getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.a(this.e, jg3.b((odg.m583hashCodeimpl(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.c);
        String strK = n3l.k(this.e);
        StringBuilder sbW = rr4.w("MostElevationGain(title=", this.a, ", backgroundColor=", this.b, ", imageUrl=");
        hza.j(strM585toStringimpl, ", useInverseText=", ", value=", sbW, this.d);
        sbW.append(strK);
        sbW.append(", userStatsMaps=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
