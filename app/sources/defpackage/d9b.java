package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.common.ConnectionResult;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d9b implements dnv, k33, wn30 {
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public d9b() {
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
    }

    public static void k(d9b d9bVar, ceh cehVar, ceh cehVar2, egh eghVar) {
        Object next;
        ceh cehVar3;
        String strI = eghVar.getDescriptor().i();
        HashMap map = (HashMap) d9bVar.d;
        Object map2 = map.get(cehVar);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(cehVar, map2);
        }
        Map map3 = (Map) map2;
        HashMap map4 = (HashMap) d9bVar.f;
        Object map5 = map4.get(cehVar);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(cehVar, map5);
        }
        Map map6 = (Map) map5;
        egh eghVar2 = (egh) map3.get(cehVar2);
        if (eghVar2 != null && !eghVar2.equals(eghVar)) {
            throw new qsg("Serializer for " + cehVar2 + " already registered in the scope of " + cehVar);
        }
        egh eghVar3 = (egh) map6.get(strI);
        if (eghVar3 == null || eghVar3.equals(eghVar)) {
            map3.put(cehVar2, eghVar);
            map6.put(strI, eghVar);
            return;
        }
        Iterator it = ((Iterable) CollectionsKt.J(map3.entrySet()).b).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() != eghVar3);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (cehVar3 = (ceh) entry.getKey()) == null) {
            ea20.h("Name ", strI, " is registered in the module but no Kotlin class is associated with it.");
            return;
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + cehVar + "' have the same serial name '" + strI + "': " + eghVar + " for '" + cehVar2 + "' and " + eghVar3 + " for '" + cehVar3 + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public static void l(d9b d9bVar, ceh cehVar, vk6 vk6Var) {
        HashMap map = (HashMap) d9bVar.c;
        cehVar.getClass();
        vk6 vk6Var2 = (vk6) map.get(cehVar);
        if (vk6Var2 != null && !vk6Var2.equals(vk6Var)) {
            throw new qsg("Contextual serializer or serializer provider for " + cehVar + " already registered in this module");
        }
        map.put(cehVar, vk6Var);
        if (vbh.E(cehVar).isInterface()) {
            d9bVar.b = true;
        }
    }

    public static /* bridge */ /* synthetic */ zu40 o(d9b d9bVar) {
        return (zu40) d9bVar.e;
    }

    public static /* bridge */ /* synthetic */ bsr p(d9b d9bVar) {
        return (bsr) d9bVar.d;
    }

    @Override // defpackage.k33
    public void a(ConnectionResult connectionResult) {
        ((o1f) this.g).o.post(new b6e(this, connectionResult, false, (byte) 14));
    }

    @Override // defpackage.dnv
    public void b(ceh cehVar, ceh cehVar2, egh eghVar) {
        k(this, cehVar, cehVar2, eghVar);
    }

    @Override // defpackage.dnv
    public void c(ceh cehVar, Function1 function1) {
        function1.getClass();
        j(cehVar, function1);
    }

    @Override // defpackage.dnv
    public void d(ceh cehVar, egh eghVar) {
        cehVar.getClass();
        l(this, cehVar, new tk6(eghVar));
    }

    @Override // defpackage.dnv
    public void e(ceh cehVar, Function1 function1) {
        cehVar.getClass();
        function1.getClass();
        l(this, cehVar, new uk6(function1));
    }

    @Override // defpackage.dnv
    public void f(ceh cehVar, Function1 function1) {
        function1.getClass();
        HashMap map = (HashMap) this.e;
        Function1 function2 = (Function1) map.get(cehVar);
        if (function2 == null || function2.equals(function1)) {
            map.put(cehVar, function1);
        } else {
            ea20.i("Default serializers provider for ", cehVar, " is already registered: ", function2);
        }
    }

    public xzo g() {
        return new xzo((HashMap) this.c, (HashMap) this.d, (HashMap) this.e, (HashMap) this.f, (HashMap) this.g, this.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object h(f9b f9bVar, Continuation continuation) {
        c9b c9bVar;
        i9b i9bVar;
        i77 i77Var = (i77) this.c;
        io6 io6Var = i77Var.c;
        mj6 mj6Var = i77Var.d;
        if (continuation instanceof c9b) {
            c9bVar = (c9b) continuation;
            int i = c9bVar.k;
            if ((i & Level.ALL_INT) != 0) {
                c9bVar.k = i - Level.ALL_INT;
            } else {
                c9bVar = new c9b(this, (yk6) continuation);
            }
        } else {
            c9bVar = new c9b(this, (yk6) continuation);
        }
        Object obj = c9bVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c9bVar.k;
        Continuation continuation2 = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            i9b i9bVar2 = (i9b) ((e6x) this.f).getValue();
            if (i9bVar2 instanceof g9b) {
                if (!Intrinsics.f(f9bVar, f9b.a)) {
                    k530.a();
                    return null;
                }
                g9b g9bVar = (g9b) i9bVar2;
                cgc cgcVar = g9bVar.a;
                ln1.f0(mj6Var, io6Var, null, new b9b(continuation2, i77Var, cgcVar, (byte) 0), 2);
                m4w m4wVar = (m4w) this.d;
                e9b e9bVar = new e9b(cgcVar.c);
                c9bVar.h = g9bVar;
                c9bVar.k = 1;
                if (m4wVar.emit(e9bVar, c9bVar) == vo6Var) {
                    return vo6Var;
                }
                i9bVar = i9bVar2;
            }
            i();
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i9bVar = c9bVar.h;
        hzg.W(obj);
        ln1.f0(mj6Var, io6Var, null, new b9b(continuation2, i77Var, ((g9b) i9bVar).a, b), 2);
        this.b = true;
        i();
        return Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if ((r1 instanceof defpackage.h9b) != false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f
            e6x r0 = (defpackage.e6x) r0
            boolean r1 = r7.b
            if (r1 != 0) goto L31
            java.lang.Object r1 = r0.getValue()
            i9b r1 = (defpackage.i9b) r1
            if (r1 == 0) goto L2d
            boolean r2 = r1 instanceof defpackage.g9b
            if (r2 == 0) goto L28
            java.lang.Object r1 = r7.c
            i77 r1 = (defpackage.i77) r1
            mj6 r2 = r1.d
            io6 r3 = r1.c
            b9b r4 = new b9b
            r5 = 1
            r6 = 0
            r4.<init>(r6, r1, r6, r5)
            r1 = 2
            defpackage.ln1.f0(r2, r3, r6, r4, r1)
            goto L31
        L28:
            boolean r1 = r1 instanceof defpackage.h9b
            if (r1 == 0) goto L2d
            goto L31
        L2d:
            defpackage.k530.a()
            return
        L31:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            i9b r2 = (defpackage.i9b) r2
            h9b r2 = defpackage.h9b.a
            boolean r1 = r0.k(r1, r2)
            if (r1 == 0) goto L31
            r0 = 0
            r7.b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9b.i():void");
    }

    public void j(ceh cehVar, Function1 function1) {
        function1.getClass();
        HashMap map = (HashMap) this.g;
        Function1 function2 = (Function1) map.get(cehVar);
        if (function2 == null || function2.equals(function1)) {
            map.put(cehVar, function1);
        } else {
            ea20.i("Default deserializers provider for ", cehVar, " is already registered: ", function2);
        }
    }

    public boolean m(String str) {
        boolean zIsTraceparentInjectionEnabled;
        ArrayList<String> arrayList;
        boolean z = this.b;
        if (z) {
            zIsTraceparentInjectionEnabled = true;
        } else {
            Float f = (Float) this.f;
            zIsTraceparentInjectionEnabled = f == null ? ((EnabledFeatureConfig) this.d).isTraceparentInjectionEnabled() : ((xp30) this.c).C(f.floatValue());
        }
        if (zIsTraceparentInjectionEnabled) {
            if (!z && (arrayList = ((jkh) this.g).a) != null) {
                if (!arrayList.isEmpty() && str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!arrayList.isEmpty()) {
                        for (String str2 : arrayList) {
                            if (lowerCase.equals(str2) || (c.t(str2, ".", false) && c.m(lowerCase, str2, false))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void n(ConnectionResult connectionResult) {
        hn30 hn30Var = (hn30) ((o1f) this.g).k.get((ti1) this.d);
        if (hn30Var != null) {
            hn30Var.k(connectionResult);
        }
    }

    public bsr q() {
        return (bsr) this.d;
    }

    public void r() {
        ni60 ni60Var = (ni60) this.f;
        Context context = (Context) this.c;
        ni60Var.c(context);
        ((ni60) this.g).c(context);
    }

    public void s(String str, HashMap map) {
        qp40.f.execute(new cv60(this, str, map, (byte) 3));
    }

    public void t(String str, String str2) {
        zvz.N(str);
        if (((gt40) this.e) != null) {
            HashMap map = new HashMap();
            map.put(ContentType.Message.TYPE, str);
            map.put("action", str2);
            s("onError", map);
        }
    }

    public void u(boolean z) {
        ni60 ni60Var;
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.b = z;
        ni60 ni60Var2 = (ni60) this.g;
        Context context = (Context) this.c;
        ni60Var2.a(context, intentFilter2);
        boolean z2 = this.b;
        ni60 ni60Var3 = (ni60) this.f;
        if (!z2) {
            ni60Var3.a(context, intentFilter);
            return;
        }
        synchronized (ni60Var3) {
            try {
                try {
                    if (!ni60Var3.b) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            ni60Var = ni60Var3;
                            context.registerReceiver(ni60Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != ni60Var3.c ? 4 : 2);
                        } else {
                            ni60Var = ni60Var3;
                            context.registerReceiver(ni60Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                        }
                        ni60Var.b = true;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                context = ni60Var3;
                Throwable th4 = th;
                throw th4;
            }
        }
    }

    public void v(gt40 gt40Var, zx50 zx50Var) {
        String str = zx50Var.b;
        this.e = gt40Var;
        if (!this.b && !w(gt40Var.getContext())) {
            t("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.eb)).booleanValue()) {
            this.d = str;
        }
        iq60 iq60Var = (iq60) this.g;
        if (iq60Var == null) {
            iq60Var = new iq60(this);
            this.g = iq60Var;
        }
        yg20 yg20Var = (yg20) this.f;
        if (yg20Var != null) {
            az50 az50Var = (az50) yg20Var.c;
            cf7 cf7Var = az50Var.a;
            if (cf7Var == null) {
                az50.c.a("error: %s", "Play Store not found.");
            } else if (az50.c(iq60Var, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, str))) {
                cf7Var.q(new z250(cf7Var, new c86((Object) az50Var, (Object) zx50Var, (Object) iq60Var, (byte) 19), (byte) 11));
            }
        }
    }

    public synchronized boolean w(Context context) {
        if (!cz50.a(context)) {
            return false;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            this.f = new yg20(new az50(context), (byte) 19);
        } catch (NullPointerException e) {
            zvz.N("Error connecting LMD Overlay service");
            g470.A.g.h("LastMileDeliveryOverlay.bindLastMileDeliveryService", e);
        }
        if (((yg20) this.f) == null) {
            this.b = false;
            return false;
        }
        if (((iq60) this.g) == null) {
            this.g = new iq60(this);
        }
        this.b = true;
        return true;
    }

    public by50 x() {
        String str;
        String str2 = null;
        if (!((Boolean) qb40.d.c.a(xa40.eb)).booleanValue() || TextUtils.isEmpty((String) this.d)) {
            String str3 = (String) this.c;
            if (str3 != null) {
                str = null;
                str2 = str3;
            } else {
                t("Missing session token and/or appId", "onLMDupdate");
                str = null;
            }
        } else {
            str = (String) this.d;
        }
        return new by50(str2, str);
    }

    public d9b(Context context, bsr bsrVar, f000 f000Var) {
        this.c = context;
        this.d = bsrVar;
        this.e = f000Var;
        this.f = new ni60(this, true);
        this.g = new ni60(this, false);
    }

    public d9b(o1f o1fVar, qh1 qh1Var, ti1 ti1Var) {
        Objects.requireNonNull(o1fVar);
        this.g = o1fVar;
        this.e = null;
        this.f = null;
        this.b = false;
        this.c = qh1Var;
        this.d = ti1Var;
    }
}
