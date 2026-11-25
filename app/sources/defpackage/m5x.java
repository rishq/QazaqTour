package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m5x {
    public static final m5x PACKED;
    public static final m5x SPREAD;
    public static final m5x SPREAD_INSIDE;
    public static final /* synthetic */ m5x[] b;
    public static Map<String, m5x> chainMap;
    public static Map<String, Integer> valueMap;

    static {
        m5x m5xVar = new m5x("SPREAD", 0);
        SPREAD = m5xVar;
        m5x m5xVar2 = new m5x("SPREAD_INSIDE", 1);
        SPREAD_INSIDE = m5xVar2;
        m5x m5xVar3 = new m5x("PACKED", 2);
        PACKED = m5xVar3;
        b = new m5x[]{m5xVar, m5xVar2, m5xVar3};
        chainMap = new HashMap();
        valueMap = new HashMap();
        chainMap.put("packed", m5xVar3);
        chainMap.put("spread_inside", m5xVar2);
        chainMap.put("spread", m5xVar);
        valueMap.put("packed", 2);
        valueMap.put("spread_inside", 1);
        valueMap.put("spread", 0);
    }

    public static m5x getChainByString(String str) {
        if (chainMap.containsKey(str)) {
            return chainMap.get(str);
        }
        return null;
    }

    public static int getValueByString(String str) {
        if (valueMap.containsKey(str)) {
            return valueMap.get(str).intValue();
        }
        return -1;
    }

    public static m5x valueOf(String str) {
        return (m5x) Enum.valueOf(m5x.class, str);
    }

    public static m5x[] values() {
        return (m5x[]) b.clone();
    }
}
