package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lhpc;", "", "", "c", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "createdAt", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class hpc {
    public final long a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("created_at")
    private final String createdAt;
    public final wq10 d;
    public final double e;
    public final String f;
    public final kpc g;

    public hpc(long j, long j2, String str, wq10 wq10Var, double d, String str2, kpc kpcVar) {
        str.getClass();
        wq10Var.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.createdAt = str;
        this.d = wq10Var;
        this.e = d;
        this.f = str2;
        this.g = kpcVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hpc)) {
            return false;
        }
        hpc hpcVar = (hpc) obj;
        return this.a == hpcVar.a && this.b == hpcVar.b && Intrinsics.f(this.createdAt, hpcVar.createdAt) && Intrinsics.f(this.d, hpcVar.d) && Double.compare(this.e, hpcVar.e) == 0 && Intrinsics.f(this.f, hpcVar.f) && this.g.equals(hpcVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a(jg3.a(this.e, (this.d.hashCode() + fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.createdAt)) * 31, 31), 31, this.f);
    }

    public final String toString() {
        String str = this.createdAt;
        StringBuilder sbP = fbu.p(this.a, "PhotoGalleryItemModel(id=", ", trailId=");
        jg3.j(this.b, ", createdAt=", str, sbP);
        sbP.append(", user=");
        sbP.append(this.d);
        sbP.append(", photoScore=");
        sbP.append(this.e);
        sbP.append(", url=");
        sbP.append(this.f);
        sbP.append(", photoGalleryType=");
        sbP.append(this.g);
        sbP.append(")");
        return sbP.toString();
    }
}
