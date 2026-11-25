package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface ym3 extends tsw, ReadableByteChannel {
    long C(cs3 cs3Var);

    void D(fm3 fm3Var, long j);

    long D0(xm3 xm3Var);

    String J(long j);

    String N0(Charset charset);

    cs3 R0();

    String W();

    fm3 getBuffer();

    long h1();

    InputStream j1();

    void n(long j);

    cs3 o0(long j);

    int read(byte[] bArr, int i, int i2);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j);

    void skip(long j);

    int t0(cbo cboVar);

    byte[] v0();
}
