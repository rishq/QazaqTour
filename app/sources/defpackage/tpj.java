package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tpj extends x0 {
    public final long d;
    public final List e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpj(String str, List list, long j) {
        super(qh3.i, (byte) 11);
        list.getClass();
        this.d = j;
        this.e = list;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpj)) {
            return false;
        }
        tpj tpjVar = (tpj) obj;
        return this.d == tpjVar.d && Intrinsics.f(this.e, tpjVar.e) && this.f.equals(tpjVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.b(Long.hashCode(this.d) * 31, 31, this.e);
    }

    @Override // defpackage.x0
    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailPhotos(selectedPhotoRemoteId=");
        sb.append(this.d);
        sb.append(", photos=");
        sb.append(this.e);
        return u.q(sb, ", selectionKey=", this.f, ")");
    }
}
