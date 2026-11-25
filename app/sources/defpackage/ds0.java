package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ds0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static es0 a(String str) {
        str.getClass();
        try {
            return es0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (es0 es0Var : es0.values()) {
                if (Intrinsics.f(es0Var.getAnalyticsValue(), str)) {
                    if (es0Var == null) {
                        return es0.Unknown;
                    }
                    return es0Var;
                }
            }
            es0Var = null;
            if (es0Var == null) {
                return es0.Unknown;
            }
            return es0Var;
        }
    }
}
