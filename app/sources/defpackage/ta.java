package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ta implements va {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final long e;
    public final List f;

    public ta(String str, String str2, String str3, boolean z, long j, List list) {
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = j;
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
        return "most_time_outside";
    }

    @Override // defpackage.va
    public final List d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta)) {
            return false;
        }
        ta taVar = (ta) obj;
        return this.a.equals(taVar.a) && this.b.equals(taVar.b) && odg.m582equalsimpl0(this.c, taVar.c) && this.d == taVar.d && wu9.d(this.e, taVar.e) && Intrinsics.f(this.f, taVar.f);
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
        int iB = jg3.b((odg.m583hashCodeimpl(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        vu9 vu9Var = wu9.c;
        return this.f.hashCode() + u.b(iB, 31, this.e);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.c);
        String strR = wu9.r(this.e);
        StringBuilder sbW = rr4.w("MostTimeOutside(title=", this.a, ", backgroundColor=", this.b, ", imageUrl=");
        hza.j(strM585toStringimpl, ", useInverseText=", ", value=", sbW, this.d);
        sbW.append(strR);
        sbW.append(", userStatsMaps=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
