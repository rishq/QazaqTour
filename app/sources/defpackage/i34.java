package defpackage;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface i34 {
    Set a();

    int b();

    String c();

    default void d(n640 n640Var) {
        n640Var.getClass();
        u2j.c = n640Var;
    }

    Rect e();

    int f();

    List g(int i);

    xqi getCameraState();

    Object h();

    jkh i();

    List j(int i);

    Set k();

    void l(p14 p14Var);

    void m(Executor executor, hy3 hy3Var);

    String o();

    int p(int i);

    Set q();

    default i34 n() {
        return this;
    }
}
