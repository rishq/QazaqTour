package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface k34 extends i04, gq10 {
    @Override // defpackage.i04
    default i34 a() {
        return g();
    }

    o24 d();

    default h24 e() {
        return k24.a;
    }

    i34 g();

    rgn getCameraState();

    default boolean h() {
        return a().f() == 0;
    }

    void k(ArrayList arrayList);

    void l(ArrayList arrayList);

    default boolean n() {
        return true;
    }

    lpi release();

    default void m() {
    }

    default void b(h24 h24Var) {
    }

    default void f(boolean z) {
    }

    default void o(boolean z) {
    }
}
