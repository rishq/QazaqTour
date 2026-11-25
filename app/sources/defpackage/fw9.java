package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fw9 implements gw9 {
    public final String a;

    public /* synthetic */ fw9(String str) {
        this.a = str;
    }

    @Override // defpackage.gw9
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fw9) {
            return Intrinsics.f(this.a, ((fw9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Url(value=", this.a, ")");
    }
}
