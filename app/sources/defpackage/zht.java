package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zht implements bit {
    public final String a;
    public final String b;
    public final List c;

    public zht(String str, String str2, List list) {
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static zht b(zht zhtVar, ArrayList arrayList) {
        String str = zhtVar.a;
        String str2 = zhtVar.b;
        str2.getClass();
        return new zht(str, str2, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zht)) {
            return false;
        }
        zht zhtVar = (zht) obj;
        return this.a.equals(zhtVar.a) && Intrinsics.f(this.b, zhtVar.b) && Intrinsics.f(this.c, zhtVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.w("Sort(uid=", this.a, ", title=", this.b, ", options="), this.c);
    }
}
