package defpackage;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gse implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j7k c;

    public /* synthetic */ gse(j7k j7kVar, byte b) {
        this.b = b;
        this.c = j7kVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        j7k j7kVar = this.c;
        switch (b) {
            case 0:
                return Integer.valueOf(j7kVar.a.indexOf(((qlo) obj2).name())).compareTo(Integer.valueOf(j7kVar.a.indexOf(((qlo) obj).name())));
            default:
                List list = j7kVar.a;
                int iIndexOf = list.indexOf(((mko) obj).a);
                Integer numValueOf = Integer.valueOf(iIndexOf);
                if (iIndexOf < 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
                int iIndexOf2 = list.indexOf(((mko) obj2).a);
                Integer numValueOf3 = iIndexOf2 >= 0 ? Integer.valueOf(iIndexOf2) : null;
                return numValueOf2.compareTo(Integer.valueOf(numValueOf3 != null ? numValueOf3.intValue() : Integer.MAX_VALUE));
        }
    }
}
