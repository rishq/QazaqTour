package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wbq implements p73 {
    public static final wbq h;
    public final Set b;
    public final boolean c;
    public final long d;
    public final boolean e;
    public final Set f;
    public final boolean g;

    static {
        jaa jaaVar = jaa.b;
        h = new wbq(jaaVar, false, 0L, false, jaaVar, false);
    }

    public wbq(Set set, boolean z, long j, boolean z2, Set set2, boolean z3) {
        set.getClass();
        set2.getClass();
        this.b = set;
        this.c = z;
        this.d = j;
        this.e = z2;
        this.f = set2;
        this.g = z3;
    }

    public static wbq c(wbq wbqVar, Set set, boolean z, long j, LinkedHashSet linkedHashSet, boolean z2, int i) {
        if ((i & 1) != 0) {
            set = wbqVar.b;
        }
        Set set2 = set;
        if ((i & 2) != 0) {
            z = wbqVar.c;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            j = wbqVar.d;
        }
        long j2 = j;
        wbqVar.getClass();
        boolean z4 = (i & 16) != 0 ? wbqVar.e : true;
        Set set3 = linkedHashSet;
        if ((i & 32) != 0) {
            set3 = wbqVar.f;
        }
        Set set4 = set3;
        if ((i & 64) != 0) {
            z2 = wbqVar.g;
        }
        wbqVar.getClass();
        set2.getClass();
        set4.getClass();
        return new wbq(set2, z3, j2, z4, set4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wbq)) {
            return false;
        }
        wbq wbqVar = (wbq) obj;
        return Intrinsics.f(this.b, wbqVar.b) && this.c == wbqVar.c && this.d == wbqVar.d && this.e == wbqVar.e && Intrinsics.f(this.f, wbqVar.f) && this.g == wbqVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + fbu.c(this.f, jg3.b(u.b(jg3.b(this.b.hashCode() * 31, 31, this.c), 961, this.d), 31, this.e), 31);
    }

    public final String toString() {
        return "PhotoViewState(photos=" + this.b + ", isAutoUploadDialogVisible=" + this.c + ", numSuggestedPhotos=" + this.d + ", activityUid=null, isInitialized=" + this.e + ", photosToRemove=" + this.f + ", includeVideos=" + this.g + ")";
    }
}
