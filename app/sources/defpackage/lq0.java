package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lq0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static mq0 a(String str) {
        str.getClass();
        try {
            return mq0.valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (mq0 mq0Var : mq0.values()) {
                if (Intrinsics.f(mq0Var.getAnalyticsValue(), str)) {
                    if (mq0Var == null) {
                        return mq0.Unknown;
                    }
                    return mq0Var;
                }
            }
            mq0Var = null;
            if (mq0Var == null) {
                return mq0.Unknown;
            }
            return mq0Var;
        }
    }
}
