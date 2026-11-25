package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hvw implements ivw {
    public final String a;

    public /* synthetic */ hvw(String str) {
        this.a = str;
    }

    public static final /* synthetic */ hvw a(String str) {
        return new hvw(str);
    }

    public static void b(String str) {
        str.getClass();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hvw) {
            return Intrinsics.f(this.a, ((hvw) obj).a);
        }
        return false;
    }

    @Override // defpackage.ivw
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("CustomEvent(name=", this.a, ")");
    }
}
