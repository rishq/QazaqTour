package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dd0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static ed0 a(String str) {
        str.getClass();
        try {
            return ed0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ed0 ed0Var : ed0.values()) {
                if (Intrinsics.f(ed0Var.getAnalyticsValue(), str)) {
                    if (ed0Var == null) {
                        return ed0.Unknown;
                    }
                    return ed0Var;
                }
            }
            ed0Var = null;
            if (ed0Var == null) {
                return ed0.Unknown;
            }
            return ed0Var;
        }
    }
}
