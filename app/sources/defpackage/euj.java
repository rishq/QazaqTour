package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class euj {
    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
    public static fuj a(String str) {
        for (fuj fujVar : fuj.values()) {
            if (Intrinsics.f(fujVar.name(), str)) {
                if (fujVar == null) {
                    return fuj.THREE_D_MAPS;
                }
                return fujVar;
            }
        }
        fujVar = null;
        if (fujVar == null) {
            return fuj.THREE_D_MAPS;
        }
        return fujVar;
    }
}
