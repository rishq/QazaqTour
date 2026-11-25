package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class es50 implements ds50 {
    public final Context a;
    public final int p;
    public long b = 0;
    public long c = -1;
    public boolean d = false;
    public byte q = 2;
    public int r = 2;
    public int e = 0;
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public ks50 j = ks50.SCAR_REQUEST_TYPE_UNSPECIFIED;
    public String k = "";
    public String l = "";
    public String m = "";
    public boolean n = false;
    public boolean o = false;

    public es50(Context context, int i) {
        this.a = context;
        this.p = i;
    }

    @Override // defpackage.ds50
    public final ds50 G(String str) {
        synchronized (this) {
            this.h = str;
        }
        return this;
    }

    @Override // defpackage.ds50
    public final synchronized boolean a() {
        return this.o;
    }

    @Override // defpackage.ds50
    public final ds50 b(gi40 gi40Var) {
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(((hp50) gi40Var.d).b)) {
                    this.f = ((hp50) gi40Var.d).b;
                }
                for (fp50 fp50Var : (List) gi40Var.c) {
                    if (!TextUtils.isEmpty(fp50Var.b0)) {
                        this.g = fp50Var.b0;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // defpackage.ds50
    public final ds50 b0(String str) {
        synchronized (this) {
            this.i = str;
        }
        return this;
    }

    @Override // defpackage.ds50
    public final ds50 c(ks50 ks50Var) {
        synchronized (this) {
            this.j = ks50Var;
        }
        return this;
    }

    @Override // defpackage.ds50
    public final ds50 d(boolean z) {
        synchronized (this) {
            this.d = z;
        }
        return this;
    }

    @Override // defpackage.ds50
    public final /* bridge */ /* synthetic */ ds50 e() {
        i();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ds50
    public final ds50 f(int i) {
        synchronized (this) {
            this.q = i;
        }
        return this;
    }

    @Override // defpackage.ds50
    public final ds50 g(Throwable th) {
        synchronized (this) {
            if (((Boolean) qb40.d.c.a(xa40.x8)).booleanValue()) {
                String strA = sp50.a(vl40.h(th), "SHA-256");
                if (strA == null) {
                    strA = "";
                }
                this.l = strA;
                String strH = vl40.h(th);
                fe20 fe20VarE = fe20.e(new hz50('\n'));
                strH.getClass();
                this.k = (String) ((yz50) ((zz50) fe20VarE.c).d(fe20VarE, strH)).next();
            }
        }
        return this;
    }

    public final synchronized void h() {
        g470.A.getClass();
        this.c = SystemClock.elapsedRealtime();
    }

    public final synchronized void i() {
        Configuration configuration;
        this.e = g470.A.e.h0(this.a);
        Resources resources = this.a.getResources();
        int i = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i = configuration.orientation == 2 ? 4 : 3;
        }
        this.r = i;
        this.b = SystemClock.elapsedRealtime();
        this.o = true;
    }

    @Override // defpackage.ds50
    public final /* bridge */ /* synthetic */ ds50 j() {
        h();
        return this;
    }

    @Override // defpackage.ds50
    public final boolean m() {
        return !TextUtils.isEmpty(this.h);
    }

    @Override // defpackage.ds50
    public final synchronized fs50 o() {
        try {
            if (this.n) {
                return null;
            }
            this.n = true;
            if (!this.o) {
                i();
            }
            if (this.c < 0) {
                h();
            }
            return new fs50(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ds50
    public final ds50 s(zze zzeVar) {
        synchronized (this) {
            try {
                IBinder iBinder = zzeVar.f;
                if (iBinder != null) {
                    r050 r050Var = (r050) iBinder;
                    String str = r050Var.e;
                    if (!TextUtils.isEmpty(str)) {
                        this.f = str;
                    }
                    String str2 = r050Var.c;
                    if (!TextUtils.isEmpty(str2)) {
                        this.g = str2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // defpackage.ds50
    public final ds50 t(String str) {
        synchronized (this) {
            if (((Boolean) qb40.d.c.a(xa40.x8)).booleanValue()) {
                this.m = str;
            }
        }
        return this;
    }
}
