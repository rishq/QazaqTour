package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pi8 implements qi8 {
    public final List a;
    public final String b;

    public pi8(List list) {
        list.getClass();
        this.a = list;
        this.b = "One Of: ".concat(CollectionsKt.b0(list, " | ", null, null, null, 62));
    }

    @Override // defpackage.qi8
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pi8) && Intrinsics.f(this.a, ((pi8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("OneOf(values=", ")", this.a);
    }
}
