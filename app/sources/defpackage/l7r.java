package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class l7r {
    public static final String a(a aVar) {
        if (aVar == null) {
            return "unknown";
        }
        if (aVar instanceof a.c) {
            return ((a.c) aVar).getLevel().getApiValue();
        }
        if (aVar instanceof a.C0032a) {
            return String.valueOf(((a.C0032a) aVar).getValue());
        }
        if (aVar instanceof a.d) {
            return "unknown";
        }
        k530.a();
        return null;
    }

    public static final a b(String str) {
        u7r u7rVar;
        Boolean boolO0;
        u7r[] u7rVarArrValues = u7r.values();
        int length = u7rVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                u7rVar = null;
                break;
            }
            u7rVar = u7rVarArrValues[i];
            if (Intrinsics.f(u7rVar.getApiValue(), str)) {
                break;
            }
            i++;
        }
        if (u7rVar != null) {
            return a.Companion.from(u7rVar);
        }
        if (str != null && (boolO0 = StringsKt.o0(str)) != null) {
            a aVarFrom = a.Companion.from(boolO0.booleanValue());
            if (aVarFrom != null) {
                return aVarFrom;
            }
        }
        return a.d.INSTANCE;
    }
}
