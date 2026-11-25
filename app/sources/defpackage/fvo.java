package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fvo extends v4e implements Function2 {
    public static final fvo b = new fvo(2, hvo.class, "isVisible", "isVisible(Lcom/qazaqtour/shared/page/sections/ui/PageSectionUiState;Ljava/util/Set;)Z", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zContains;
        svo svoVar = (svo) obj;
        Set set = (Set) obj2;
        svoVar.getClass();
        set.getClass();
        if (svoVar instanceof qvo) {
            qvo qvoVar = (qvo) svoVar;
            List<sxo> list = qvoVar.d.b;
            zContains = false;
            if (!list.isEmpty()) {
                for (sxo sxoVar : list) {
                    if (set.contains(qvoVar.a + "-" + Long.valueOf(sxoVar.a))) {
                        zContains = true;
                        break;
                    }
                }
            }
        } else {
            String strC = svoVar.c();
            strC.getClass();
            zContains = set.contains(strC);
        }
        return Boolean.valueOf(zContains);
    }
}
