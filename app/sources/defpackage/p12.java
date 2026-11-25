package defpackage;

import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface p12 {
    List a();

    default boolean b() {
        return e() > 0;
    }

    default UUID c() {
        return new UUID(1L, getId());
    }

    m22 d();

    int e();

    default String f() {
        return d6e.i(getId(), "area:");
    }

    default long getId() {
        return d().a;
    }

    String getName();
}
