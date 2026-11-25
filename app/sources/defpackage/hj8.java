package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hj8 implements mj8, vrp {
    public final String a;
    public final List b;
    public final String c;

    public hj8(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = CollectionsKt.b0(list, "|", "[", "]", null, 56);
    }

    @Override // defpackage.mj8
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj8)) {
            return false;
        }
        hj8 hj8Var = (hj8) obj;
        return this.a.equals(hj8Var.a) && Intrinsics.f(this.b, hj8Var.b);
    }

    @Override // defpackage.vrp
    public final String getKey() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.h("OneOf(key=", this.a, ", values=", this.b, ")");
    }
}
