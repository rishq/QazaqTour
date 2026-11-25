package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface nd2 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean b();

    ByteBuffer c();

    void d(md2 md2Var);

    void e(ByteBuffer byteBuffer);

    ld2 f(ld2 ld2Var);

    void g();

    boolean isActive();

    void reset();

    default long h(long j) {
        return j;
    }
}
