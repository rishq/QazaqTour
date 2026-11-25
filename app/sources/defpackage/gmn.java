package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gmn {
    public final File a;
    public final File b;
    public final vie c;
    public final n3l d;
    public final long e;
    public final Long f;

    public gmn(File file, File file2, vie vieVar, n3l n3lVar, long j, Long l) {
        file.getClass();
        file2.getClass();
        this.a = file;
        this.b = file2;
        this.c = vieVar;
        this.d = n3lVar;
        this.e = j;
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gmn)) {
            return false;
        }
        gmn gmnVar = (gmn) obj;
        return Intrinsics.f(this.a, gmnVar.a) && Intrinsics.f(this.b, gmnVar.b) && Intrinsics.f(this.c, gmnVar.c) && Intrinsics.f(this.d, gmnVar.d) && this.e == gmnVar.e && Intrinsics.f(this.f, gmnVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        vie vieVar = this.c;
        int iHashCode2 = (iHashCode + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        n3l n3lVar = this.d;
        int iB = u.b((iHashCode2 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31, 31, this.e);
        Long l = this.f;
        return iB + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ObservationCreateRequest(photo=" + this.a + ", photoCompressed=" + this.b + ", location=" + this.c + ", elevation=" + this.d + ", datetimeMillis=" + this.e + ", trailId=" + this.f + ")";
    }
}
