package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface zk5 {
    Object A(emv emvVar, int i, egh eghVar, Object obj);

    boolean E(emv emvVar, int i);

    double G(emv emvVar, int i);

    void a(emv emvVar);

    xzo c();

    xh8 e(c5r c5rVar, int i);

    char g(c5r c5rVar, int i);

    byte i(c5r c5rVar, int i);

    String j(emv emvVar, int i);

    Object l(emv emvVar, int i, egh eghVar);

    int n(emv emvVar, int i);

    long r(emv emvVar, int i);

    default int u(emv emvVar) {
        emvVar.getClass();
        return -1;
    }

    float x(emv emvVar, int i);

    int y(emv emvVar);

    short z(c5r c5rVar, int i);
}
