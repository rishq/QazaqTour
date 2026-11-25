package defpackage;

import com.alltrails.model.MapIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kup {
    public final MapIdentifier a;
    public final qc00 b;
    public final String c;

    public kup(MapIdentifier mapIdentifier, qc00 qc00Var, String str) {
        this.a = mapIdentifier;
        this.b = qc00Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kup)) {
            return false;
        }
        kup kupVar = (kup) obj;
        return this.a.equals(kupVar.a) && this.b == kupVar.b && Intrinsics.f(this.c, kupVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingDownload(mapIdentifier=");
        sb.append(this.a);
        sb.append(", ctaText=");
        sb.append(this.b);
        sb.append(", mapInsetUrl=");
        return u.p(sb, this.c, ")");
    }
}
