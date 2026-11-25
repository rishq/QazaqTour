package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bt0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static ct0 a(String str) {
        str.getClass();
        try {
            return ct0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ct0 ct0Var : ct0.values()) {
                if (Intrinsics.f(ct0Var.getAnalyticsValue(), str)) {
                    if (ct0Var == null) {
                        return ct0.Unknown;
                    }
                    return ct0Var;
                }
            }
            ct0Var = null;
            if (ct0Var == null) {
                return ct0.Unknown;
            }
            return ct0Var;
        }
    }
}
