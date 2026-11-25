package defpackage;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ja50 {
    public static void a(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void b(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(fbu.f(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static Executor c(Executor executor, z560 z560Var) {
        executor.getClass();
        return executor == y560.zza ? executor : new exs(executor, z560Var, (byte) 1);
    }
}
