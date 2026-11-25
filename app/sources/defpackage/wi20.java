package defpackage;

import java.time.Instant;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wi20 {
    public final String a;
    public final String b;
    public final ji20 c;
    public final long d;
    public final vie e;
    public final Instant f;

    public wi20(String str, String str2, ji20 ji20Var, long j, vie vieVar, Instant instant) {
        str.getClass();
        str2.getClass();
        ji20Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = ji20Var;
        this.d = j;
        this.e = vieVar;
        this.f = instant;
    }

    public final z58 a() throws Throwable {
        HashMap map = new HashMap();
        map.put("Keys.VideoUploadWorker.ClientUid", this.a);
        map.put("Keys.VideoUploadWorker.LocalFilePath", this.b);
        map.put("Keys.VideoUploadWorker.ResourceType", this.c.name());
        map.put("Keys.VideoUploadWorker.MapRemoteId", Long.valueOf(this.d));
        vie vieVar = this.e;
        map.put("Keys.VideoUploadWorker.Latitude", Double.valueOf(vieVar != null ? vieVar.b : Double.MIN_VALUE));
        map.put("Keys.VideoUploadWorker.Longitude", Double.valueOf(vieVar != null ? vieVar.c : Double.MIN_VALUE));
        Instant instant = this.f;
        map.put("Keys.VideoUploadWorker.RecordedAt", Long.valueOf(instant != null ? instant.toEpochMilli() : Long.MIN_VALUE));
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        return z58Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wi20) {
            wi20 wi20Var = (wi20) obj;
            if (Intrinsics.f(this.a, wi20Var.a) && Intrinsics.f(this.b, wi20Var.b) && this.c == wi20Var.c && this.d == wi20Var.d && Intrinsics.f(this.e, wi20Var.e) && Intrinsics.f(this.f, wi20Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = u.b((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
        vie vieVar = this.e;
        int iHashCode = (iB + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        Instant instant = this.f;
        return iHashCode + (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        String strA = e92.a(this.d);
        StringBuilder sbW = rr4.w("VideoUploadParams(clientUid=", this.a, ", localFilePath=", this.b, ", resourceType=");
        sbW.append(this.c);
        sbW.append(", mapRemoteId=");
        sbW.append(strA);
        sbW.append(", location=");
        sbW.append(this.e);
        sbW.append(", recordedAt=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
