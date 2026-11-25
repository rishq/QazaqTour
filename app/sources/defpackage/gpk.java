package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface gpk {
    ByteBuffer C(int i);

    void E(ArrayList arrayList);

    void F(vpk vpkVar, Handler handler);

    default boolean G(yuf yufVar) {
        return false;
    }

    void H(ArrayList arrayList);

    void a(int i, nz6 nz6Var, long j, int i2);

    void c(int i, long j, int i2, int i3);

    void f(Bundle bundle);

    void flush();

    MediaFormat h();

    void k();

    void n(int i);

    ByteBuffer p(int i);

    void q(Surface surface);

    void release();

    void s(int i);

    void t(int i, long j);

    int u();

    int v(MediaCodec.BufferInfo bufferInfo);

    default void x(dsy dsyVar) {
        dsyVar.run();
    }
}
