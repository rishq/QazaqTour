package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ra implements va {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final List f;

    public ra(List list, int i, String str, String str2, String str3, boolean z) {
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = i;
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
        return "longest_month_streak";
    }

    @Override // defpackage.va
    public final List d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra)) {
            return false;
        }
        ra raVar = (ra) obj;
        return this.a.equals(raVar.a) && this.b.equals(raVar.b) && odg.m582equalsimpl0(this.c, raVar.c) && this.d == raVar.d && this.e == raVar.e && Intrinsics.f(this.f, raVar.f);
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
        return this.f.hashCode() + d6e.a(this.e, jg3.b((odg.m583hashCodeimpl(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.c);
        StringBuilder sbW = rr4.w("LongestMonthStreak(title=", this.a, ", backgroundColor=", this.b, ", imageUrl=");
        hza.j(strM585toStringimpl, ", useInverseText=", ", value=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", userStatsMaps=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
