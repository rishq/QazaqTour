package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d7v implements l7v {
    public final String a;

    public d7v(String str) {
        this.a = str;
    }

    @Override // defpackage.l7v
    public final int a() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d7v) && Intrinsics.f(this.a, ((d7v) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return d6e.B("Header(title=", this.a, ")");
    }

    public /* synthetic */ d7v() {
        this(null);
    }
}
