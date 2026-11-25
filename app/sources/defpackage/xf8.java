package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xf8 {
    public final cg8 a;
    public final ArrayList b;
    public long c;
    public final ArrayList d;
    public final ycd e;

    public xf8(cg8 cg8Var) {
        Object fctVar;
        ArrayList arrayListO0;
        this.a = cg8Var;
        if (cg8Var.a()) {
            try {
                ect ectVar = gct.c;
                u8h u8hVar = cg8Var.a;
                String str = (String) cg8Var.b.getValue(cg8Var, cg8.f[0]);
                u8hVar.getClass();
                fctVar = (List) u8hVar.b(new a52(wf8.Companion.serializer(), (byte) 0), str);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            arrayListO0 = CollectionsKt.O0((List) (fctVar instanceof fct ? y9a.b : fctVar));
        } else {
            arrayListO0 = new ArrayList();
        }
        this.b = arrayListO0;
        long jLongValue = 5000;
        if (this.a.a()) {
            cg8 cg8Var2 = this.a;
            long jLongValue2 = ((Number) cg8Var2.c.getValue(cg8Var2, cg8.f[1])).longValue();
            Long lValueOf = jLongValue2 == -1 ? null : Long.valueOf(jLongValue2);
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                wf8 wf8Var = (wf8) CollectionsKt.firstOrNull(arrayListO0);
                Long lValueOf2 = wf8Var != null ? Long.valueOf(wf8Var.c) : null;
                if (lValueOf2 != null) {
                    jLongValue = lValueOf2.longValue();
                }
            }
        }
        this.c = jLongValue;
        this.d = arrayListO0;
        this.e = this.a.e;
    }
}
