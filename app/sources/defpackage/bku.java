package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bku extends vzc {
    public final String c;
    public final int d;

    public bku(String str, int i) {
        super(str, i);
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
        List<Filter.TrailSavedAndCompleted> trailSavedAndCompleted;
        if (filter == null || (trailSavedAndCompleted = filter.getTrailSavedAndCompleted()) == null) {
            return false;
        }
        List<Filter.TrailSavedAndCompleted> list = trailSavedAndCompleted;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Filter.TrailSavedAndCompleted) it.next()) == Filter.TrailSavedAndCompleted.valueOf(this.c)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bku)) {
            return false;
        }
        bku bkuVar = (bku) obj;
        return this.c.equals(bkuVar.c) && this.d == bkuVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.d, "SavedAndCompletedFilterField(uid=", this.c, ", stringResId=", ")");
    }
}
