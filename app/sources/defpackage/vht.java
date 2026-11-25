package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vht implements xht {
    public final String a;
    public final String b;
    public final List c;

    public vht(String str, String str2, List list) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static vht b(vht vhtVar, ArrayList arrayList) {
        String str = vhtVar.a;
        String str2 = vhtVar.b;
        str2.getClass();
        return new vht(str, str2, arrayList);
    }

    @Override // defpackage.xht
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vht)) {
            return false;
        }
        vht vhtVar = (vht) obj;
        return this.a.equals(vhtVar.a) && Intrinsics.f(this.b, vhtVar.b) && this.c.equals(vhtVar.c);
    }

    @Override // defpackage.xht
    public final List getOptions() {
        return this.c;
    }

    @Override // defpackage.xht
    public final String getTitle() {
        return this.b;
    }

    @Override // defpackage.xht
    public final String getUid() {
        return this.a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return u.l(", isExpanded=true)", rr4.w("Month(uid=", this.a, ", title=", this.b, ", options="), this.c);
    }
}
