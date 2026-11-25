package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface svb {
    boolean c();

    boolean d();

    default svb e(Function1 function1) {
        if (this instanceof rvb) {
            return (svb) function1.invoke(rvb.a((rvb) this, false, false, false, false, false, 15));
        }
        k530.f("Invalid state type, expected ExploreStateArea.Impl");
        return null;
    }

    boolean f();

    boolean j();

    boolean k();
}
