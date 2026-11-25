package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class djk {
    public static final List a = iz4.j("metric", "imperial");

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public static final Pair a(String str) {
        Object next;
        String strK0;
        str.getClass();
        Iterator it = a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!c.m(str, "_" + ((String) next), false));
        String str2 = (String) next;
        String strF = str2 != null ? sdx.F(str2.length() + 1, str) : null;
        if (strF != null) {
            strK0 = StringsKt.k0('_', strF, "");
            if (StringsKt.T(strK0)) {
                strK0 = null;
            }
        } else {
            strK0 = null;
        }
        return (str2 == null || strF == null || strK0 == null) ? new Pair(str, null) : new Pair(sdx.F(strK0.length() + 1, strF), d6e.B(strK0, "_", str2));
    }

    public static final nfx b(String str) {
        str.getClass();
        if (c.m(str, ".json", false)) {
            return null;
        }
        String str2 = (String) a(str).b;
        String strM0 = StringsKt.m0('_', str2, "");
        String strI0 = StringsKt.i0('_', str2, "");
        if (StringsKt.T(strM0) || StringsKt.T(strI0)) {
            return null;
        }
        return new nfx(strM0, strI0);
    }
}
