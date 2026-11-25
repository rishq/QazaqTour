package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class scs extends tcs {
    public static final rcs Companion = new rcs();
    public final String c;

    public /* synthetic */ scs(int i, String str) {
        if (1 == (i & 1)) {
            this.c = str;
        } else {
            waj.j0(i, 1, qcs.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof scs) && Intrinsics.f(this.c, ((scs) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return d6e.B("bySlug(slug=", this.c, ")");
    }

    public scs(String str) {
        this.c = str;
    }
}
