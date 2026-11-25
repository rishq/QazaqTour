package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class gts implements dus {
    public static final fts Companion = new fts();
    public final String a;

    public /* synthetic */ gts(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, ets.a.getDescriptor());
            throw null;
        }
    }

    @Override // defpackage.dus
    public final String b() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gts) && Intrinsics.f(this.a, ((gts) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Ineligible(memberId=", this.a, ")");
    }

    public gts(String str) {
        str.getClass();
        this.a = str;
    }
}
