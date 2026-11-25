package bo.p000app;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¨\u0006\u0002"}, d2 = {"Ljava/math/BigDecimal;", "a", "android-sdk-base_release"}, k = 2, mv = {1, 6, 0})
public abstract class q3 {
    public static final BigDecimal a(BigDecimal bigDecimal) {
        bigDecimal.getClass();
        BigDecimal scale = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        scale.getClass();
        return scale;
    }
}
