package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class md30 implements od30 {
    public final String a;
    public final qiw b;
    public final String c;
    public final ArrayList d;

    public md30(String str, qiw qiwVar, String str2, ArrayList arrayList) {
        str.getClass();
        this.a = str;
        this.b = qiwVar;
        this.c = str2;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md30)) {
            return false;
        }
        md30 md30Var = (md30) obj;
        return Intrinsics.f(this.a, md30Var.a) && this.b.equals(md30Var.b) && Intrinsics.f(this.c, md30Var.c) && this.d.equals(md30Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "StatList(id=" + ghj.Q(this.a) + ", theme=" + this.b + ", title=" + this.c + ", stats=" + this.d + ")";
    }
}
