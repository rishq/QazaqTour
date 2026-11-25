package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m52 {
    public static final int a;

    static {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            fctVar = property != null ? StringsKt.toIntOrNull(property) : null;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Integer num = (Integer) (fctVar instanceof fct ? null : fctVar);
        a = num != null ? num.intValue() : 2097152;
    }
}
