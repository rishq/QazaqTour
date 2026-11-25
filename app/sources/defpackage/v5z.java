package defpackage;

import java.util.UUID;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v5z implements pyo {
    public static final long d = UUID.randomUUID().getLeastSignificantBits();
    public static final long e = UUID.randomUUID().getLeastSignificantBits();
    public final Integer a;
    public final Integer b;
    public final Function2 c;

    public v5z(Integer num, Integer num2, Function2 function2) {
        this.a = num;
        this.b = num2;
        this.c = function2;
    }

    @Override // defpackage.pyo
    public final Object a(Object obj, Object obj2) {
        Integer num;
        if (obj != null || obj2 != null) {
            if (obj == null && obj2 != null) {
                Integer num2 = this.b;
                if (num2 != null) {
                    return new myo(d, num2.intValue());
                }
            } else if (obj2 == null && obj != null && (num = this.a) != null) {
                return new myo(e, num.intValue());
            }
        }
        return null;
    }
}
