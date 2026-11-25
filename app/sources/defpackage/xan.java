package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xan extends s2j {
    public final long b;
    public final String c;
    public final boolean d;

    public xan(long j, String str, boolean z) {
        str.getClass();
        this.b = j;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xan)) {
            return false;
        }
        xan xanVar = (xan) obj;
        return this.b == xanVar.b && Intrinsics.f(this.c, xanVar.c) && this.d == xanVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        return coi.m(rr4.s(this.b, "SettingItemBindingModel(id=", ", description=", this.c), ", enabled=", this.d, ")");
    }
}
