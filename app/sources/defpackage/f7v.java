package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f7v implements l7v {
    public final ArrayList a;
    public final String b;

    public f7v(String str, ArrayList arrayList) {
        str.getClass();
        this.a = arrayList;
        this.b = str;
    }

    @Override // defpackage.l7v
    public final int a() {
        return 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7v)) {
            return false;
        }
        f7v f7vVar = (f7v) obj;
        return this.a.equals(f7vVar.a) && Intrinsics.f(this.b, f7vVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MultiSponsoredListItem(lists=" + this.a + ", parentName=" + this.b + ")";
    }
}
