package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ua implements va {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final List f;

    public ua(String str, String str2, String str3, boolean z, String str4, y9a y9aVar) {
        str3.getClass();
        y9aVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = str4;
        this.f = y9aVar;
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
        return "want_more";
    }

    @Override // defpackage.va
    public final List d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua)) {
            return false;
        }
        ua uaVar = (ua) obj;
        return this.a.equals(uaVar.a) && this.b.equals(uaVar.b) && odg.m582equalsimpl0(this.c, uaVar.c) && this.d == uaVar.d && this.e.equals(uaVar.e) && Intrinsics.f(this.f, uaVar.f);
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
        return this.f.hashCode() + fbu.a(jg3.b((odg.m583hashCodeimpl(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.c);
        StringBuilder sbW = rr4.w("WantMore(title=", this.a, ", backgroundColor=", this.b, ", imageUrl=");
        hza.j(strM585toStringimpl, ", useInverseText=", ", value=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", userStatsMaps=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
