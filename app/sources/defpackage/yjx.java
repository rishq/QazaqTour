package defpackage;

import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.view.View;
import androidx.media3.common.a;
import com.mapbox.maps.ImageContent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class yjx {
    public static /* synthetic */ int A(cwx cwxVar) {
        if (cwxVar instanceof bwx) {
            return 0;
        }
        if (cwxVar instanceof zvx) {
            return 1;
        }
        return cwxVar instanceof awx ? 2 : -2;
    }

    public static /* synthetic */ int B(d4y d4yVar) {
        if (d4yVar == null) {
            return -1;
        }
        if (d4yVar instanceof c4y) {
            return 0;
        }
        return d4yVar instanceof b4y ? 1 : -2;
    }

    public static /* synthetic */ int C(biz bizVar) {
        if (bizVar == null) {
            return -1;
        }
        if (bizVar instanceof zhz) {
            return 0;
        }
        return bizVar instanceof aiz ? 1 : -2;
    }

    public static /* synthetic */ int D(d4y d4yVar) {
        if (d4yVar instanceof c4y) {
            return 0;
        }
        return d4yVar instanceof b4y ? 1 : -2;
    }

    public static int a(int i, int i2, Map map) {
        return (map.hashCode() + i) * i2;
    }

    public static int b(qjj qjjVar, int i, ufu ufuVar, int i2, int i3, int i4) {
        ufuVar.p(i2, qjjVar.f(i));
        return i3 + i4;
    }

    public static ufu c(qjj qjjVar, StringBuilder sb, String str, ofu ofuVar) {
        p45.l(qjjVar.i(), sb);
        sb.append(str);
        return ofuVar.i1(sb.toString());
    }

    public static euw d(fw6 fw6Var, ll20 ll20Var, el20 el20Var, fw6 fw6Var2) {
        fw6Var.getClass();
        return new euw(ll20Var, el20Var, fw6Var2);
    }

    public static dtx e(gtx gtxVar, etx etxVar, dtx dtxVar, ArrayList arrayList, dtx dtxVar2) {
        dtxVar.a(itx.a(gtxVar, etxVar));
        arrayList.add(dtxVar2);
        return new dtx();
    }

    public static dtx f(ArrayList arrayList, dtx dtxVar) {
        arrayList.add(dtxVar);
        return new dtx();
    }

    public static apy g(String str, String str2) {
        str.getClass();
        return new apy(str2);
    }

    public static bpy h(int i, int i2, wce wceVar) {
        wceVar.F0(i);
        return new bpy(i2);
    }

    public static String i(String str, String str2, Throwable th) {
        return str + th + str2;
    }

    public static String j(String str, String str2, List list) {
        return str + list + str2;
    }

    public static String k(String str, boolean z, String str2, boolean z2, String str3) {
        return str + z + str2 + z2 + str3;
    }

    public static String l(StringBuilder sb, List list, String str, ImageContent imageContent, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(imageContent);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder m(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder n(long j, String str, String str2, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        sb.append(i);
        return sb;
    }

    public static StringBuilder o(String str, int i, String str2, List list, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
        return sb;
    }

    public static NoWhenBranchMatchedException p(wce wceVar, int i, boolean z) {
        wceVar.F0(i);
        wceVar.w(z);
        return new NoWhenBranchMatchedException();
    }

    public static void q(int i, int i2, int i3, HashMap map, String str) {
        map.put(str, Integer.valueOf(Color.rgb(i, i2, i3)));
    }

    public static /* synthetic */ void r(mi3 mi3Var) {
        throw new ClassCastException();
    }

    public static void s(nud nudVar, jbz jbzVar) {
        jbzVar.d(new a(nudVar));
    }

    public static void t(gtx gtxVar, etx etxVar, dtx dtxVar, gtx gtxVar2, etx etxVar2) {
        dtxVar.a(itx.a(gtxVar, etxVar));
        dtxVar.a(itx.a(gtxVar2, etxVar2));
    }

    public static /* synthetic */ void u(View view) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void v(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                qfu.e();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void w(StringBuilder sb, String str, String str2, List list, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
    }

    public static /* synthetic */ boolean x(AtomicReference atomicReference, bix bixVar, bix bixVar2) {
        while (!atomicReference.compareAndSet(bixVar, bixVar2)) {
            if (atomicReference.get() != bixVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int y(qzi qziVar) {
        if (qziVar == null) {
            return -1;
        }
        if (qziVar instanceof hzi) {
            return 0;
        }
        return qziVar instanceof kzi ? 1 : -2;
    }

    public static /* synthetic */ int z(w7s w7sVar) {
        if (w7sVar == null) {
            return -1;
        }
        if (w7sVar instanceof v7s) {
            return 0;
        }
        return w7sVar instanceof u7s ? 1 : -2;
    }
}
