package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zh extends vzc {
    public final String c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(String str, int i) {
        super(str, i);
        str.getClass();
        this.c = str;
        this.d = i;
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
        List<String> activityUids;
        if (filter != null && (activityUids = filter.getActivityUids()) != null) {
            List<String> list = activityUids;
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
        if (!(obj instanceof zh)) {
            return false;
        }
        zh zhVar = (zh) obj;
        return Intrinsics.f(this.c, zhVar.c) && this.d == zhVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.d, "ActivityFilterField(uid=", this.c, ", stringResId=", ")");
    }
}
