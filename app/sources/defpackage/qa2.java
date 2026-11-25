package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qa2 implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Map c;

    public /* synthetic */ qa2(Map map, byte b) {
        this.b = b;
        this.c = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) map.get(((ggz) obj).getUid());
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 999);
                Integer num2 = (Integer) map.get(((ggz) obj2).getUid());
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : 999));
            case 1:
                Boolean bool = (Boolean) map.get(Long.valueOf(((oum) obj2).a.b));
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                Boolean bool2 = (Boolean) map.get(Long.valueOf(((oum) obj).a.b));
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                return bool.compareTo(bool2);
            default:
                n3l n3lVar = (n3l) map.get((ilq) obj);
                Double dValueOf = Double.valueOf(n3lVar != null ? n3lVar.a : 0.0d);
                n3l n3lVar2 = (n3l) map.get((ilq) obj2);
                return dValueOf.compareTo(Double.valueOf(n3lVar2 != null ? n3lVar2.a : 0.0d));
        }
    }
}
