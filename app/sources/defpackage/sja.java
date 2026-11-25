package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class sja {
    public static final rja Companion = new rja();
    public final String a;
    public final mja b;

    public /* synthetic */ sja(int i, String str, mja mjaVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, qja.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = mjaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sja)) {
            return false;
        }
        sja sjaVar = (sja) obj;
        return Intrinsics.f(this.a, sjaVar.a) && Intrinsics.f(this.b, sjaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Reel(reelId=" + this.a + ", entryCard=" + this.b + ")";
    }
}
