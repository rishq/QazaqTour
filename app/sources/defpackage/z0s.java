package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface z0s extends lq5 {
    @Override // defpackage.lq5
    default void a(e30 e30Var) {
        getConfig().a(e30Var);
    }

    @Override // defpackage.lq5
    default Object b(er2 er2Var, Object obj) {
        return getConfig().b(er2Var, obj);
    }

    @Override // defpackage.lq5
    default Set c() {
        return getConfig().c();
    }

    @Override // defpackage.lq5
    default Set d(er2 er2Var) {
        return getConfig().d(er2Var);
    }

    @Override // defpackage.lq5
    default boolean e(er2 er2Var) {
        return getConfig().e(er2Var);
    }

    @Override // defpackage.lq5
    default jq5 f(er2 er2Var) {
        return getConfig().f(er2Var);
    }

    @Override // defpackage.lq5
    default Object g(er2 er2Var) {
        return getConfig().g(er2Var);
    }

    lq5 getConfig();

    @Override // defpackage.lq5
    default Object h(er2 er2Var, jq5 jq5Var) {
        return getConfig().h(er2Var, jq5Var);
    }
}
