package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hc3 implements to6 {
    public final Context b;
    public final WeakReference c;
    public final Uri d;
    public final Bitmap e;
    public final float[] f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final dx6 q;
    public final Bitmap.CompressFormat r;
    public final int s;
    public final Uri t;
    public u7h u;

    public hc3(Context context, WeakReference weakReference, Uri uri, Bitmap bitmap, float[] fArr, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, boolean z2, boolean z3, dx6 dx6Var, Bitmap.CompressFormat compressFormat, int i8, Uri uri2) {
        context.getClass();
        fArr.getClass();
        dx6Var.getClass();
        compressFormat.getClass();
        this.b = context;
        this.c = weakReference;
        this.d = uri;
        this.e = bitmap;
        this.f = fArr;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = z;
        this.k = i4;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.o = z2;
        this.p = z3;
        this.q = dx6Var;
        this.r = compressFormat;
        this.s = i8;
        this.t = uri2;
        this.u = cn3.h();
    }

    public final Object a(gc3 gc3Var, lwx lwxVar) {
        pi9 pi9Var = pi9.a;
        Object objK0 = ln1.K0(boj.a, new qs((Object) this, (Object) gc3Var, (Continuation) null, (byte) 6), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        pi9 pi9Var = pi9.a;
        return boj.a.plus(this.u);
    }
}
