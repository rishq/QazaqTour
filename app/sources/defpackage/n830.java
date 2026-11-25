package defpackage;

import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class n830 {
    public static int a(int i, int i2, int i3) {
        return qh40.o(i) + i2 + i3;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return yk50.b(i) + i2 + i3 + i4;
    }

    public static int c(int i, int i2, int i3, int i4, int i5) {
        return Math.max(((i * i2) / i3) + i4, i5);
    }

    public static h7g d(Parcel parcel) {
        h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
        parcel.recycle();
        return h7gVarN3;
    }

    public static Paint e(boolean z) {
        Paint paint = new Paint();
        paint.setAntiAlias(z);
        return paint;
    }

    public static String f(String str, r5y r5yVar, String str2, r5y r5yVar2) {
        return str + r5yVar + str2 + r5yVar2;
    }

    public static UnsupportedOperationException g(Parcel parcel) {
        vq40.b(parcel);
        return new UnsupportedOperationException();
    }

    public static /* synthetic */ Iterator h() {
        try {
            return Arrays.asList(new uq50[0]).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static void i(int i, String str, String str2) {
        uwm.T(str2, str + i);
    }

    public static void j(String str, String str2, String str3) {
        uwm.T(str3, str2.concat(String.valueOf(str)));
    }

    public static void k(g470 g470Var, Bundle bundle, String str) {
        g470Var.getClass();
        bundle.putLong(str, System.currentTimeMillis());
    }

    public static /* synthetic */ boolean l(Object obj, eey eeyVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o930.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, eeyVar, null)) {
            if (atomicReferenceFieldUpdater.get(obj) != eeyVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean m(AtomicReference atomicReference, yo30 yo30Var) {
        while (!atomicReference.compareAndSet(null, yo30Var)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean n(AtomicReferenceArray atomicReferenceArray, int i, eey eeyVar) {
        while (!atomicReferenceArray.compareAndSet(i, eeyVar, null)) {
            if (atomicReferenceArray.get(i) != eeyVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean o(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, Object obj2, Object obj3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, obj2, obj3)) {
            if (atomicReferenceFieldUpdater.get(obj) != obj2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean p(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nw40 nw40Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nw40Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nw40Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static int q(int i, int i2, int i3) {
        return yk50.b(i) + i2 + i3;
    }

    public static int r(int i, int i2, int i3, int i4) {
        return hh60.b(i) + i2 + i3 + i4;
    }

    public static int s(int i, int i2, int i3) {
        return hh60.b(i) + i2 + i3;
    }

    public static int t(int i, int i2, int i3) {
        return rp60.t(i) + i2 + i3;
    }
}
