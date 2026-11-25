package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzfaw;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vp40 implements c660, a350, d550, zz50, hg60, g750, oy60 {
    public final /* synthetic */ byte b;
    public final Object c;

    public vp40(AbstractAdViewAdapter abstractAdViewAdapter, gtk gtkVar) {
        this.b = (byte) 4;
        this.c = gtkVar;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                ((a150) obj).b1((zze) obj2);
                break;
            case 3:
                ((a250) obj).b((zzt) obj2);
                break;
            case 14:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                boolean z = ((at60) obj2).l;
                ow60Var.i(ow60Var.g(), 5, new e060((byte) 10));
                break;
            default:
                ow60 ow60Var2 = (ow60) obj;
                gu60 gu60VarL = ow60Var2.l();
                ow60Var2.i(gu60VarL, 25, new yg20(gu60VarL, (gs40) obj2, (byte) 23));
                break;
        }
    }

    public void b(Bundle bundle, String str) {
        String string;
        ln60 ln60Var = (ln60) this.c;
        uj60 uj60Var = ln60Var.i;
        dn60 dn60Var = ln60Var.k;
        ln60.e(dn60Var);
        dn60Var.S1();
        if (ln60Var.f()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ln60.c(uj60Var);
        uj60Var.z.t(string);
        ln60.c(uj60Var);
        kk60 kk60Var = uj60Var.A;
        ln60Var.o.getClass();
        kk60Var.b(System.currentTimeMillis());
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        boolean z = true;
        switch (this.b) {
            case 0:
                ((AtomicInteger) ((o7) this.c).b).set(1);
                return;
            case 7:
                try {
                    ((or50) this.c).a((SQLiteDatabase) obj);
                    return;
                } catch (Exception e) {
                    zvz.T("Error executing function on offline signal database: ".concat(String.valueOf(e.getMessage())));
                    return;
                }
            default:
                kt50 kt50Var = (kt50) this.c;
                synchronized (kt50Var) {
                    try {
                        kt50Var.j.set(false);
                        if (obj != null) {
                            lt50 lt50Var = kt50Var.i;
                            lt50Var.e = lt50Var.a;
                            lt50Var.c = 0L;
                            kt50Var.m.set(true);
                            kt50Var.k(obj);
                        }
                        if (obj != null) {
                            z = false;
                        }
                        kt50Var.c(z);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // defpackage.zz50
    public /* bridge */ /* synthetic */ Iterator d(fe20 fe20Var, CharSequence charSequence) {
        return new wz50(charSequence, (hz50) this.c, (byte) 0);
    }

    public void e() {
        ((h950) this.c).m.i();
    }

    public boolean f() {
        uj60 uj60Var = ((ln60) this.c).i;
        ln60.c(uj60Var);
        return uj60Var.A.a() > 0;
    }

    @Override // defpackage.oy60
    public void g(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        uq60 uq60Var = (uq60) this.c;
        ln60 ln60Var = (ln60) uq60Var.c;
        if (zIsEmpty) {
            ln60Var.o.getClass();
            uq60Var.i2("auto", "_err", bundle, true, true, System.currentTimeMillis());
        } else {
            ln60Var.getClass();
            k530.f("Unexpected call on client side");
        }
    }

    public boolean h() {
        ln60 ln60Var = (ln60) this.c;
        if (!f()) {
            return false;
        }
        ln60Var.o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        uj60 uj60Var = ln60Var.i;
        ln60.c(uj60Var);
        return jCurrentTimeMillis - uj60Var.A.a() > ln60Var.h.a2(null, se40.V);
    }

    @Override // defpackage.hg60
    public Object l(String str) throws GeneralSecurityException {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(strArr[i]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return ((jg60) this.c).c(str, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 0:
                ((AtomicInteger) ((o7) this.c).b).set(-1);
                return;
            case 7:
                zvz.T("Failed to get offline signal database: ".concat(String.valueOf(th.getMessage())));
                return;
            default:
                kt50 kt50Var = (kt50) this.c;
                synchronized (kt50Var) {
                    kt50Var.j.set(false);
                    kt50Var.c(true);
                }
                return;
        }
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) throws zzden {
        Object obj = ((qg50) this.c).b;
        try {
            ((oq50) obj).b(z);
            try {
                ((oq50) obj).a.c1(new ngn(context));
            } catch (Throwable th) {
                throw new zzfaw(th);
            }
        } catch (zzfaw e) {
            throw new zzden(e.getCause());
        }
    }

    public /* synthetic */ vp40(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
