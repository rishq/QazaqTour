package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceUnavailableException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cux {
    public final Object a = new Object();
    public final Size b;
    public final cx9 c;
    public final k34 d;
    public final boolean e;
    public final ww3 f;
    public final tw3 g;
    public final ww3 h;
    public final tw3 i;
    public final tw3 j;
    public final ffg k;
    public kv2 l;
    public bux m;
    public Executor n;

    static {
        Range range = ev2.h;
    }

    public cux(Size size, k34 k34Var, boolean z, cx9 cx9Var, ktx ktxVar) {
        this.b = size;
        this.d = k34Var;
        this.e = z;
        oo3.w("SurfaceRequest's DynamicRange must always be fully specified.", cx9Var.b());
        this.c = cx9Var;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            atomicReference.set(tw3Var);
            tw3Var.a = str.concat("-cancellation");
        } catch (Exception e) {
            ww3Var.a(e);
        }
        tw3 tw3Var2 = (tw3) atomicReference.get();
        tw3Var2.getClass();
        this.j = tw3Var2;
        AtomicReference atomicReference2 = new AtomicReference(null);
        tw3 tw3Var3 = new tw3();
        tw3Var3.c = new k8t();
        ww3 ww3Var2 = new ww3(tw3Var3);
        tw3Var3.b = ww3Var2;
        tw3Var3.a = cy3.class;
        try {
            atomicReference2.set(tw3Var3);
            tw3Var3.a = str.concat("-status");
        } catch (Exception e2) {
            ww3Var2.a(e2);
        }
        this.h = ww3Var2;
        unm unmVar = new unm((Object) tw3Var2, (Object) ww3Var, (byte) 24);
        byte b = 0;
        ww3Var2.k(new b6e(ww3Var2, unmVar, b), pg9.b());
        tw3 tw3Var4 = (tw3) atomicReference2.get();
        tw3Var4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        tw3 tw3Var5 = new tw3();
        tw3Var5.c = new k8t();
        ww3 ww3Var3 = new ww3(tw3Var5);
        tw3Var5.b = ww3Var3;
        tw3Var5.a = cy3.class;
        try {
            atomicReference3.set(tw3Var5);
            tw3Var5.a = str.concat("-Surface");
        } catch (Exception e3) {
            ww3Var3.a(e3);
        }
        this.f = ww3Var3;
        tw3 tw3Var6 = (tw3) atomicReference3.get();
        tw3Var6.getClass();
        this.g = tw3Var6;
        ffg ffgVar = new ffg(this, size);
        this.k = ffgVar;
        lpi lpiVarU = k4q.U(ffgVar.e);
        ww3Var3.k(new b6e(ww3Var3, new tnt(lpiVarU, tw3Var4, str), b), pg9.b());
        lpiVarU.k(new dr8(this, (byte) 1), pg9.b());
        pg9 pg9VarB = pg9.b();
        AtomicReference atomicReference4 = new AtomicReference(null);
        byte b2 = 26;
        ww3 ww3VarG = dl5.G(new qoi(this, atomicReference4, b2));
        ww3VarG.k(new b6e(ww3VarG, new ymg(ktxVar, b2), b), pg9VarB);
        tw3 tw3Var7 = (tw3) atomicReference4.get();
        tw3Var7.getClass();
        this.i = tw3Var7;
    }

    public final void a(final Surface surface, Executor executor, final s96 s96Var) {
        final byte b = 0;
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: ztx
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    Surface surface2 = surface;
                    s96 s96Var2 = s96Var;
                    switch (b2) {
                        case 0:
                            s96Var2.accept(new jv2(2, surface2));
                            break;
                        case 1:
                            s96Var2.accept(new jv2(3, surface2));
                            break;
                        default:
                            s96Var2.accept(new jv2(4, surface2));
                            break;
                    }
                }
            });
            return;
        }
        if (!this.g.a(surface)) {
            ww3 ww3Var = this.f;
            if (!ww3Var.isCancelled()) {
                oo3.D(null, ww3Var.c.isDone());
                try {
                    ww3Var.get();
                    final byte b2 = 1;
                    executor.execute(new Runnable() { // from class: ztx
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            Surface surface2 = surface;
                            s96 s96Var2 = s96Var;
                            switch (b3) {
                                case 0:
                                    s96Var2.accept(new jv2(2, surface2));
                                    break;
                                case 1:
                                    s96Var2.accept(new jv2(3, surface2));
                                    break;
                                default:
                                    s96Var2.accept(new jv2(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final byte b3 = 2;
                    executor.execute(new Runnable() { // from class: ztx
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            Surface surface2 = surface;
                            s96 s96Var2 = s96Var;
                            switch (b4) {
                                case 0:
                                    s96Var2.accept(new jv2(2, surface2));
                                    break;
                                case 1:
                                    s96Var2.accept(new jv2(3, surface2));
                                    break;
                                default:
                                    s96Var2.accept(new jv2(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        zxm zxmVar = new zxm(s96Var, surface, (byte) 25);
        ww3 ww3Var2 = this.h;
        ww3Var2.k(new b6e(ww3Var2, zxmVar, b), executor);
    }

    public final void b(Executor executor, bux buxVar) {
        kv2 kv2Var;
        synchronized (this.a) {
            this.m = buxVar;
            this.n = executor;
            kv2Var = this.l;
        }
        if (kv2Var != null) {
            executor.execute(new ytx(buxVar, kv2Var, (byte) 0));
        }
    }

    public final boolean c() {
        return this.g.b(new DeferrableSurface$SurfaceUnavailableException("Surface request will not complete."));
    }
}
