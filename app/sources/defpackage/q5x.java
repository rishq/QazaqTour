package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q5x {
    public static final q5x ALIGNED;
    public static final q5x CHAIN;
    public static final q5x NONE;
    public static final /* synthetic */ q5x[] b;
    public static Map<String, Integer> valueMap;
    public static Map<String, q5x> wrapMap;

    static {
        q5x q5xVar = new q5x("NONE", 0);
        NONE = q5xVar;
        q5x q5xVar2 = new q5x("CHAIN", 1);
        CHAIN = q5xVar2;
        q5x q5xVar3 = new q5x("ALIGNED", 2);
        ALIGNED = q5xVar3;
        b = new q5x[]{q5xVar, q5xVar2, q5xVar3};
        wrapMap = new HashMap();
        valueMap = new HashMap();
        wrapMap.put("none", q5xVar);
        wrapMap.put("chain", q5xVar2);
        wrapMap.put("aligned", q5xVar3);
        valueMap.put("none", 0);
        valueMap.put("chain", 3);
        valueMap.put("aligned", 2);
    }

    public static q5x getChainByString(String str) {
        if (wrapMap.containsKey(str)) {
            return wrapMap.get(str);
        }
        return null;
    }

    public static int getValueByString(String str) {
        if (valueMap.containsKey(str)) {
            return valueMap.get(str).intValue();
        }
        return -1;
    }

    public static q5x valueOf(String str) {
        return (q5x) Enum.valueOf(q5x.class, str);
    }

    public static q5x[] values() {
        return (q5x[]) b.clone();
    }
}
