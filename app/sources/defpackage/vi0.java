package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vi0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static wi0 a(String str) {
        str.getClass();
        try {
            return wi0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (wi0 wi0Var : wi0.values()) {
                if (Intrinsics.f(wi0Var.getAnalyticsValue(), str)) {
                    if (wi0Var == null) {
                        return wi0.Unknown;
                    }
                    return wi0Var;
                }
            }
            wi0Var = null;
            if (wi0Var == null) {
                return wi0.Unknown;
            }
            return wi0Var;
        }
    }
}
