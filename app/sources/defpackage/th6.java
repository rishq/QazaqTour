package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class th6 {
    public static vh6 a(String str) {
        if (Intrinsics.f(str, "private")) {
            return vh6.PRIVATE;
        }
        return Intrinsics.f(str, "public") ? vh6.PUBLIC : vh6.OTHER;
    }
}
