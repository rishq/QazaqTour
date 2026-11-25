package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzeez;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fi50 implements g560 {
    public final wr50 a;
    public final z050 b;
    public final ht50 c;
    public final it50 d;
    public final pp40 e;
    public final ScheduledExecutorService f;
    public final fz40 g;
    public final ci50 h;
    public final rg50 i;
    public final Context j;
    public final hs50 k;
    public final dl l;
    public final ia50 m;

    public fi50(Context context, wr50 wr50Var, ci50 ci50Var, z050 z050Var, ht50 ht50Var, it50 it50Var, fz40 fz40Var, pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, rg50 rg50Var, hs50 hs50Var, dl dlVar, ia50 ia50Var) {
        this.j = context;
        this.a = wr50Var;
        this.h = ci50Var;
        this.b = z050Var;
        this.c = ht50Var;
        this.d = it50Var;
        this.g = fz40Var;
        this.e = pp40Var;
        this.f = scheduledExecutorService;
        this.i = rg50Var;
        this.k = hs50Var;
        this.l = dlVar;
        this.m = ia50Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    public static String b(zp50 zp50Var) {
        qa40 qa40Var = xa40.l5;
        qb40 qb40Var = qb40.d;
        String strF = "No fill.";
        String str = true != ((Boolean) qb40Var.c.a(qa40Var)).booleanValue() ? "No ad config." : "No fill.";
        int i = ((hp50) zp50Var.b.d).f;
        if (i == 0) {
            strF = str;
        } else if (i < 200 || i >= 300) {
            strF = (i < 300 || i >= 400) ? fbu.f(i, "Received error HTTP response code: ") : "No location header to follow redirect or too many redirects.";
        } else {
            if (((Boolean) qb40Var.c.a(xa40.k5)).booleanValue()) {
                strF = str;
            }
        }
        m860 m860Var = ((hp50) zp50Var.b.d).j;
        return m860Var != null ? m860Var.c : strF;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x0124  */
    @Override // defpackage.g560
    public final lpi a(Object obj) {
        Iterator it;
        ng50 ng50VarA;
        lpi lpiVarC;
        int i;
        zzbud zzbudVar;
        Bundle bundle;
        zp50 zp50Var = (zp50) obj;
        qa40 qa40Var = xa40.b2;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && (zzbudVar = (zzbud) zp50Var.b.f) != null && (bundle = zzbudVar.n) != null) {
            this.m.c.putAll(bundle);
        }
        if (((Boolean) qb40Var.c.a(xa40.c2)).booleanValue()) {
            n830.k(g470.A, this.m.c, fa50.RENDERING_START.zza());
        }
        String strB = b(zp50Var);
        this.i.d = (hp50) zp50Var.b.d;
        if (((Boolean) qb40Var.c.a(xa40.W7)).booleanValue() && (i = ((hp50) zp50Var.b.d).f) != 0 && (i < 200 || i >= 300)) {
            return ha50.d(new zzeez(3, strB));
        }
        hp50 hp50Var = (hp50) zp50Var.b.d;
        if (!((Boolean) qb40Var.c.a(xa40.z3)).booleanValue()) {
            for (fp50 fp50Var : (List) zp50Var.b.c) {
                rg50 rg50Var = this.i;
                rg50Var.c(fp50Var, rg50Var.a.size());
                it = fp50Var.a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        this.i.d(fp50Var, 0L, qq50.e(1, null, null), false);
                        break;
                        break;
                    }
                    ng50VarA = this.g.a(fp50Var.b, (String) it.next());
                    if (ng50VarA == null) {
                    }
                }
            }
        } else {
            String str = hp50Var.q;
            if (TextUtils.isEmpty(str)) {
                while (r0.hasNext()) {
                    rg50 rg50Var2 = this.i;
                    rg50Var2.c(fp50Var, rg50Var2.a.size());
                    it = fp50Var.a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            this.i.d(fp50Var, 0L, qq50.e(1, null, null), false);
                            break;
                        }
                        ng50VarA = this.g.a(fp50Var.b, (String) it.next());
                        if (ng50VarA == null && ng50VarA.b(zp50Var, fp50Var)) {
                            break;
                        }
                    }
                }
            } else {
                rg50 rg50Var3 = this.i;
                List list = (List) zp50Var.b.c;
                synchronized (rg50Var3) {
                    if (rg50Var3.b.containsKey(str)) {
                        int iIndexOf = rg50Var3.a.indexOf((zzv) rg50Var3.b.get(str));
                        try {
                            rg50Var3.a.remove(iIndexOf);
                        } catch (IndexOutOfBoundsException e) {
                            g470.A.g.h("AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry", e);
                        }
                        rg50Var3.b.remove(str);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            rg50Var3.c((fp50) it2.next(), iIndexOf);
                            iIndexOf++;
                        }
                    }
                }
            }
        }
        this.b.O1(new cx40(zp50Var, this.d, this.c), this.e);
        if (((hp50) zp50Var.b.d).r > 1) {
            dl dlVar = this.l;
            synchronized (dlVar) {
                try {
                    if (!((AtomicBoolean) dlVar.i).getAndSet(true)) {
                        if (((List) zp50Var.b.c).isEmpty()) {
                            ((n660) dlVar.h).e(new zzeez(3, b(zp50Var)));
                        } else {
                            dlVar.k = zp50Var;
                            dlVar.j = new vh50(zp50Var, (ci50) dlVar.f, (n660) dlVar.h);
                            ((ci50) dlVar.f).c((List) zp50Var.b.c);
                            for (fp50 fp50VarA = ((vh50) dlVar.j).a(); fp50VarA != null; fp50VarA = ((vh50) dlVar.j).a()) {
                                dlVar.I(fp50VarA);
                            }
                        }
                    }
                    lpiVarC = (n660) dlVar.h;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            lpiVarC = new sb60(this.a, ur50.RENDER_CONFIG_INIT, (String) null, wr50.d, Collections.EMPTY_LIST, ha50.d(new zzeez(3, b(zp50Var)))).C();
            ci50 ci50Var = this.h;
            synchronized (ci50Var) {
                ci50Var.a.getClass();
                ci50Var.i = SystemClock.elapsedRealtime();
            }
            int i2 = 0;
            for (fp50 fp50Var2 : (List) zp50Var.b.c) {
                for (String str2 : fp50Var2.a) {
                    ng50 ng50VarA2 = this.g.a(fp50Var2.b, str2);
                    if (ng50VarA2 != null && ng50VarA2.b(zp50Var, fp50Var2)) {
                        sb60 sb60VarA = this.a.a(lpiVarC, ur50.RENDER_CONFIG_WATERFALL);
                        String strG = coi.g("render-config-", i2, "-", str2);
                        lpi lpiVar = (lpi) sb60VarA.e;
                        List list2 = (List) sb60VarA.f;
                        lpi lpiVar2 = (lpi) sb60VarA.g;
                        wr50 wr50Var = (wr50) sb60VarA.h;
                        lpiVarC = new sb60(wr50Var, sb60VarA.d, strG, lpiVar, list2, ha50.c(lpiVar2, Throwable.class, new ii40((Object) this, (Object) fp50Var2, (Object) zp50Var, (Object) ng50VarA2, (byte) 4), wr50Var.a)).C();
                        break;
                    }
                }
                i2++;
            }
            ci50 ci50Var2 = this.h;
            Objects.requireNonNull(ci50Var2);
            lpiVarC.k(new kd50((Object) ci50Var2, (byte) 2), this.e);
        }
        return lpiVarC;
    }
}
