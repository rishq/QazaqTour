package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface xh8 {
    String B();

    int C(emv emvVar);

    boolean D();

    byte F();

    zk5 b(emv emvVar);

    default Object f(egh eghVar) {
        eghVar.getClass();
        return eghVar.deserialize(this);
    }

    int k();

    xh8 m(emv emvVar);

    long o();

    short p();

    float q();

    double s();

    boolean v();

    char w();
}
