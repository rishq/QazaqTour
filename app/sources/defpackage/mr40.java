package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mr40 {
    public static final boolean r;
    public final Context a;
    public final String b;
    public final VersionInfoParcel c;
    public final za40 d;
    public final cb40 e;
    public final zez f;
    public final long[] g;
    public final String[] h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public fq40 n;
    public boolean o;
    public boolean p;
    public long q;

    static {
        r = ua40.f.e.nextInt(100) < ((Integer) qb40.d.c.a(xa40.nc)).intValue();
    }

    public mr40(Context context, VersionInfoParcel versionInfoParcel, String str, cb40 cb40Var, za40 za40Var) {
        mxt mxtVar = new mxt((byte) 23);
        mxtVar.A("min_1", Double.MIN_VALUE, 1.0d);
        mxtVar.A("1_5", 1.0d, 5.0d);
        mxtVar.A("5_10", 5.0d, 10.0d);
        mxtVar.A("10_20", 10.0d, 20.0d);
        mxtVar.A("20_30", 20.0d, 30.0d);
        mxtVar.A("30_max", 30.0d, Double.MAX_VALUE);
        this.f = new zez(mxtVar);
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.q = -1L;
        this.a = context;
        this.c = versionInfoParcel;
        this.b = str;
        this.e = cb40Var;
        this.d = za40Var;
        String str2 = (String) qb40.d.c.a(xa40.E);
        if (str2 == null) {
            this.h = new String[0];
            this.g = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, ",");
        int length = strArrSplit.length;
        this.h = new String[length];
        this.g = new long[length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                this.g[i] = Long.parseLong(strArrSplit[i]);
            } catch (NumberFormatException e) {
                zvz.X("Unable to parse frame hash target time number.", e);
                this.g[i] = -1;
            }
        }
    }

    public final void a(fq40 fq40Var) {
        za40 za40Var = this.d;
        cb40 cb40Var = this.e;
        shj.b0(cb40Var, za40Var, "vpc2");
        this.i = true;
        cb40Var.b("vpn", fq40Var.q());
        this.n = fq40Var;
    }

    public final void b() {
        this.m = true;
        if (!this.j || this.k) {
            return;
        }
        shj.b0(this.e, this.d, "vfp2");
        this.k = true;
    }

    public final void c() {
        Bundle bundleR0;
        if (!r || this.o) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(LinkHeader.Parameters.Type, "native-player-metrics");
        bundle.putString("request", this.b);
        bundle.putString("player", this.n.q());
        zez zezVar = this.f;
        String[] strArr = (String[]) zezVar.e;
        ArrayList<pc40> arrayList = new ArrayList(strArr.length);
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            double[] dArr = (double[]) zezVar.g;
            double[] dArr2 = (double[]) zezVar.f;
            int[] iArr = (int[]) zezVar.d;
            double d = dArr[i];
            double d2 = dArr2[i];
            int i2 = iArr[i];
            arrayList.add(new pc40(d, d2, ((double) i2) / ((double) zezVar.c), i2, str));
        }
        for (pc40 pc40Var : arrayList) {
            String strValueOf = String.valueOf(pc40Var.a);
            bundle.putString("fps_c_".concat(strValueOf), Integer.toString(pc40Var.e));
            String strValueOf2 = String.valueOf(pc40Var.a);
            bundle.putString("fps_p_".concat(strValueOf2), Double.toString(pc40Var.d));
        }
        int i3 = 0;
        while (true) {
            long[] jArr = this.g;
            if (i3 >= jArr.length) {
                break;
            }
            String str2 = this.h[i3];
            if (str2 != null) {
                bundle.putString("fh_".concat(Long.valueOf(jArr[i3]).toString()), str2);
            }
            i3++;
        }
        final m170 m170Var = g470.A.c;
        String str3 = this.c.b;
        AtomicReference atomicReference = m170Var.c;
        bundle.putString("device", m170.H());
        qa40 qa40Var = xa40.a;
        qb40 qb40Var = qb40.d;
        bundle.putString("eids", TextUtils.join(",", qb40Var.a.a()));
        boolean zIsEmpty = bundle.isEmpty();
        final Context context = this.a;
        if (zIsEmpty) {
            zvz.R("Empty or null bundle.");
        } else {
            final String str4 = (String) qb40Var.c.a(xa40.ha);
            if (!m170Var.d.getAndSet(true)) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: uu60
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str5) {
                        m170Var.c.set(x2j.r0(context, str4));
                    }
                };
                if (TextUtils.isEmpty(str4)) {
                    bundleR0 = Bundle.EMPTY;
                } else {
                    PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    bundleR0 = x2j.r0(context, str4);
                }
                atomicReference.set(bundleR0);
            }
            bundle.putAll((Bundle) atomicReference.get());
        }
        sp50 sp50Var = ua40.f.a;
        sp50.m(context, str3, bundle, new fe50(context, str3));
        this.o = true;
    }

    public final void d(fq40 fq40Var) {
        if (this.k && !this.l) {
            if (zvz.P() && !this.l) {
                zvz.N("VideoMetricsMixin first frame");
            }
            shj.b0(this.e, this.d, "vff2");
            this.l = true;
        }
        g470.A.getClass();
        long jNanoTime = System.nanoTime();
        if (this.m && this.p) {
            long j = this.q;
            if (j != -1) {
                double d = 1.0E9d / (jNanoTime - j);
                zez zezVar = this.f;
                zezVar.c++;
                int i = 0;
                while (true) {
                    double[] dArr = (double[]) zezVar.g;
                    if (i >= dArr.length) {
                        break;
                    }
                    double d2 = dArr[i];
                    if (d2 <= d && d < ((double[]) zezVar.f)[i]) {
                        int[] iArr = (int[]) zezVar.d;
                        iArr[i] = iArr[i] + 1;
                    }
                    if (d < d2) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.p = this.m;
        this.q = jNanoTime;
        long jLongValue = ((Long) qb40.d.c.a(xa40.F)).longValue();
        long jI = fq40Var.i();
        int i2 = 0;
        while (true) {
            String[] strArr = this.h;
            if (i2 >= strArr.length) {
                return;
            }
            if (strArr[i2] == null && jLongValue > Math.abs(jI - this.g[i2])) {
                int i3 = 8;
                Bitmap bitmap = fq40Var.getBitmap(8, 8);
                long j2 = 63;
                long j3 = 0;
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = 0;
                    while (i5 < i3) {
                        int pixel = bitmap.getPixel(i5, i4);
                        j3 |= (Color.green(pixel) + (Color.red(pixel) + Color.blue(pixel)) > 128 ? 1L : 0L) << ((int) j2);
                        j2--;
                        i5++;
                        i3 = 8;
                    }
                    i4++;
                    i3 = 8;
                }
                strArr[i2] = String.format("%016X", Long.valueOf(j3));
                return;
            }
            i2++;
        }
    }
}
