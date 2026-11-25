package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p5y {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public p5y(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5y)) {
            return false;
        }
        p5y p5yVar = (p5y) obj;
        if (Intrinsics.f(this.a, p5yVar.a) && Intrinsics.f(this.b, p5yVar.b) && Intrinsics.f(this.c, p5yVar.c) && Intrinsics.f(this.d, p5yVar.d)) {
            return Intrinsics.f(this.e, p5yVar.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return ndx.b(ndx.d("\n            |ForeignKey {\n            |   referenceTable = '" + this.a + "',\n            |   onDelete = '" + this.b + "',\n            |   onUpdate = '" + this.c + "',\n            |   columnNames = {" + qej.S(CollectionsKt.A0(this.d)) + "\n            |   referenceColumnNames = {" + qej.R(CollectionsKt.A0(this.e)) + "\n            |}\n        "));
    }
}
