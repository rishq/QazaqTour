package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l0e {
    public static final b71 e = b71.d();
    public final Activity a;
    public final un8 b;
    public final HashMap c;
    public boolean d;

    public l0e(Activity activity) {
        un8 un8Var = new un8((byte) 14);
        HashMap map = new HashMap();
        this.d = false;
        this.a = activity;
        this.b = un8Var;
        this.c = map;
    }

    public final yao a() {
        boolean z = this.d;
        b71 b71Var = e;
        if (!z) {
            b71Var.a("No recording has been started.");
            return new yao();
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) ((oh9) this.b.c).c;
        if (sparseIntArrayArr == null) {
            b71Var.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return new yao();
        }
        SparseIntArray sparseIntArray = sparseIntArrayArr[0];
        if (sparseIntArray == null) {
            b71Var.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
            return new yao();
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
            int iKeyAt = sparseIntArray.keyAt(i4);
            int iValueAt = sparseIntArray.valueAt(i4);
            i += iValueAt;
            if (iKeyAt > 700) {
                i3 += iValueAt;
            }
            if (iKeyAt > 16) {
                i2 += iValueAt;
            }
        }
        return new yao(new k0e(i, i2, i3));
    }

    public final void b() {
        boolean z = this.d;
        Activity activity = this.a;
        if (z) {
            e.b("FrameMetricsAggregator is already recording %s", activity.getClass().getSimpleName());
            return;
        }
        oh9 oh9Var = (oh9) this.b.c;
        if (oh9.e == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            oh9.e = handlerThread;
            handlerThread.start();
            oh9.f = new Handler(oh9.e.getLooper());
        }
        for (int i = 0; i <= 8; i++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) oh9Var.c;
            if (sparseIntArrayArr[i] == null && ((1 << i) & (oh9Var.a ? 1 : 0)) != 0) {
                sparseIntArrayArr[i] = new SparseIntArray();
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((j0e) oh9Var.d, oh9.f);
        ((ArrayList) oh9Var.b).add(new WeakReference(activity));
        this.d = true;
    }
}
