package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hk0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static ik0 a(String str) {
        str.getClass();
        try {
            return ik0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ik0 ik0Var : ik0.values()) {
                if (Intrinsics.f(ik0Var.getAnalyticsValue(), str)) {
                    if (ik0Var == null) {
                        return ik0.Unknown;
                    }
                    return ik0Var;
                }
            }
            ik0Var = null;
            if (ik0Var == null) {
                return ik0.Unknown;
            }
            return ik0Var;
        }
    }
}
