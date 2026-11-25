package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e7v implements l7v {
    public final List a;
    public final String b;

    public e7v(List list, String str) {
        list.getClass();
        str.getClass();
        this.a = list;
        this.b = str;
    }

    @Override // defpackage.l7v
    public final int a() {
        return 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7v)) {
            return false;
        }
        e7v e7vVar = (e7v) obj;
        return Intrinsics.f(this.a, e7vVar.a) && Intrinsics.f(this.b, e7vVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MultiGuideItem(guides=" + this.a + ", parkShortName=" + this.b + ")";
    }
}
