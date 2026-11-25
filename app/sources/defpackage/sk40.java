package defpackage;

import android.app.ActivityManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.auth.blockstore.StoreBytesData;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sk40 implements a350, c660, o7o, spi, bz40, n560, zz50, iys {
    public final Object b;

    public sk40(hd40 hd40Var) {
        this.b = hd40Var;
        try {
            h7g h7gVarD = hd40Var.d();
            if (h7gVarD != null) {
            }
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        try {
            ((hd40) this.b).c();
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
        try {
            ((hd40) this.b).g();
        } catch (RemoteException e3) {
            zvz.U("", e3);
        }
        try {
            ((hd40) this.b).k();
        } catch (RemoteException e4) {
            zvz.U("", e4);
        }
        try {
            ((hd40) this.b).i();
        } catch (RemoteException e5) {
            zvz.U("", e5);
        }
    }

    public static sk40 l(byte[] bArr) {
        return new sk40(qg60.a(bArr));
    }

    public static sk40 p(int i) {
        t0b t0bVar = ub60.a;
        byte[] bArr = new byte[i];
        ((SecureRandom) ub60.a.get()).nextBytes(bArr);
        return new sk40(qg60.a(bArr));
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((b150) obj).s((zze) this.b);
    }

    @Override // defpackage.bz40
    /* JADX INFO: renamed from: b */
    public zf50 mo666b() {
        return ((gt40) this.b).q();
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        try {
            gt40 gt40Var = (gt40) ((List) obj).get(0);
            if (gt40Var == null) {
                return;
            }
            try {
                d750 d750Var = (d750) this.b;
                d750Var.d.execute(new ot40(gt40Var, (byte) 4));
                return;
            } catch (ClassCastException e) {
                e = e;
            }
        } catch (ClassCastException | IndexOutOfBoundsException e2) {
            e = e2;
        }
        if (((Boolean) qb40.d.c.a(xa40.c5)).booleanValue()) {
            g470.A.g.h("omid native display exp", e);
        }
    }

    @Override // defpackage.zz50
    public /* bridge */ /* synthetic */ Iterator d(fe20 fe20Var, CharSequence charSequence) {
        return new wz50(charSequence, ((kz50) this.b).e(charSequence), (byte) 1);
    }

    @Override // defpackage.o7o
    public void e() {
        try {
            j370 j370Var = (j370) ((i6g) this.b);
            Parcel parcelE1 = j370Var.E1();
            try {
                j370Var.c.transact(2, parcelE1, null, 1);
            } finally {
                parcelE1.recycle();
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // defpackage.n560
    public void g() {
        ((w050) ((hv40) this.b).l.g()).f0();
    }

    @Override // defpackage.spi
    public /* bridge */ /* synthetic */ void h(Object obj) {
        ((u9j) obj).onLocationChanged((Location) this.b);
    }

    @Override // defpackage.n560
    public void i() {
        hv40 hv40Var = (hv40) this.b;
        ((f150) hv40Var.h.g()).i();
        ((p450) hv40Var.n.g()).i();
    }

    public void j() {
        vv60 vv60Var = (vv60) this.b;
        vv60Var.S1();
        uj60 uj60VarK1 = vv60Var.K1();
        ln60 ln60Var = (ln60) vv60Var.c;
        ln60Var.o.getClass();
        if (uj60VarK1.Z1(System.currentTimeMillis())) {
            vv60Var.K1().o.c(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                vv60Var.j().p.b("Detected application was in foreground");
                ln60Var.o.getClass();
                m(System.currentTimeMillis());
            }
        }
    }

    public void k(long j) {
        vv60 vv60Var = (vv60) this.b;
        vv60Var.S1();
        vv60Var.Y0();
        if (vv60Var.K1().Z1(j)) {
            vv60Var.K1().o.c(true);
            ((ln60) vv60Var.c).o().d2();
        }
        vv60Var.K1().s.b(j);
        if (vv60Var.K1().o.d()) {
            m(j);
        }
    }

    public void m(long j) {
        vv60 vv60Var = (vv60) this.b;
        vv60Var.S1();
        ln60 ln60Var = (ln60) vv60Var.c;
        if (ln60Var.f()) {
            vv60Var.K1().s.b(j);
            ln60Var.o.getClass();
            vv60Var.j().p.a(Long.valueOf(SystemClock.elapsedRealtime()), "Session started, time");
            long j2 = j / 1000;
            vv60Var.V1().c2(j, Long.valueOf(j2), "auto", "_sid");
            vv60Var.K1().t.b(j2);
            vv60Var.K1().o.c(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            vv60Var.V1().b2(j, bundle, "auto", "_s");
            String strP = vv60Var.K1().y.p();
            if (TextUtils.isEmpty(strP)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strP);
            vv60Var.V1().b2(j, bundle2, "auto", "_ssr");
        }
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        e470 e470Var = new e470(heyVar, (byte) 0);
        k560 k560Var = (k560) ((lp50) mh1Var).getService();
        StoreBytesData storeBytesData = (StoreBytesData) this.b;
        k560Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        int i = oq40.a;
        parcelObtain.writeStrongBinder(e470Var);
        parcelObtain.writeInt(1);
        storeBytesData.writeToParcel(parcelObtain, 0);
        k560Var.g0(10, parcelObtain);
    }

    public int o() {
        int iOptInt = ((JSONObject) this.b).optInt("media_type", -1);
        if (iOptInt != 0) {
            return iOptInt != 1 ? 3 : 1;
        }
        return 2;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        if (((Boolean) qb40.d.c.a(xa40.c5)).booleanValue()) {
            g470.A.g.h("omid native display exp", th);
        }
    }

    @Override // defpackage.spi
    public void q() {
    }

    @Override // defpackage.n560
    public void f(View view) {
    }

    public /* synthetic */ sk40(Object obj, Parcelable parcelable) {
        this.b = parcelable;
    }

    public /* synthetic */ sk40(Object obj) {
        this.b = obj;
    }
}
