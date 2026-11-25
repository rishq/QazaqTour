package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mn3 {
    public static nn3 a() {
        for (nn3 nn3Var : nn3.getEntries()) {
            if (Intrinsics.f(nn3Var.getFlavorName(), "production")) {
                return nn3Var;
            }
        }
        wg3.r("Collection contains no element matching the predicate.");
        return null;
    }
}
