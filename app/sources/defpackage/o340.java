package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.zzauj;
import com.google.android.gms.internal.ads.zzden;
import dalvik.system.DexClassLoader;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o340 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o340(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    private final void a() {
        g470 g470Var;
        qb40 qb40Var;
        long j;
        long j2;
        long j3;
        ms40 ms40Var = (ms40) this.c;
        String strS = ms40.s(ms40Var.f);
        try {
            qa40 qa40Var = xa40.B;
            qb40 qb40Var2 = qb40.d;
            long jLongValue = ((Long) qb40Var2.c.a(qa40Var)).longValue() * 1000;
            long jIntValue = ((Integer) qb40Var2.c.a(xa40.s)).intValue();
            boolean zBooleanValue = ((Boolean) qb40Var2.c.a(xa40.P1)).booleanValue();
            synchronized (ms40Var) {
                g470 g470Var2 = g470.A;
                g470Var2.getClass();
                if (System.currentTimeMillis() - ms40Var.j > jLongValue) {
                    throw new IOException("Timeout reached. Limit: " + jLongValue + " ms");
                }
                if (ms40Var.g) {
                    throw new IOException("Abort requested before buffering finished. ");
                }
                if (!ms40Var.h) {
                    bu60 bu60Var = ms40Var.e.h;
                    if (!(bu60Var != null)) {
                        throw new IOException("ExoPlayer was released during preloading.");
                    }
                    long jW1 = bu60Var.W1();
                    if (jW1 > 0) {
                        long jV1 = ms40Var.e.h.V1();
                        if (jV1 != ms40Var.k) {
                            boolean z = jV1 > 0;
                            String str = ms40Var.f;
                            if (zBooleanValue) {
                                ts40 ts40Var = ms40Var.e;
                                j3 = (ts40Var.t == null || !ts40Var.t.p) ? ts40Var.l : 0L;
                            } else {
                                j3 = -1;
                            }
                            j = jW1;
                            long jT = zBooleanValue ? ms40Var.e.t() : -1L;
                            j2 = jV1;
                            qb40Var = qb40Var2;
                            sp50.b.post(new bs40(ms40Var, str, strS, j2, j, j3, jT, zBooleanValue ? ms40Var.e.o() : -1L, z, ts40.v.get(), ts40.w.get()));
                            ms40Var.k = j2;
                        } else {
                            qb40Var = qb40Var2;
                            j = jW1;
                            j2 = jV1;
                        }
                        if (j2 >= j) {
                            sp50.b.post(new tl30(ms40Var, ms40Var.f, strS, j));
                        } else if (ms40Var.e.l >= jIntValue && j2 > 0) {
                        }
                    } else {
                        qb40Var = qb40Var2;
                    }
                    m170.l.postDelayed(new o340(ms40Var, HttpConstants.CR), ((Long) qb40Var.c.a(xa40.C)).longValue());
                    return;
                }
                g470Var = g470Var2;
                g470Var.y.c.remove(ms40Var.i);
            }
        } catch (Exception e) {
            zvz.W("Failed to preload url " + ms40Var.f + " Exception: " + e.getMessage());
            g470Var = g470.A;
            g470Var.g.g("VideoStreamExoPlayerCache.preload", e);
            ms40Var.release();
            ms40Var.k(ms40Var.f, strS, "error", ms40.t("error", e));
        }
    }

    private final void b() {
        mx40 mx40Var = ((hx40) this.c).c.d;
        synchronized (mx40Var) {
            mx40Var.b();
            mx40Var.j = true;
        }
    }

    private final void c() {
        i050 i050Var = (i050) this.c;
        synchronized (i050Var) {
            try {
                if (i050Var.f.isDone()) {
                    return;
                }
                i050Var.f.d(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        d150 d150Var = (d150) this.c;
        synchronized (d150Var) {
            zvz.T("Timeout waiting for show call succeed to be called.");
            d150Var.y0(new zzden("Timeout for show call succeed."));
            d150Var.f = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean zBooleanValue;
        LinkedHashMap linkedHashMap;
        String strB;
        boolean z = false;
        byte b = 1;
        switch (this.b) {
            case 0:
                if (((p340) this.c).b != null) {
                    return;
                }
                synchronized (p340.c) {
                    if (((p340) this.c).b != null) {
                        return;
                    }
                    try {
                        zBooleanValue = ((Boolean) xa40.w2.e()).booleanValue();
                        break;
                    } catch (IllegalStateException unused) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        try {
                            p340.d = nw50.a(((p340) this.c).a.a, "ADSHIELD");
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                    z = zBooleanValue;
                    ((p340) this.c).b = Boolean.valueOf(z);
                    p340.c.open();
                    return;
                }
            case 1:
                ((n440) this.c).c();
                return;
            case 2:
                c540 c540Var = (c540) this.c;
                try {
                    k440 k440Var = c540Var.a;
                    DexClassLoader dexClassLoader = k440Var.c;
                    byte[] bArr = k440Var.e;
                    String str = c540Var.b;
                    k440Var.d.getClass();
                    Class<?> clsLoadClass = dexClassLoader.loadClass(new String(e0t.S(str, bArr), "UTF-8"));
                    if (clsLoadClass != null) {
                        k440 k440Var2 = c540Var.a;
                        byte[] bArr2 = k440Var2.e;
                        String str2 = c540Var.c;
                        k440Var2.d.getClass();
                        c540Var.d = clsLoadClass.getMethod(new String(e0t.S(str2, bArr2), "UTF-8"), c540Var.e);
                    }
                    break;
                } catch (zzauj | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused3) {
                } finally {
                    c540Var.f.countDown();
                }
                return;
            case 3:
                ((t540) this.c).c(3);
                return;
            case 4:
                synchronized (((a640) this.c).d) {
                    a640 a640Var = (a640) this.c;
                    if (a640Var.e && a640Var.f) {
                        a640Var.e = false;
                        zvz.R("App went background");
                        Iterator it = ((a640) this.c).g.iterator();
                        while (it.hasNext()) {
                            try {
                                ((b640) it.next()).x(false);
                            } catch (Exception e) {
                                zvz.U("", e);
                            }
                        }
                    } else {
                        zvz.R("App is still foreground");
                    }
                    break;
                }
                return;
            case 5:
                sb60.H((sb60) this.c);
                return;
            case 6:
                t040 t040Var = (t040) this.c;
                synchronized (t040Var) {
                    try {
                        wgw wgwVar = (wgw) t040Var.e;
                        if (wgwVar.c) {
                            p540 p540Var = (p540) wgwVar.d;
                            byte[] bArr3 = (byte[]) t040Var.c;
                            n540 n540Var = (n540) p540Var;
                            Parcel parcelL0 = n540Var.l0();
                            parcelL0.writeByteArray(bArr3);
                            n540Var.E1(5, parcelL0);
                            n540 n540Var2 = (n540) ((p540) ((wgw) t040Var.e).d);
                            Parcel parcelL1 = n540Var2.l0();
                            parcelL1.writeInt(0);
                            n540Var2.E1(6, parcelL1);
                            p540 p540Var2 = (p540) ((wgw) t040Var.e).d;
                            int i = t040Var.d;
                            n540 n540Var3 = (n540) p540Var2;
                            Parcel parcelL2 = n540Var3.l0();
                            parcelL2.writeInt(i);
                            n540Var3.E1(7, parcelL2);
                            n540 n540Var4 = (n540) ((p540) ((wgw) t040Var.e).d);
                            Parcel parcelL3 = n540Var4.l0();
                            parcelL3.writeIntArray(null);
                            n540Var4.E1(4, parcelL3);
                            n540 n540Var5 = (n540) ((p540) ((wgw) t040Var.e).d);
                            n540Var5.E1(3, n540Var5.l0());
                        }
                    } catch (RemoteException e2) {
                        zvz.S("Clearcut log failed", e2);
                        return;
                    }
                    break;
                }
                return;
            case 7:
                dl dlVar = (dl) this.c;
                while (true) {
                    try {
                        cb40 cb40Var = (cb40) ((ArrayBlockingQueue) dlVar.c).take();
                        wuc wucVarA = cb40Var.a();
                        if (!TextUtils.isEmpty(wucVarA.a)) {
                            LinkedHashMap linkedHashMap2 = (LinkedHashMap) dlVar.d;
                            synchronized (cb40Var.c) {
                                g470.A.g.c();
                                linkedHashMap = cb40Var.b;
                                break;
                            }
                            dlVar.J(dlVar.H(linkedHashMap2, linkedHashMap), wucVarA);
                        }
                    } catch (InterruptedException e3) {
                        zvz.X("CsiReporter:reporter interrupted", e3);
                        return;
                    }
                }
                break;
            case 8:
                gb40 gb40Var = (gb40) this.c;
                Context context = gb40Var.d;
                if (gb40Var.g != null || context == null || (strB = ew7.b(context)) == null) {
                    return;
                }
                ew7.a(context, strB, gb40Var);
                return;
            case 9:
                ((w4g) this.c).j();
                return;
            case 10:
                yna ynaVar = (yna) this.c;
                if (((z640) ynaVar.c) == null) {
                    return;
                }
                ((z640) ynaVar.c).disconnect();
                Binder.flushPendingCommands();
                return;
            case 11:
                ((fq40) this.c).x();
                return;
            case 12:
                g470.A.y.c.remove((zr40) this.c);
                return;
            case 13:
                a();
                return;
            case 14:
                pt40 pt40Var = ((wt40) this.c).b;
                sk1 sk1Var = pt40Var.b.Q;
                sk1Var.e = true;
                if (sk1Var.d) {
                    sk1Var.d();
                }
                eu30 eu30VarA0 = pt40Var.b.a0();
                if (eu30VarA0 != null) {
                    eu30VarA0.m.removeView(eu30VarA0.g);
                    eu30VarA0.h4(true);
                    return;
                }
                return;
            case 15:
                int i2 = wt40.I;
                dl dlVarC = g470.A.g.c();
                String str3 = (String) this.c;
                if (((HashSet) dlVarC.i).contains(str3)) {
                    return;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("sdkVersion", (String) dlVarC.h);
                linkedHashMap3.put("ue", str3);
                dlVarC.J(dlVarC.H((LinkedHashMap) dlVarC.d, linkedHashMap3), null);
                return;
            case 16:
                lg50 lg50Var = (lg50) this.c;
                u4u u4uVar = g470.A.v;
                u4u.p(new dg50(lg50Var.a, b));
                return;
            case 17:
                ((hx40) this.c).c.d.a();
                return;
            case 18:
                b();
                return;
            case 19:
                cy40 cy40Var = (cy40) this.c;
                ge40 ge40Var = cy40Var.o.d;
                if (ge40Var == null) {
                    return;
                }
                try {
                    mo40 mo40Var = (mo40) cy40Var.q.g();
                    ngn ngnVar = new ngn(cy40Var.j);
                    Parcel parcelL4 = ge40Var.l0();
                    m540.e(parcelL4, mo40Var);
                    m540.e(parcelL4, ngnVar);
                    ge40Var.E1(1, parcelL4);
                    return;
                } catch (RemoteException e4) {
                    zvz.U("RemoteException when notifyAdLoad is called", e4);
                    return;
                }
            case 20:
                ((kz40) this.c).c = false;
                return;
            case 21:
                xz40 xz40Var = (xz40) this.c;
                wgj.Y(xz40Var.d);
                xz40Var.i = true;
                return;
            case 22:
                c();
                return;
            case 23:
                d();
                return;
            case 24:
                ((eu30) this.c).p();
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((e650) this.c).q();
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                k650 k650Var = (k650) this.c;
                if (k650Var.h == null) {
                    View view = new View(k650Var.e.getContext());
                    k650Var.h = view;
                    view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                }
                if (k650Var.e != k650Var.h.getParent()) {
                    k650Var.e.addView(k650Var.h);
                    return;
                }
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                d850 d850Var = (d850) this.c;
                try {
                    d850Var.getClass();
                    cn1.t("#008 Must be called on the main UI thread.");
                    d850Var.d4();
                    x550 x550Var = d850Var.d;
                    if (x550Var != null) {
                        x550Var.p();
                    }
                    d850Var.d = null;
                    d850Var.b = null;
                    d850Var.c = null;
                    d850Var.e = true;
                    return;
                } catch (RemoteException e5) {
                    zvz.Y("#007 Could not call remote method.", e5);
                    return;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str4 = g470.A.g.d().n().e;
                boolean zIsEmpty = TextUtils.isEmpty(str4);
                sp40 sp40Var = (sp40) this.c;
                if (zIsEmpty) {
                    sp40Var.b(new Exception());
                    return;
                } else {
                    sp40Var.a(str4);
                    return;
                }
            default:
                ((ed50) this.c).a();
                return;
        }
    }
}
