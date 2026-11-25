package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class er3 implements oat {
    public static final owm e = new owm((byte) 9);
    public final Context a;
    public final ArrayList b;
    public final owm c = e;
    public final ijc d;

    public er3(Context context, ArrayList arrayList, xc3 xc3Var, lwh lwhVar) {
        this.a = context.getApplicationContext();
        this.b = arrayList;
        this.d = new ijc(xc3Var, lwhVar);
    }

    public static int d(vze vzeVar, int i, int i2) {
        int iMin = Math.min(vzeVar.g / i2, vzeVar.f / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbS = d6e.s(iMax, i, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            sbS.append(i2);
            sbS.append("], actual dimens: [");
            sbS.append(vzeVar.f);
            sbS.append("x");
            sbS.append(vzeVar.g);
            sbS.append("]");
            Log.v("BufferGifDecoder", sbS.toString());
        }
        return iMax;
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        return !((Boolean) bboVar.c(xze.b)).booleanValue() && cd2.A(this.b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    @Override // defpackage.oat
    public final iat b(Object obj, int i, int i2, bbo bboVar) {
        wze wzeVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        owm owmVar = this.c;
        synchronized (owmVar) {
            try {
                wze wzeVar2 = (wze) ((ArrayDeque) owmVar.c).poll();
                if (wzeVar2 == null) {
                    wzeVar2 = new wze();
                }
                wzeVar = wzeVar2;
                wzeVar.b = null;
                Arrays.fill(wzeVar.a, (byte) 0);
                wzeVar.c = new vze();
                wzeVar.d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                wzeVar.b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                wzeVar.b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i, i2, wzeVar, bboVar);
        } finally {
            this.c.k0(wzeVar);
        }
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:577)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:603)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final pze c(ByteBuffer byteBuffer, int i, int i2, wze wzeVar, bbo bboVar) {
        StringBuilder sb;
        g2x g2xVar;
        Bitmap.Config config;
        int i3 = mfj.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            vze vzeVarB = wzeVar.b();
            if (vzeVarB.c > 0 && !vzeVarB.b) {
                Bitmap.Config config2 = bboVar.c(xze.a) == mh8.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                g2x g2xVar2 = new g2x(this.d, vzeVarB, byteBuffer, d(vzeVarB, i, i2));
                Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
                if (config2 == config3 || config2 == (config = Bitmap.Config.RGB_565)) {
                    g2xVar = g2xVar2;
                    g2xVar.t = config2;
                } else {
                    g2xVar = g2xVar2;
                    vaz.n("Unsupported format: ", config2, ", must be one of ", config3, " or ", config);
                }
                g2xVar.k = (g2xVar.k + 1) % g2xVar.l.c;
                Bitmap bitmapB = g2xVar.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(mfj.a(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                pze pzeVar = new pze(new oze(new ng3(new uze(a.a(this.a), g2xVar, i, i2, bitmapB))), (byte) 0);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + mfj.a(jElapsedRealtimeNanos));
                }
                return pzeVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(mfj.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + mfj.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }
}
