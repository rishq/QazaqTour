package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class itx {
    public static final kcx e = kcx.DEFAULT;
    public static final etx[] f = {etx.S720P_16_9, etx.S1080P_4_3, etx.S1080P_16_9, etx.S1440P_16_9, etx.UHD, etx.X_VGA};
    public static final Map g;
    public static final LinkedHashMap h;
    public final gtx a;
    public final etx b;
    public final kcx c;
    public final int d;

    static {
        Map mapE = sjk.e(new Pair(gtx.YUV, 35), new Pair(gtx.JPEG, 256), new Pair(gtx.JPEG_R, 4101), new Pair(gtx.RAW, 32), new Pair(gtx.PRIV, 34));
        g = mapE;
        Set<Map.Entry> setEntrySet = mapE.entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (gtx) entry.getKey());
        }
        h = linkedHashMap;
    }

    public itx(gtx gtxVar, etx etxVar, kcx kcxVar) {
        gtxVar.getClass();
        etxVar.getClass();
        kcxVar.getClass();
        this.a = gtxVar;
        this.b = etxVar;
        this.c = kcxVar;
        Integer num = (Integer) g.get(gtxVar);
        this.d = num != null ? num.intValue() : 0;
    }

    public static final itx a(gtx gtxVar, etx etxVar) {
        gtxVar.getClass();
        etxVar.getClass();
        return x2j.N(gtxVar, etxVar, e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof itx)) {
            return false;
        }
        itx itxVar = (itx) obj;
        return this.a == itxVar.a && this.b == itxVar.b && this.c == itxVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
