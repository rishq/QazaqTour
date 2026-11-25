package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lsk {
    public final boolean a;
    public final List b;

    public lsk(boolean z, List list) {
        list.getClass();
        this.a = z;
        this.b = list;
    }

    public final ArrayList a() {
        List<oqk> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (oqk oqkVar : list) {
            String str = null;
            if (oqkVar != null) {
                if (oqkVar instanceof nqk) {
                    str = ((nqk) oqkVar).b;
                } else if (oqkVar instanceof lqk) {
                    str = ((lqk) oqkVar).b;
                } else if (oqkVar instanceof kqk) {
                    str = ((kqk) oqkVar).b;
                } else if (!(oqkVar instanceof mqk)) {
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            k530.a();
            return null;
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lsk)) {
            return false;
        }
        lsk lskVar = (lsk) obj;
        return this.a == lskVar.a && Intrinsics.f(this.b, lskVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MediaToolboxState(isBusy=" + this.a + ", mediaMetaData=" + this.b + ")";
    }
}
