package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oz20 implements mz20 {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof oz20) {
            return Intrinsics.f(this.a, ((oz20) obj).a);
        }
        return false;
    }

    @Override // defpackage.mz20
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("PlainText(value=", this.a, ")");
    }
}
