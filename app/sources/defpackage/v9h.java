package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v9h extends hah {
    public final boolean b;
    public final emv c;
    public final String d;

    public v9h(Object obj, boolean z, emv emvVar) {
        obj.getClass();
        this.b = z;
        this.c = emvVar;
        this.d = obj.toString();
        if (emvVar == null || emvVar.isInline()) {
            return;
        }
        k530.l("Failed requirement.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v9h.class != obj.getClass()) {
            return false;
        }
        v9h v9hVar = (v9h) obj;
        return this.b == v9hVar.b && Intrinsics.f(this.d, v9hVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    @Override // defpackage.hah
    public final String k() {
        return this.d;
    }

    @Override // defpackage.hah
    public final boolean l() {
        return this.b;
    }

    @Override // defpackage.hah
    public final String toString() {
        boolean z = this.b;
        String str = this.d;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        fdx.a(str, sb);
        return sb.toString();
    }
}
