package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.zzden;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ca50 implements q250, pq30, g150, b150 {
    public final Context b;
    public final kq50 c;
    public final pa50 d;
    public final zp50 e;
    public final fp50 f;
    public final cf50 g;
    public final String h;
    public Boolean i;
    public final boolean j = ((Boolean) qb40.d.c.a(xa40.u6)).booleanValue();

    public ca50(Context context, kq50 kq50Var, pa50 pa50Var, zp50 zp50Var, fp50 fp50Var, cf50 cf50Var, String str) {
        this.b = context;
        this.c = kq50Var;
        this.d = pa50Var;
        this.e = zp50Var;
        this.f = fp50Var;
        this.g = cf50Var;
        this.h = str;
    }

    @Override // defpackage.g150
    public final void L() {
        if (c() || this.f.b()) {
            b(a("impression"));
        }
    }

    public final f000 a(String str) {
        zp50 zp50Var = this.e;
        vp40 vp40Var = zp50Var.a;
        gi40 gi40Var = zp50Var.b;
        f000 f000VarA = this.d.a();
        f000VarA.B("gqi", ((hp50) gi40Var.d).b);
        fp50 fp50Var = this.f;
        f000VarA.H(fp50Var);
        f000VarA.B("action", str);
        f000VarA.B("ad_format", this.h.toUpperCase(Locale.ROOT));
        List list = fp50Var.t;
        if (!list.isEmpty()) {
            f000VarA.B("ancn", (String) list.get(0));
        }
        if (fp50Var.b()) {
            f000VarA.B("device_connectivity", true != g470.A.g.a(this.b) ? "offline" : "online");
            f000VarA.B("event_timestamp", String.valueOf(System.currentTimeMillis()));
            f000VarA.B("offline_ad", "1");
        }
        if (((Boolean) qb40.d.c.a(xa40.B6)).booleanValue()) {
            boolean z = p2j.S((dq50) vp40Var.c) != 1;
            f000VarA.B("scar", String.valueOf(z));
            if (z) {
                zzm zzmVar = ((dq50) vp40Var.c).d;
                f000VarA.B("ragent", zzmVar.q);
                f000VarA.B("rtype", p2j.P(p2j.Q(zzmVar)));
            }
        }
        return f000VarA;
    }

    public final void b(f000 f000Var) {
        if (!this.f.b()) {
            f000Var.Q();
            return;
        }
        sa50 sa50Var = ((pa50) f000Var.d).a;
        String strB = sa50Var.f.b((ConcurrentHashMap) f000Var.c);
        g470.A.getClass();
        w040 w040Var = new w040(System.currentTimeMillis(), ((hp50) this.e.b.d).b, strB, 2);
        cf50 cf50Var = this.g;
        cf50Var.getClass();
        cf50Var.b(new f000(cf50Var, w040Var, (byte) 21));
    }

    public final boolean c() {
        String strF;
        Boolean boolValueOf = this.i;
        if (boolValueOf == null) {
            synchronized (this) {
                boolValueOf = this.i;
                if (boolValueOf == null) {
                    String str = (String) qb40.d.c.a(xa40.s1);
                    m170 m170Var = g470.A.c;
                    try {
                        strF = m170.F(this.b);
                    } catch (RemoteException unused) {
                        strF = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strF != null) {
                        try {
                            zMatches = Pattern.matches(str, strF);
                        } catch (RuntimeException e) {
                            g470.A.g.h("CsiActionsListener.isPatternMatched", e);
                        }
                    }
                    boolValueOf = Boolean.valueOf(zMatches);
                    this.i = boolValueOf;
                }
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // defpackage.q250
    public final void e() {
        if (c()) {
            a("adapter_shown").Q();
        }
    }

    @Override // defpackage.pq30
    public final void f0() {
        if (this.f.b()) {
            b(a("click"));
        }
    }

    @Override // defpackage.q250
    public final void j() {
        if (c()) {
            a("adapter_impression").Q();
        }
    }

    @Override // defpackage.b150
    public final void n() {
        if (this.j) {
            f000 f000VarA = a("ifts");
            f000VarA.B("reason", "blocked");
            f000VarA.Q();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    @Override // defpackage.b150
    public final void s(zze zzeVar) {
        String strGroup;
        zze zzeVar2;
        if (this.j) {
            f000 f000VarA = a("ifts");
            f000VarA.B("reason", "adapter");
            int i = zzeVar.b;
            String str = zzeVar.c;
            if (zzeVar.d.equals("com.google.android.gms.ads") && (zzeVar2 = zzeVar.e) != null && !zzeVar2.d.equals("com.google.android.gms.ads")) {
                zze zzeVar3 = zzeVar.e;
                i = zzeVar3.b;
                str = zzeVar3.c;
            }
            if (i >= 0) {
                f000VarA.B("arec", String.valueOf(i));
            }
            Pattern pattern = this.c.a;
            if (pattern == null || str == null) {
                strGroup = null;
            } else {
                Matcher matcher = pattern.matcher(str);
                if (matcher.find()) {
                    strGroup = matcher.group();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup != null) {
                f000VarA.B("areec", strGroup);
            }
            f000VarA.Q();
        }
    }

    @Override // defpackage.b150
    public final void y0(zzden zzdenVar) {
        if (this.j) {
            f000 f000VarA = a("ifts");
            f000VarA.B("reason", "exception");
            if (!TextUtils.isEmpty(zzdenVar.getMessage())) {
                f000VarA.B("msg", zzdenVar.getMessage());
            }
            f000VarA.Q();
        }
    }
}
