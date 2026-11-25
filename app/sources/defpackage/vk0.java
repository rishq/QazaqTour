package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vk0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static wk0 a(String str) {
        str.getClass();
        try {
            return wk0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (wk0 wk0Var : wk0.values()) {
                if (Intrinsics.f(wk0Var.getAnalyticsValue(), str)) {
                    if (wk0Var == null) {
                        return wk0.Unknown;
                    }
                    return wk0Var;
                }
            }
            wk0Var = null;
            if (wk0Var == null) {
                return wk0.Unknown;
            }
            return wk0Var;
        }
    }
}
