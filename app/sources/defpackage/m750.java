package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m750 {
    public final qi40 a;
    public final vl8 b;
    public final pp40 c;

    public m750(qi40 qi40Var, vl8 vl8Var, pp40 pp40Var) {
        this.a = qi40Var;
        this.b = vl8Var;
        this.c = pp40Var;
    }

    public final Bitmap a(byte[] bArr, BitmapFactory.Options options) {
        this.b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (bitmapDecodeByteArray != null) {
            long j = jElapsedRealtime2 - jElapsedRealtime;
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            int allocationByteCount = bitmapDecodeByteArray.getAllocationByteCount();
            boolean z = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sbS = d6e.s(width, height, "Decoded image w: ", " h:", " bytes: ");
            sbS.append(allocationByteCount);
            sbS.append(" time: ");
            sbS.append(j);
            sbS.append(" on ui thread: ");
            sbS.append(z);
            zvz.N(sbS.toString());
        }
        return bitmapDecodeByteArray;
    }
}
