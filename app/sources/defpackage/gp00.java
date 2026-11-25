package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface gp00 {
    Object a();

    Object b();

    default boolean c(Object obj, Object obj2) {
        return Intrinsics.f(obj, b()) && Intrinsics.f(obj2, a());
    }
}
