package defpackage;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ufy {
    public final cr4 a;
    public final l44 b;
    public final yv8 c;
    public final n27 d;
    public fru e;

    public ufy(cr4 cr4Var, l44 l44Var, yv8 yv8Var, n27 n27Var) {
        l44Var.getClass();
        n27Var.getClass();
        this.a = cr4Var;
        this.b = l44Var;
        this.c = yv8Var;
        this.d = n27Var;
    }

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        o27 o27Var = ((p27) this.d).l;
        z7a z7aVar = o27Var != null ? o27Var.a : null;
        if (z7aVar == null) {
            return;
        }
        z7aVar.b(str, str2);
        fru fruVar = this.e;
        if (fruVar != null) {
            fruVar.invoke();
        }
    }

    public final boolean b(axu axuVar, long j) {
        boolean zB;
        v88 v88Var;
        Integer num;
        o27 o27Var = ((p27) this.d).l;
        z7a z7aVar = o27Var != null ? o27Var.a : null;
        if (z7aVar != null) {
            n27 n27Var = this.d;
            boolean zF = Intrinsics.f(axuVar.a, m4a.d);
            p27 p27Var = (p27) n27Var;
            o27 o27Var2 = p27Var.l;
            if (o27Var2 == null || !o27Var2.a.c()) {
                zB = false;
            } else if (zF) {
                zB = p27Var.b(o27Var2.g, ((Number) p27Var.i.invoke()).intValue(), "span_event");
            } else {
                AtomicInteger atomicInteger = o27Var2.f;
                zdk zdkVar = p27Var.h.c.g;
                int iIntValue = 1000;
                if (zdkVar != null && (v88Var = (v88) zdkVar.e) != null && (num = v88Var.f) != null) {
                    iIntValue = num.intValue();
                }
                zB = p27Var.b(atomicInteger, iIntValue, "span_event");
            }
            if (zB) {
                String str = axuVar.b;
                Set set = v6a.a;
                str.getClass();
                String strConcat = "emb-".concat(str);
                Long lValueOf = Long.valueOf(j);
                Map mapA = axuVar.a();
                d5a d5aVar = axuVar.a;
                d5aVar.getClass();
                boolean zP = z7aVar.p(strConcat, lValueOf, sjk.i(mapA, new Pair("emb.type", d5aVar.a)));
                fru fruVar = this.e;
                if (fruVar != null) {
                    fruVar.invoke();
                }
                return zP;
            }
        }
        return false;
    }
}
