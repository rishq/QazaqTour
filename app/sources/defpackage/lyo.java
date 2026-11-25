package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyo extends kyo {
    public static final i9n m = new i9n((byte) 8);

    /* JADX WARN: Illegal instructions before constructor call */
    public lyo(m7i m7iVar, zvz zvzVar, iyo iyoVar, Function2 function2, Context context, skd skdVar, Integer num, Integer num2, int i) {
        Integer num3 = (i & 64) != 0 ? null : num;
        Integer num4 = (i & 128) == 0 ? num2 : null;
        m7iVar.getClass();
        zvzVar.getClass();
        context.getClass();
        super(m7iVar, zvzVar, iyoVar, new v5z(num3, num4, function2), m, new nu50(context, (byte) 5), skdVar);
    }
}
