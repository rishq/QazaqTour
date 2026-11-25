package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fr0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static gr0 a(String str) {
        str.getClass();
        try {
            return gr0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (gr0 gr0Var : gr0.values()) {
                if (Intrinsics.f(gr0Var.getAnalyticsValue(), str)) {
                    if (gr0Var == null) {
                        return gr0.Unknown;
                    }
                    return gr0Var;
                }
            }
            gr0Var = null;
            if (gr0Var == null) {
                return gr0.Unknown;
            }
            return gr0Var;
        }
    }
}
