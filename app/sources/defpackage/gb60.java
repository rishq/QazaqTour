package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gb60 {
    public static final qg60 a = qg60.a(new byte[0]);

    public static final qg60 a(int i) {
        return qg60.a(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final qg60 b(int i) {
        return qg60.a(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
