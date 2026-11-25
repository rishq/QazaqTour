package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yf9 implements zf9 {
    public final wf9 a;

    public final boolean equals(Object obj) {
        if (obj instanceof yf9) {
            return Intrinsics.f(this.a, ((yf9) obj).a);
        }
        return false;
    }

    @Override // defpackage.zf9
    public final wf9 getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fetched(value=" + this.a + ")";
    }
}
