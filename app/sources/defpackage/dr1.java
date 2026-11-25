package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface dr1 {
    void a(int i, int i2, int i3);

    void c(int i, int i2);

    default void d(Object obj, Function2 function2) {
        function2.invoke(j(), obj);
    }

    void f(int i, Object obj);

    Object j();

    void k(int i, Object obj);

    void l(Object obj);

    default void m() {
        Object objJ = j();
        sj5 sj5Var = objJ instanceof sj5 ? (sj5) objJ : null;
        if (sj5Var != null) {
            sj5Var.e();
        }
    }

    void q();

    default void h() {
    }
}
