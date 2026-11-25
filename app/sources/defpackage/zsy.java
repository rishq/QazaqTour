package defpackage;

import com.mapbox.common.TileRegionErrorType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zsy {
    public final String a;
    public final TileRegionErrorType b;
    public final String c;
    public final long d;

    public zsy(String str, TileRegionErrorType tileRegionErrorType, String str2, long j) {
        str.getClass();
        tileRegionErrorType.getClass();
        str2.getClass();
        this.a = str;
        this.b = tileRegionErrorType;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsy)) {
            return false;
        }
        zsy zsyVar = (zsy) obj;
        return Intrinsics.f(this.a, zsyVar.a) && this.b == zsyVar.b && Intrinsics.f(this.c, zsyVar.c) && this.d == zsyVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TileStoreEventRecord(regionId=");
        sb.append(this.a);
        sb.append(", errorType=");
        sb.append(this.b);
        sb.append(", message=");
        sh5.t(this.d, this.c, ", occurredAtMillis=", sb);
        sb.append(")");
        return sb.toString();
    }
}
