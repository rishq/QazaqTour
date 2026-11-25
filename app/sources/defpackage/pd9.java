package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lpd9;", "Lvwl;", "Lod9;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@twl("dialog")
public final class pd9 extends vwl {
    @Override // defpackage.vwl
    public final enl a() {
        gh5 gh5Var = uh5.a;
        return new od9(this);
    }

    @Override // defpackage.vwl
    public final void d(List list, nol nolVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().g((nml) it.next());
        }
    }

    @Override // defpackage.vwl
    public final void i(nml nmlVar, boolean z) {
        b().e(nmlVar, z);
        int iX = CollectionsKt.X(nmlVar, (Iterable) b().f.b.getValue());
        int i = 0;
        for (Object obj : (Iterable) b().f.b.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            nml nmlVar2 = (nml) obj;
            if (i > iX) {
                b().b(nmlVar2);
            }
            i = i2;
        }
    }
}
