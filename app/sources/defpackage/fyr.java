package defpackage;

import com.alltrails.model.filter.Filter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fyr extends vzc {
    public hyr c;

    @Override // defpackage.vzc
    public final boolean c(Filter filter) {
        if ((filter != null ? filter.getMinimumRating() : null) != null) {
            return !Intrinsics.a(hyr.Any.getQueryValue(), filter.getMinimumRating());
        }
        return false;
    }
}
