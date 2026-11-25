package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t020 {
    public static final r020.b toListItemType(String str) {
        if (Intrinsics.f(str, b40.PRESENTATION_TYPE_MAP)) {
            return r020.b.Map;
        }
        if (Intrinsics.f(str, "track")) {
            return r020.b.Recording;
        }
        k530.m(rr4.l("Invalid map type ", str));
        return null;
    }
}
