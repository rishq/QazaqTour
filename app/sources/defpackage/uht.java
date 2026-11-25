package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uht implements xht {
    public final String a;
    public final String b;
    public final List c;

    public uht(String str, String str2, List list) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static uht b(uht uhtVar, ArrayList arrayList) {
        String str = uhtVar.a;
        String str2 = uhtVar.b;
        str2.getClass();
        return new uht(str, str2, arrayList);
    }

    @Override // defpackage.xht
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uht)) {
            return false;
        }
        uht uhtVar = (uht) obj;
        return this.a.equals(uhtVar.a) && Intrinsics.f(this.b, uhtVar.b) && this.c.equals(uhtVar.c);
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
        return Boolean.hashCode(false) + fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return u.l(", isExpanded=false)", rr4.w("Activity(uid=", this.a, ", title=", this.b, ", options="), this.c);
    }
}
