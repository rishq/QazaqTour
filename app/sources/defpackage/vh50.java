package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzeez;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vh50 {
    public final n660 c;
    public di50 f;
    public final String h;
    public final int i;
    public final ci50 j;
    public fp50 k;
    public final HashMap a = new HashMap();
    public final ArrayList b = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public int g = Integer.MAX_VALUE;
    public boolean l = false;

    public vh50(zp50 zp50Var, ci50 ci50Var, n660 n660Var) {
        gi40 gi40Var = zp50Var.b;
        this.i = ((hp50) gi40Var.d).r;
        this.j = ci50Var;
        this.c = n660Var;
        this.h = fi50.b(zp50Var);
        List list = (List) gi40Var.c;
        for (int i = 0; i < list.size(); i++) {
            this.a.put((fp50) list.get(i), Integer.valueOf(i));
        }
        this.b.addAll(list);
    }

    public final synchronized fp50 a() {
        try {
            if (g()) {
                for (int i = 0; i < this.b.size(); i++) {
                    fp50 fp50Var = (fp50) this.b.get(i);
                    String str = fp50Var.t0;
                    if (!this.e.contains(str)) {
                        if (fp50Var.v0) {
                            this.l = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            this.e.add(str);
                        }
                        this.d.add(fp50Var);
                        return (fp50) this.b.remove(i);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(fp50 fp50Var) {
        boolean z;
        z = false;
        this.l = false;
        this.d.remove(fp50Var);
        this.e.remove(fp50Var.t0);
        synchronized (this) {
        }
        if (!this.c.isDone()) {
            synchronized (this) {
                try {
                    if (e(true) || f()) {
                        z = true;
                    }
                    if (!z) {
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void c(di50 di50Var, fp50 fp50Var) {
        boolean z;
        z = false;
        this.l = false;
        this.d.remove(fp50Var);
        synchronized (this) {
        }
        if (this.c.isDone()) {
            di50Var.q();
            return;
        }
        Integer num = (Integer) this.a.get(fp50Var);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.g) {
            this.j.d(fp50Var);
            return;
        }
        if (this.f != null) {
            this.j.d(this.k);
        }
        this.g = iIntValue;
        this.f = di50Var;
        this.k = fp50Var;
        synchronized (this) {
            try {
                if (e(true) || f()) {
                    z = true;
                }
                if (z) {
                    return;
                }
                d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void d() {
        ci50 ci50Var = this.j;
        fp50 fp50Var = this.k;
        synchronized (ci50Var) {
            try {
                ci50Var.a.getClass();
                ci50Var.h = SystemClock.elapsedRealtime() - ci50Var.i;
                if (fp50Var != null) {
                    ci50Var.f.a(fp50Var);
                }
                ci50Var.g = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        di50 di50Var = this.f;
        n660 n660Var = this.c;
        if (di50Var != null) {
            n660Var.d(di50Var);
        } else {
            n660Var.e(new zzeez(3, this.h));
        }
    }

    public final synchronized boolean e(boolean z) {
        try {
            for (fp50 fp50Var : this.b) {
                Integer num = (Integer) this.a.get(fp50Var);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z || !this.e.contains(fp50Var.t0)) {
                    int i = this.g;
                    if (iIntValue < i) {
                        return true;
                    }
                    if (iIntValue > i) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean f() {
        try {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) this.a.get((fp50) it.next());
                if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.g) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g() {
        if (this.l) {
            return false;
        }
        if (!this.b.isEmpty() && ((fp50) this.b.get(0)).v0 && !this.d.isEmpty()) {
            return false;
        }
        synchronized (this) {
            if (!this.c.isDone()) {
                ArrayList arrayList = this.d;
                if (arrayList.size() < this.i && e(false)) {
                    return true;
                }
            }
            return false;
        }
    }
}
