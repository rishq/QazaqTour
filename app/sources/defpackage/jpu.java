package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jpu {
    public final boolean a;
    public final String b;
    public final ipu c;

    public /* synthetic */ jpu(int i) {
        this((i & 1) == 0, "", gpu.a);
    }

    public static jpu a(jpu jpuVar, String str, ipu ipuVar, int i) {
        boolean z = jpuVar.a;
        if ((i & 2) != 0) {
            str = jpuVar.b;
        }
        if ((i & 4) != 0) {
            ipuVar = jpuVar.c;
        }
        jpuVar.getClass();
        str.getClass();
        ipuVar.getClass();
        return new jpu(z, str, ipuVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jpu)) {
            return false;
        }
        jpu jpuVar = (jpu) obj;
        return this.a == jpuVar.a && Intrinsics.f(this.b, jpuVar.b) && Intrinsics.f(this.c, jpuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "SavedSearchViewState(isVisible=" + this.a + ", query=" + this.b + ", results=" + this.c + ")";
    }

    public jpu(boolean z, String str, ipu ipuVar) {
        this.a = z;
        this.b = str;
        this.c = ipuVar;
    }
}
