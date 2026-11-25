package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nl0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static ol0 a(String str) {
        str.getClass();
        try {
            return ol0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ol0 ol0Var : ol0.values()) {
                if (Intrinsics.f(ol0Var.getAnalyticsValue(), str)) {
                    if (ol0Var == null) {
                        return ol0.Unknown;
                    }
                    return ol0Var;
                }
            }
            ol0Var = null;
            if (ol0Var == null) {
                return ol0.Unknown;
            }
            return ol0Var;
        }
    }
}
