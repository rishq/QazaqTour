package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface g170 {
    int A(MediaCodec.BufferInfo bufferInfo);

    void B(int i);

    void D(Bundle bundle);

    int b();

    boolean d(a960 a960Var);

    void e();

    ByteBuffer g(int i);

    MediaFormat i();

    void j();

    void l(Surface surface);

    void m(int i, nz6 nz6Var, long j);

    void o();

    void r(int i, long j, int i2, int i3);

    void w(int i, long j);

    ByteBuffer y(int i);

    void z(int i);
}
