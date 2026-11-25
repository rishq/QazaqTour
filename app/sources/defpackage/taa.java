package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface taa {
    default void C(egh eghVar, Object obj) {
        eghVar.getClass();
        if (eghVar.getDescriptor().c()) {
            v(eghVar, obj);
        } else if (obj == null) {
            u();
        } else {
            A();
            v(eghVar, obj);
        }
    }

    void E(int i);

    void G(String str);

    bl5 b(emv emvVar);

    xzo c();

    void f(double d);

    void h(byte b);

    taa i(emv emvVar);

    void n(emv emvVar, int i);

    void r(long j);

    default bl5 t(emv emvVar, int i) {
        emvVar.getClass();
        return b(emvVar);
    }

    void u();

    default void v(egh eghVar, Object obj) {
        eghVar.getClass();
        eghVar.serialize(this, obj);
    }

    void w(short s);

    void x(boolean z);

    void y(float f);

    void z(char c);

    default void A() {
    }
}
