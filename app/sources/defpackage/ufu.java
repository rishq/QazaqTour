package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface ufu extends AutoCloseable {
    default boolean C0() {
        return getLong(0) != 0;
    }

    void I(int i, String str);

    String Q0(int i);

    default int a1() {
        return (int) getLong(0);
    }

    void d0(byte[] bArr);

    boolean g1();

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    boolean isNull(int i);

    void p(int i, long j);

    void reset();

    void s(double d, int i);

    void t(int i);

    void v();
}
