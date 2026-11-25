package defpackage;

import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface pb2 {
    static o42 b(iwg iwgVar, Object obj) {
        return (iwgVar == null || iwgVar.b.isEmpty() || obj == null) ? o42.e : new o42(new Object[]{iwgVar, obj});
    }

    static o42 c(iwg iwgVar, String str, iwg iwgVar2, String str2) {
        if (iwgVar != null) {
            String str3 = iwgVar.b;
            if (!str3.isEmpty()) {
                if (iwgVar2 != null) {
                    String str4 = iwgVar2.b;
                    if (!str4.isEmpty() && str2 != null) {
                        if (str3.equals(str4)) {
                            return b(iwgVar2, str2);
                        }
                        return str3.compareTo(str4) > 0 ? new o42(new Object[]{iwgVar2, str2, iwgVar, str}) : new o42(new Object[]{iwgVar, str, iwgVar2, str2});
                    }
                }
                return b(iwgVar, str);
            }
        }
        return b(iwgVar2, str2);
    }

    Map a();

    void forEach(BiConsumer biConsumer);

    boolean isEmpty();

    int size();
}
