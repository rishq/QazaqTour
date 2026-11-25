package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nt extends qt {
    public final Long c;
    public final String d;
    public final boolean e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt(Long l, String str, boolean z, boolean z2) {
        super(str, z2);
        str.getClass();
        this.c = l;
        this.d = str;
        this.e = z;
        this.f = z2;
    }

    @Override // defpackage.qt
    public final boolean a() {
        return this.f;
    }

    @Override // defpackage.qt
    public final void b(boolean z) {
        this.f = z;
    }

    public final String c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt)) {
            return false;
        }
        nt ntVar = (nt) obj;
        return Intrinsics.f(this.c, ntVar.c) && Intrinsics.f(this.d, ntVar.d) && this.e == ntVar.e && this.f == ntVar.f;
    }

    public final int hashCode() {
        Long l = this.c;
        return Boolean.hashCode(this.f) + jg3.b(fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return rr4.m(", isHighlight=", ")", hza.g("PhotoItemLocal(localId=", this.c, ", uri=", this.d, ", allowDelete="), this.e, this.f);
    }

    public /* synthetic */ nt(Long l, String str, boolean z, int i) {
        this(l, str, (i & 4) != 0 ? true : z, false);
    }
}
