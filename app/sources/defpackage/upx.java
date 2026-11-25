package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class upx extends vzc {
    public final String c;
    public final int d;
    public final zzc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public upx(String str, int i, zzc zzcVar) {
        super(str, i);
        str.getClass();
        this.c = str;
        this.d = i;
        this.e = zzcVar;
    }

    @Override // defpackage.vzc
    public final int a() {
        return this.d;
    }

    @Override // defpackage.vzc
    public final String b() {
        return this.c;
    }

    @Override // defpackage.vzc
    public final boolean c(Filter filter) {
        List<String> suitabilityUids;
        if (filter != null && (suitabilityUids = filter.getSuitabilityUids()) != null) {
            List<String> list = suitabilityUids;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.f((String) it.next(), this.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upx)) {
            return false;
        }
        upx upxVar = (upx) obj;
        return Intrinsics.f(this.c, upxVar.c) && this.d == upxVar.d && Intrinsics.f(this.e, upxVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + d6e.a(this.d, this.c.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.d, "SuitabilityFilterField(uid=", this.c, ", stringResId=", ", infoScreenContentType=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ upx(String str, int i) {
        this(str, i, yzc.a);
    }
}
