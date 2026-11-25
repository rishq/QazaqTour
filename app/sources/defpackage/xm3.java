package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface xm3 extends ygw, WritableByteChannel {
    xm3 F(cs3 cs3Var);

    xm3 L(String str);

    xm3 P0(long j);

    long f1(tsw tswVar);

    @Override // defpackage.ygw, java.io.Flushable
    void flush();

    fm3 getBuffer();

    xm3 h0(long j);

    xm3 k();

    OutputStream outputStream();

    xm3 write(byte[] bArr);

    xm3 write(byte[] bArr, int i, int i2);

    xm3 writeByte(int i);

    xm3 writeInt(int i);

    xm3 writeShort(int i);
}
