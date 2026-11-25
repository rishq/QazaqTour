package defpackage;

import java.util.EnumMap;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d6b implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d6b(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new Boolean[((ycd[]) obj).length];
            default:
                zkh zkhVar = (zkh) obj;
                EnumMap enumMap = new EnumMap(l5r.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (l5r l5rVar : l5r.values()) {
                    String strB = l5rVar.getTypeName().b();
                    if (strB == null) {
                        zkh.a(47);
                        throw null;
                    }
                    vcw vcwVarH = zkhVar.k(strB).H();
                    if (vcwVarH == null) {
                        zkh.a(48);
                        throw null;
                    }
                    String strB2 = l5rVar.getArrayTypeName().b();
                    if (strB2 == null) {
                        zkh.a(47);
                        throw null;
                    }
                    vcw vcwVarH2 = zkhVar.k(strB2).H();
                    if (vcwVarH2 == null) {
                        zkh.a(48);
                        throw null;
                    }
                    enumMap.put(l5rVar, vcwVarH2);
                    map.put(vcwVarH, vcwVarH2);
                    map2.put(vcwVarH2, vcwVarH);
                }
                return new ykh(enumMap, map, map2);
        }
    }
}
