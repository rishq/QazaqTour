package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.view.MotionEvent;
import android.view.View;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzezy;
import com.google.android.gms.internal.ads.zzfcj;
import com.google.android.gms.internal.ads.zzfnl;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class gi40 implements up40, c660, h840, d550, bs60 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public gi40(byte b) {
        this.b = b;
        switch (b) {
            case 22:
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                break;
            case 23:
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = i860.e;
                break;
            case 24:
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = m860.f;
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new HashMap();
                this.f = new HashMap();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = kc60.e;
                break;
            default:
                g620 g620Var = new g620((byte) 9, false);
                g620Var.c = new HashMap();
                g620Var.d = new y440((byte) 6);
                y440 y440Var = new y440((byte) 0);
                an40 an40Var = an40.BITWISE_AND;
                ArrayList arrayList = y440Var.a;
                arrayList.add(an40Var);
                arrayList.add(an40.BITWISE_LEFT_SHIFT);
                arrayList.add(an40.BITWISE_NOT);
                arrayList.add(an40.BITWISE_OR);
                arrayList.add(an40.BITWISE_RIGHT_SHIFT);
                arrayList.add(an40.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(an40.BITWISE_XOR);
                g620Var.r(y440Var);
                y440 y440Var2 = new y440((byte) 1);
                an40 an40Var2 = an40.EQUALS;
                ArrayList arrayList2 = y440Var2.a;
                arrayList2.add(an40Var2);
                arrayList2.add(an40.GREATER_THAN);
                arrayList2.add(an40.GREATER_THAN_EQUALS);
                arrayList2.add(an40.IDENTITY_EQUALS);
                arrayList2.add(an40.IDENTITY_NOT_EQUALS);
                arrayList2.add(an40.LESS_THAN);
                arrayList2.add(an40.LESS_THAN_EQUALS);
                arrayList2.add(an40.NOT_EQUALS);
                g620Var.r(y440Var2);
                y440 y440Var3 = new y440((byte) 2);
                an40 an40Var3 = an40.APPLY;
                ArrayList arrayList3 = y440Var3.a;
                arrayList3.add(an40Var3);
                arrayList3.add(an40.BLOCK);
                arrayList3.add(an40.BREAK);
                arrayList3.add(an40.CASE);
                arrayList3.add(an40.DEFAULT);
                arrayList3.add(an40.CONTINUE);
                arrayList3.add(an40.DEFINE_FUNCTION);
                arrayList3.add(an40.FN);
                arrayList3.add(an40.IF);
                arrayList3.add(an40.QUOTE);
                arrayList3.add(an40.RETURN);
                arrayList3.add(an40.SWITCH);
                arrayList3.add(an40.TERNARY);
                g620Var.r(y440Var3);
                y440 y440Var4 = new y440((byte) 3);
                an40 an40Var4 = an40.AND;
                ArrayList arrayList4 = y440Var4.a;
                arrayList4.add(an40Var4);
                arrayList4.add(an40.NOT);
                arrayList4.add(an40.OR);
                g620Var.r(y440Var4);
                y440 y440Var5 = new y440((byte) 4);
                an40 an40Var5 = an40.FOR_IN;
                ArrayList arrayList5 = y440Var5.a;
                arrayList5.add(an40Var5);
                arrayList5.add(an40.FOR_IN_CONST);
                arrayList5.add(an40.FOR_IN_LET);
                arrayList5.add(an40.FOR_LET);
                arrayList5.add(an40.FOR_OF);
                arrayList5.add(an40.FOR_OF_CONST);
                arrayList5.add(an40.FOR_OF_LET);
                arrayList5.add(an40.WHILE);
                g620Var.r(y440Var5);
                y440 y440Var6 = new y440((byte) 5);
                an40 an40Var6 = an40.ADD;
                ArrayList arrayList6 = y440Var6.a;
                arrayList6.add(an40Var6);
                arrayList6.add(an40.DIVIDE);
                arrayList6.add(an40.MODULUS);
                arrayList6.add(an40.MULTIPLY);
                arrayList6.add(an40.NEGATE);
                arrayList6.add(an40.POST_DECREMENT);
                arrayList6.add(an40.POST_INCREMENT);
                arrayList6.add(an40.PRE_DECREMENT);
                arrayList6.add(an40.PRE_INCREMENT);
                arrayList6.add(an40.SUBTRACT);
                g620Var.r(y440Var6);
                y440 y440Var7 = new y440((byte) 7);
                an40 an40Var7 = an40.ASSIGN;
                ArrayList arrayList7 = y440Var7.a;
                arrayList7.add(an40Var7);
                arrayList7.add(an40.CONST);
                arrayList7.add(an40.CREATE_ARRAY);
                arrayList7.add(an40.CREATE_OBJECT);
                arrayList7.add(an40.EXPRESSION_LIST);
                arrayList7.add(an40.GET);
                arrayList7.add(an40.GET_INDEX);
                arrayList7.add(an40.GET_PROPERTY);
                arrayList7.add(an40.NULL);
                arrayList7.add(an40.SET_PROPERTY);
                arrayList7.add(an40.TYPEOF);
                arrayList7.add(an40.UNDEFINED);
                arrayList7.add(an40.VAR);
                g620Var.r(y440Var7);
                this.c = g620Var;
                gi40 gi40Var = new gi40((gi40) null, g620Var);
                this.e = gi40Var;
                this.d = gi40Var.j();
                j0f j0fVar = new j0f();
                HashMap map = new HashMap();
                j0fVar.a = map;
                this.f = j0fVar;
                gi40Var.z("require", new s670(j0fVar));
                map.put("internal.platform", new pa40((byte) 1));
                gi40Var.z("runtime.counter", new ow30(Double.valueOf(0.0d)));
                break;
        }
    }

    public static String N(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        v240 v240VarZ = w240.z();
        v240VarZ.d();
        w240.C((w240) v240VarZ.c, 5);
        xg60 xg60VarA = bh60.A(bArr, 0, bArr.length);
        v240VarZ.d();
        w240.A((w240) v240VarZ.c, xg60VarA);
        return Base64.encodeToString(((w240) v240VarZ.c()).c(), 11);
    }

    public static gi40 k(Reader reader, zzbud zzbudVar) {
        try {
            try {
                gi40 gi40Var = new gi40(new JsonReader(reader), zzbudVar);
                kf60.w(reader);
                return gi40Var;
            } catch (Throwable th) {
                kf60.w(reader);
                throw th;
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e) {
            throw new zzezy("unable to parse ServerResponse", e);
        }
    }

    public void A(hb60 hb60Var) throws GeneralSecurityException {
        hb60Var.getClass();
        wb60 wb60Var = new wb60(tb60.class, hb60Var.a);
        HashMap map = (HashMap) this.f;
        if (!map.containsKey(wb60Var)) {
            map.put(wb60Var, hb60Var);
            return;
        }
        hb60 hb60Var2 = (hb60) map.get(wb60Var);
        if (!hb60Var2.equals(hb60Var) || hb60Var != hb60Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(wb60Var.toString()));
        }
    }

    public p150 B(Set set) {
        return new p150(set);
    }

    public synchronized void C(MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put("aid", null);
            map.put("evt", motionEvent);
            this.d.getClass().getDeclaredMethod("he", Map.class).invoke(this.d, map);
            ((rc2) this.f).v(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfnl(2005, e);
        }
    }

    public void D(jb60 jb60Var) throws GeneralSecurityException {
        xb60 xb60Var = new xb60(jb60Var.a, tb60.class);
        HashMap map = (HashMap) this.e;
        if (!map.containsKey(xb60Var)) {
            map.put(xb60Var, jb60Var);
            return;
        }
        jb60 jb60Var2 = (jb60) map.get(xb60Var);
        if (!jb60Var2.equals(jb60Var) || jb60Var != jb60Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(xb60Var.toString()));
        }
    }

    public synchronized int E() {
        try {
        } catch (Exception e) {
            throw new zzfnl(2006, e);
        }
        return ((Integer) this.d.getClass().getDeclaredMethod("lcs", null).invoke(this.d, null)).intValue();
    }

    public lpi F(final int i, final long j, final String str) {
        final String strB;
        m660 m660Var = (m660) this.e;
        pv60 pv60Var = (pv60) this.c;
        if (i > pv60Var.a) {
            gt50 gt50Var = (gt50) this.f;
            if (gt50Var == null || !pv60Var.d) {
                return ha50.e(a270.zzc);
            }
            g470.A.getClass();
            w040 w040Var = new w040(System.currentTimeMillis(), "", str, 2);
            cf50 cf50Var = gt50Var.a;
            cf50Var.getClass();
            cf50Var.b(new f000((Object) cf50Var, (Object) w040Var, (byte) 21));
            return ha50.e(a270.zzd);
        }
        if (((Boolean) qb40.d.c.a(xa40.k8)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i));
            strB = d6e.B(String.valueOf(builderClearQuery.build()), "&", encodedQuery);
        } else {
            strB = str;
        }
        g560 g560Var = new g560() { // from class: ft50
            @Override // defpackage.g560
            public final lpi a(Object obj) {
                a270 a270Var = (a270) obj;
                if (a270Var != a270.zzc) {
                    return ha50.e(a270Var);
                }
                gi40 gi40Var = this.a;
                pv60 pv60Var2 = (pv60) gi40Var.c;
                long j2 = pv60Var2.b;
                int i2 = i;
                if (i2 != 1) {
                    j2 = (long) (pv60Var2.c * j);
                }
                return gi40Var.F(i2 + 1, j2, str);
            }
        };
        if (j == 0) {
            final byte b = 1;
            return ha50.h(m660Var.b(new Callable(this) { // from class: et50
                public final /* synthetic */ gi40 c;

                {
                    this.c = this;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    byte b2 = b;
                    String str2 = strB;
                    gi40 gi40Var = this.c;
                    switch (b2) {
                        case 0:
                            break;
                    }
                    return ((g370) gi40Var.d).l(str2);
                }
            }), g560Var, m660Var);
        }
        final byte b2 = 0;
        Callable callable = new Callable(this) { // from class: et50
            public final /* synthetic */ gi40 c;

            {
                this.c = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                byte b3 = b2;
                String str2 = strB;
                gi40 gi40Var = this.c;
                switch (b3) {
                    case 0:
                        break;
                }
                return ((g370) gi40Var.d).l(str2);
            }
        };
        m660Var.getClass();
        r660 r660Var = new r660(callable);
        return ha50.h(new k660(r660Var, m660Var.d.schedule(r660Var, j, TimeUnit.MILLISECONDS)), g560Var, m660Var);
    }

    public dr50 G() {
        dq50 dq50VarF = ((l050) this.d).f();
        zzm zzmVar = dq50VarF.d;
        String str = dq50VarF.f;
        zzx zzxVar = dq50VarF.j;
        zzfcj zzfcjVar = (zzfcj) ((xq50) this.c).d;
        return new dr50(zzmVar, str, new nm40(zzfcjVar.b).a().j, zzfcjVar.h, zzxVar);
    }

    public y760 H() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarB;
        f860 f860Var = (f860) this.c;
        if (f860Var == null) {
            vf30.h("Cannot build without parameters");
            return null;
        }
        sk40 sk40Var2 = (sk40) this.d;
        if (sk40Var2 == null || (sk40Var = (sk40) this.e) == null) {
            vf30.h("Cannot build without key material");
            return null;
        }
        if (f860Var.a != ((qg60) sk40Var2.b).a.length) {
            vf30.h("AES key size mismatch");
            return null;
        }
        if (f860Var.b != ((qg60) sk40Var.b).a.length) {
            vf30.h("HMAC key size mismatch");
            return null;
        }
        if (f860Var.a() && ((Integer) this.f) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((f860) this.c).a() && ((Integer) this.f) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        d860 d860Var = ((f860) this.c).e;
        if (d860Var == d860.f) {
            qg60VarB = gb60.a;
        } else if (d860Var == d860.e) {
            qg60VarB = gb60.a(((Integer) this.f).intValue());
        } else {
            if (d860Var != d860.d) {
                k530.f("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(d860Var)));
                return null;
            }
            qg60VarB = gb60.b(((Integer) this.f).intValue());
        }
        return new y760((f860) this.c, (sk40) this.d, (sk40) this.e, qg60VarB, (Integer) this.f);
    }

    public j860 I() throws GeneralSecurityException {
        Integer num = (Integer) this.c;
        if (num == null) {
            vf30.h("Key size is not set");
            return null;
        }
        if (((Integer) this.d) == null) {
            vf30.h("IV size is not set");
            return null;
        }
        if (((Integer) this.e) == null) {
            vf30.h("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = ((Integer) this.d).intValue();
        ((Integer) this.e).getClass();
        return new j860(iIntValue, iIntValue2, (i860) this.f);
    }

    public n860 J() throws GeneralSecurityException {
        Integer num = (Integer) this.c;
        if (num == null) {
            vf30.h("Key size is not set");
            return null;
        }
        if (((Integer) this.d) == null) {
            vf30.h("IV size is not set");
            return null;
        }
        if (((Integer) this.e) == null) {
            vf30.h("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        ((Integer) this.d).getClass();
        ((Integer) this.e).getClass();
        return new n860(iIntValue, (m860) this.f);
    }

    public lc60 K() throws GeneralSecurityException {
        Integer num = (Integer) this.c;
        if (num == null) {
            vf30.h("key size is not set");
            return null;
        }
        if (((Integer) this.d) == null) {
            vf30.h("tag size is not set");
            return null;
        }
        if (((jc60) this.e) == null) {
            vf30.h("hash type is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.c));
        }
        Integer num2 = (Integer) this.d;
        int iIntValue = num2.intValue();
        jc60 jc60Var = (jc60) this.e;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (jc60Var == jc60.b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (jc60Var == jc60.c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (jc60Var == jc60.d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (jc60Var == jc60.e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (jc60Var != jc60.f) {
                vf30.h("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new lc60(((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (kc60) this.f, (jc60) this.e);
    }

    public synchronized void L() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.d.getClass().getDeclaredMethod("close", null).invoke(this.d, null);
            ((rc2) this.f).v(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfnl(2003, e);
        }
    }

    public synchronized boolean M() {
        try {
        } catch (Exception e) {
            throw new zzfnl(2001, e);
        }
        return ((Boolean) this.d.getClass().getDeclaredMethod("init", null).invoke(this.d, null)).booleanValue();
    }

    public synchronized byte[] O(HashMap map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            ((rc2) this.f).u(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) this.d.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.d, null, map);
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        xh40 xh40Var = (xh40) obj;
        zvz.N("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.d;
        sp40 sp40Var = (sp40) this.e;
        ii40 ii40Var = (ii40) this.f;
        uh40 uh40Var = (uh40) this.c;
        try {
            m170 m170Var = g470.A.c;
            String string = UUID.randomUUID().toString();
            if40.o.a(string, new hi40(ii40Var, uh40Var, sp40Var));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", ((ai40) ii40Var.d).c(obj2));
            xh40Var.n((String) ii40Var.b, jSONObject);
        } catch (Exception e) {
            try {
                sp40Var.b(e);
                zvz.U("Unable to invokeJavascript", e);
            } finally {
                uh40Var.E();
            }
        }
    }

    @Override // defpackage.h840
    public void b(ja40 ja40Var) {
        k840 k840Var = (k840) ((ka40) ja40Var.c).I().n();
        j840 j840Var = (j840) this.c;
        k840Var.d();
        ((l840) k840Var.c).A(j840Var);
        ja40Var.d();
        ((ka40) ja40Var.c).F((l840) k840Var.c());
        ea40 ea40Var = (ea40) ((ka40) ja40Var.c).J().n();
        String str = (String) this.d;
        ea40Var.d();
        ((fa40) ea40Var.c).z(str);
        c940 c940Var = (c940) this.e;
        ea40Var.d();
        ((fa40) ea40Var.c).A(c940Var);
        ja40Var.d();
        ((ka40) ja40Var.c).H((fa40) ea40Var.c());
        String str2 = (String) this.f;
        ja40Var.d();
        ((ka40) ja40Var.c).B(str2);
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        hs50 hs50Var;
        byte b = 0;
        switch (this.b) {
            case 2:
                ((wt40) this.f).s((List) this.c, (String) this.d, (Map) obj);
                return;
            case 5:
                ((yw40) this.f).e.a(new xw40((it50) this.c, (String) obj, (sk40) this.e, b));
                return;
            case 7:
                t850 t850Var = (t850) this.f;
                cf50 cf50Var = t850Var.i;
                yw40 yw40Var = (yw40) this.e;
                gt40 gt40Var = (gt40) obj;
                fp50 fp50Var = (fp50) this.c;
                gt40Var.N0(fp50Var, (hp50) this.d);
                wt40 wt40VarW = gt40Var.W();
                qa40 qa40Var = xa40.L9;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && wt40VarW != null) {
                    wt40VarW.c(yw40Var, cf50Var, t850Var.j);
                    wt40VarW.g(yw40Var, cf50Var, t850Var.d);
                }
                if (!((Boolean) qb40Var.c.a(xa40.Cc)).booleanValue() || wt40VarW == null) {
                    return;
                }
                pt40 pt40Var = wt40VarW.b;
                if (g470.A.w.h(pt40Var.getContext())) {
                    wt40VarW.i("/logScionEvent");
                    new HashMap();
                    wt40VarW.b("/logScionEvent", new mf40(pt40Var.getContext(), fp50Var.w0));
                    return;
                }
                return;
            case 12:
                cy40 cy40Var = (cy40) obj;
                synchronized (((ao50) this.f)) {
                    try {
                        ao50 ao50Var = (ao50) this.f;
                        if (ao50Var.m) {
                            ao50Var.c();
                        }
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var = (hs50) this.c) == null) {
                            is50 is50Var = ((ao50) this.f).i;
                            ds50 ds50Var = (ds50) this.d;
                            ds50Var.b(cy40Var.a.b);
                            ds50Var.G(cy40Var.f.b);
                            ds50Var.d(true);
                            is50Var.b(ds50Var.o());
                        } else {
                            hs50Var.g(cy40Var.a.b);
                            hs50Var.e(cy40Var.f.b);
                            ds50 ds50Var2 = (ds50) this.d;
                            ds50Var2.d(true);
                            hs50Var.a(ds50Var2);
                            hs50Var.h();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                String str = (String) obj;
                fp50 fp50VarV = ((gt40) this.c).V();
                if (fp50VarV == null || fp50VarV.i0) {
                    hp50 hp50VarN0 = ((gt40) this.c).n0();
                    if (hp50VarN0 == null) {
                        g470.A.g.h("BufferingGmsgHandlers.getBufferingClickGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                        return;
                    }
                    g470 g470Var = g470.A;
                    g470Var.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zA = g470Var.g.a(((gt40) this.c).getContext());
                    boolean z = ((Boolean) qb40.d.c.a(xa40.S5)).booleanValue() && fp50VarV != null && fp50VarV.S;
                    if (fp50VarV != null && fp50VarV.d0 != null) {
                        b = 1;
                    }
                    w040 w040Var = new w040(jCurrentTimeMillis, hp50VarN0.b, str, (zA || z || b != 0) ? 2 : 1);
                    cf50 cf50Var2 = (cf50) this.f;
                    cf50Var2.getClass();
                    cf50Var2.b(new f000((Object) cf50Var2, (Object) w040Var, (byte) 21));
                    return;
                }
                sk40 sk40Var = fp50VarV.x0;
                qa40 qa40Var2 = xa40.H9;
                qb40 qb40Var2 = qb40.d;
                if (!((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue() || ((yw40) this.d) == null || !yw40.b(str)) {
                    ((it50) this.e).a(str, sk40Var, null);
                    return;
                }
                yw40 yw40Var2 = (yw40) this.d;
                it50 it50Var = (it50) this.e;
                Random random = ua40.f.e;
                yw40Var2.getClass();
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                lpi lpiVarI = ha50.i(yw40Var2.c(str, yw40Var2.d.a, random), ((Integer) qb40Var2.c.a(xa40.U9)).intValue(), TimeUnit.MILLISECONDS, yw40Var2.g);
                lpiVarI.k(new d660(lpiVarI, new gi40(yw40Var2, it50Var, str, sk40Var, (byte) 5), b), yw40Var2.e);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00fc A[Catch: NumberFormatException | JSONException -> 0x0108, NumberFormatException | JSONException -> 0x0108, TRY_LEAVE, TryCatch #1 {NumberFormatException | JSONException -> 0x0108, blocks: (B:9:0x002f, B:21:0x005b, B:21:0x005b, B:23:0x0063, B:23:0x0063, B:25:0x0070, B:25:0x0070, B:27:0x0082, B:27:0x0082, B:28:0x008b, B:28:0x008b, B:46:0x00fc, B:46:0x00fc, B:29:0x0090, B:29:0x0090, B:31:0x0098, B:31:0x0098, B:33:0x00a5, B:33:0x00a5, B:35:0x00b7, B:35:0x00b7, B:36:0x00c0, B:36:0x00c0, B:37:0x00c4, B:37:0x00c4, B:39:0x00cc, B:39:0x00cc, B:40:0x00d4, B:40:0x00d4, B:42:0x00dc, B:42:0x00dc, B:43:0x00e8, B:43:0x00e8, B:45:0x00f0, B:45:0x00f0), top: B:64:0x002f, outer: #0 }] */
    public Bundle d() {
        uj60 uj60Var = (uj60) this.f;
        ln60 ln60Var = (ln60) uj60Var.c;
        if (((Bundle) this.e) == null) {
            String string = uj60Var.c2().getString((String) this.c, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                pz60.a();
                                                if (ln60Var.h.e2(null, se40.H0)) {
                                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                    int length = jSONArray2.length();
                                                    long[] jArr = new long[length];
                                                    for (int i2 = 0; i2 < length; i2++) {
                                                        jArr[i2] = jSONArray2.optLong(i2);
                                                    }
                                                    bundle.putLongArray(string2, jArr);
                                                }
                                            } else {
                                                uj60Var.j().h.a(string3, "Unrecognized persisted bundle type. Type");
                                            }
                                        } else if (string3.equals("ia")) {
                                            pz60.a();
                                            if (ln60Var.h.e2(null, se40.H0)) {
                                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                                int length2 = jSONArray3.length();
                                                int[] iArr = new int[length2];
                                                for (int i3 = 0; i3 < length2; i3++) {
                                                    iArr[i3] = jSONArray3.optInt(i3);
                                                }
                                                bundle.putIntArray(string2, iArr);
                                            }
                                        } else {
                                            uj60Var.j().h.a(string3, "Unrecognized persisted bundle type. Type");
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        uj60Var.j().h.a(string3, "Unrecognized persisted bundle type. Type");
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    uj60Var.j().h.a(string3, "Unrecognized persisted bundle type. Type");
                                }
                            } else if (string3.equals(DateTokenConverter.CONVERTER_KEY)) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                uj60Var.j().h.a(string3, "Unrecognized persisted bundle type. Type");
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            uj60Var.j().h.b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.e = bundle;
                } catch (JSONException unused2) {
                    uj60Var.j().h.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.e) == null) {
                this.e = (Bundle) this.d;
            }
        }
        if (ln60Var.h.e2(null, se40.j1)) {
            Bundle bundle2 = (Bundle) this.e;
            cn1.x(bundle2);
            return new Bundle(bundle2);
        }
        Bundle bundle3 = (Bundle) this.e;
        cn1.x(bundle3);
        return bundle3;
    }

    public b140 e(String str) {
        do {
            HashMap map = (HashMap) this.e;
            if (map.containsKey(str)) {
                return (b140) map.get(str);
            }
            this = (gi40) this.c;
        } while (this != null);
        k530.l(d6e.m(str, " is not defined"));
        return null;
    }

    public b140 f(cu30 cu30Var) {
        b140 b140VarP = b140.p1;
        Iterator itY = cu30Var.y();
        while (itY.hasNext()) {
            b140VarP = ((g620) this.d).p(this, cu30Var.n(((Integer) itY.next()).intValue()));
            if (b140VarP instanceof gx30) {
                break;
            }
        }
        return b140VarP;
    }

    public b140 g(b140 b140Var) {
        return ((g620) this.d).p(this, b140Var);
    }

    @Override // defpackage.bs60
    public void h(JsonWriter jsonWriter) throws IOException {
        String str = (String) this.c;
        String str2 = (String) this.d;
        Map map = (Map) this.e;
        byte[] bArr = (byte[]) this.f;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        mt60.e(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(Base64.encodeToString(bArr, 0));
        }
        jsonWriter.endObject();
    }

    public b140 i(gi40 gi40Var, n760... n760VarArr) {
        b140 b140VarB = b140.p1;
        for (n760 n760Var : n760VarArr) {
            b140VarB = lz50.b(n760Var);
            y450.g((gi40) this.e);
            if ((b140VarB instanceof c340) || (b140VarB instanceof t140)) {
                b140VarB = ((g620) this.c).p(gi40Var, b140VarB);
            }
        }
        return b140VarB;
    }

    public gi40 j() {
        return new gi40(this, (g620) this.d);
    }

    public void l() {
        this.d = 12;
    }

    public void m(int i) throws GeneralSecurityException {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.d = Integer.valueOf(i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0095 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0100 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0104 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0108 A[Catch: JSONException -> 0x0092, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x010f A[Catch: JSONException -> 0x0092, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0092, blocks: (B:21:0x0082, B:23:0x0086, B:49:0x010b, B:26:0x0095, B:28:0x0099, B:29:0x00a4, B:31:0x00a8, B:32:0x00b7, B:34:0x00bb, B:35:0x00ca, B:37:0x00ce, B:38:0x00d9, B:40:0x00eb, B:42:0x00f8, B:43:0x00fc, B:45:0x0100, B:46:0x0104, B:48:0x0108, B:50:0x010f), top: B:58:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0049 A[SYNTHETIC] */
    public void n(Bundle bundle) {
        Bundle bundle2;
        SharedPreferences.Editor editorEdit;
        int size;
        String str;
        JSONArray jSONArray;
        Object obj;
        uj60 uj60Var;
        JSONObject jSONObject;
        Bundle bundle3 = bundle;
        uj60 uj60Var2 = (uj60) this.f;
        ln60 ln60Var = (ln60) uj60Var2.c;
        String str2 = null;
        if (bundle3 != null) {
            if (ln60Var.h.e2(null, se40.j1)) {
                bundle2 = new Bundle(bundle3);
            }
            editorEdit = uj60Var2.c2().edit();
            size = bundle2.size();
            str = (String) this.c;
            if (size == 0) {
                editorEdit.remove(str);
            } else {
                jSONArray = new JSONArray();
                for (String str3 : bundle2.keySet()) {
                    obj = bundle2.get(str3);
                    if (obj != null) {
                        try {
                            jSONObject = new JSONObject();
                            jSONObject.put("n", str3);
                            pz60.a();
                            if (ln60Var.h.e2(str2, se40.H0)) {
                                uj60Var = uj60Var2;
                                try {
                                    if (obj instanceof String) {
                                        jSONObject.put("v", String.valueOf(obj));
                                        jSONObject.put("t", "s");
                                    } else if (obj instanceof Long) {
                                        jSONObject.put("v", String.valueOf(obj));
                                        jSONObject.put("t", "l");
                                    } else if (obj instanceof int[]) {
                                        jSONObject.put("v", Arrays.toString((int[]) obj));
                                        jSONObject.put("t", "ia");
                                    } else if (obj instanceof long[]) {
                                        jSONObject.put("v", Arrays.toString((long[]) obj));
                                        jSONObject.put("t", "la");
                                    } else if (obj instanceof Double) {
                                        jSONObject.put("v", String.valueOf(obj));
                                        jSONObject.put("t", DateTokenConverter.CONVERTER_KEY);
                                    } else {
                                        uj60Var.j().h.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                                    }
                                    jSONArray.put(jSONObject);
                                } catch (JSONException e) {
                                    e = e;
                                    uj60Var.j().h.a(e, "Cannot serialize bundle value to SharedPreferences");
                                }
                            } else {
                                uj60Var = uj60Var2;
                                jSONObject.put("v", String.valueOf(obj));
                                if (obj instanceof String) {
                                    jSONObject.put("t", "s");
                                } else if (obj instanceof Long) {
                                    jSONObject.put("t", "l");
                                } else if (obj instanceof Double) {
                                    jSONObject.put("t", DateTokenConverter.CONVERTER_KEY);
                                } else {
                                    uj60Var.j().h.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                                }
                                jSONArray.put(jSONObject);
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            uj60Var = uj60Var2;
                        }
                        uj60Var2 = uj60Var;
                        str2 = null;
                    }
                }
                editorEdit.putString(str, jSONArray.toString());
            }
            editorEdit.apply();
            this.e = bundle2;
        }
        bundle3 = new Bundle();
        bundle2 = bundle3;
        editorEdit = uj60Var2.c2().edit();
        size = bundle2.size();
        str = (String) this.c;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            jSONArray = new JSONArray();
            while (r9.hasNext()) {
                obj = bundle2.get(str3);
                if (obj != null) {
                    jSONObject = new JSONObject();
                    jSONObject.put("n", str3);
                    pz60.a();
                    if (ln60Var.h.e2(str2, se40.H0)) {
                        uj60Var = uj60Var2;
                        if (obj instanceof String) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", DateTokenConverter.CONVERTER_KEY);
                        } else {
                            uj60Var.j().h.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    } else {
                        uj60Var = uj60Var2;
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", DateTokenConverter.CONVERTER_KEY);
                        } else {
                            uj60Var.j().h.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    }
                    uj60Var2 = uj60Var;
                    str2 = null;
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.e = bundle2;
    }

    public void o(String str, b140 b140Var) {
        if (((HashMap) this.f).containsKey(str)) {
            return;
        }
        HashMap map = (HashMap) this.e;
        if (b140Var == null) {
            map.remove(str);
        } else {
            map.put(str, b140Var);
        }
    }

    public void p(oa60 oa60Var) throws GeneralSecurityException {
        oa60Var.getClass();
        wb60 wb60Var = new wb60(sb60.class, oa60Var.a);
        HashMap map = (HashMap) this.d;
        if (!map.containsKey(wb60Var)) {
            map.put(wb60Var, oa60Var);
            return;
        }
        oa60 oa60Var2 = (oa60) map.get(wb60Var);
        if (!oa60Var2.equals(oa60Var) || oa60Var != oa60Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(wb60Var.toString()));
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        hs50 hs50Var;
        int i;
        switch (this.b) {
            case 2:
                zvz.W("Failed to parse gmsg params for: ".concat(String.valueOf((Uri) this.e)));
                return;
            case 5:
                ((yw40) this.f).e.a(new p830((Object) this, (Serializable) th, this.c, this.d, this.e, (byte) 2));
                return;
            case 7:
                return;
            case 12:
                if (((Boolean) qb40.d.c.a(xa40.v5)).booleanValue()) {
                    zvz.O("Banner ad failed to load", th);
                }
                synchronized (((ao50) this.f)) {
                    zze zzeVarC = qq50.c(th, ((nz40) ((fv40) this.e).N.g()).l);
                    ((ao50) this.f).n = zzeVarC;
                    ((z050) ((fv40) this.e).G.g()).b1(zzeVarC);
                    nq50.d(zzeVarC.b, "BannerAdLoader.onFailure", th);
                    ao50 ao50Var = (ao50) this.f;
                    if (ao50Var.m) {
                        ao50Var.e();
                        ao50 ao50Var2 = (ao50) this.f;
                        c250 c250Var = ao50Var2.h;
                        u250 u250Var = ao50Var2.j;
                        synchronized (u250Var) {
                            i = u250Var.b;
                        }
                        c250Var.V1(i);
                    }
                    if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var = (hs50) this.c) == null) {
                        is50 is50Var = ((ao50) this.f).i;
                        ds50 ds50Var = (ds50) this.d;
                        ds50Var.s(zzeVarC);
                        ds50Var.g(th);
                        ds50Var.d(false);
                        is50Var.b(ds50Var.o());
                    } else {
                        hs50Var.c(zzeVarC);
                        ds50 ds50Var2 = (ds50) this.d;
                        ds50Var2.g(th);
                        ds50Var2.d(false);
                        hs50Var.a(ds50Var2);
                        hs50Var.h();
                    }
                }
                return;
            default:
                return;
        }
    }

    public void t(int i) throws InvalidAlgorithmParameterException {
        switch (this.b) {
            case 23:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.c = Integer.valueOf(i);
                return;
            case 24:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.c = Integer.valueOf(i);
                return;
            default:
                this.c = Integer.valueOf(i);
                return;
        }
    }

    public void u(qa60 qa60Var) throws GeneralSecurityException {
        xb60 xb60Var = new xb60(qa60Var.a, sb60.class);
        HashMap map = (HashMap) this.c;
        if (!map.containsKey(xb60Var)) {
            map.put(xb60Var, qa60Var);
            return;
        }
        qa60 qa60Var2 = (qa60) map.get(xb60Var);
        if (!qa60Var2.equals(qa60Var) || qa60Var != qa60Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(xb60Var.toString()));
        }
    }

    public boolean v(String str) {
        while (!((HashMap) this.e).containsKey(str)) {
            this = (gi40) this.c;
            if (this == null) {
                return false;
            }
        }
        return true;
    }

    public void w() {
        switch (this.b) {
            case 23:
                this.e = 16;
                break;
            default:
                this.e = 16;
                break;
        }
    }

    public void x(int i) {
        this.d = Integer.valueOf(i);
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) throws zzden {
        boolean zC0;
        ck40 ck40Var = (ck40) this.d;
        try {
            int iOrdinal = ((jo) this.e).ordinal();
            if (iOrdinal == 1) {
                zC0 = ck40Var.c0(new ngn(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zC0 = ck40Var.S(new ngn(context));
                    }
                    throw new zzden("Adapter failed to show.");
                }
                zC0 = ck40Var.W1(new ngn(context));
            }
            if (zC0) {
                f150 f150Var = (f150) this.f;
                if (f150Var == null) {
                    return;
                }
                if (((Boolean) qb40.d.c.a(xa40.v1)).booleanValue() || ((fp50) this.c).Y != 2) {
                    return;
                }
                f150Var.i();
                return;
            }
            throw new zzden("Adapter failed to show.");
        } catch (Throwable th) {
            throw new zzden(th);
        }
    }

    public void z(String str, b140 b140Var) {
        HashMap map;
        while (true) {
            map = (HashMap) this.e;
            gi40 gi40Var = (gi40) this.c;
            if (map.containsKey(str) || gi40Var == null || !gi40Var.v(str)) {
                break;
            } else {
                this = gi40Var;
            }
        }
        if (((HashMap) this.f).containsKey(str)) {
            return;
        }
        if (b140Var == null) {
            map.remove(str);
        } else {
            map.put(str, b140Var);
        }
    }

    private final void q(Throwable th) {
    }

    private final void r(Throwable th) {
    }

    public gi40(View view, gt40 gt40Var, bz40 bz40Var, gp50 gp50Var) {
        this.b = (byte) 6;
        this.d = view;
        this.f = gt40Var;
        this.c = bz40Var;
        this.e = gp50Var;
    }

    public gi40(Object obj, f2w f2wVar, m45 m45Var, rc2 rc2Var) {
        this.b = (byte) 20;
        this.d = obj;
        this.c = f2wVar;
        this.e = m45Var;
        this.f = rc2Var;
    }

    public /* synthetic */ gi40(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj;
    }

    public /* synthetic */ gi40(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public gi40(av40 av40Var, kz2 kz2Var) {
        this.b = (byte) 3;
        this.d = av40Var;
        this.c = kz2Var;
        byte b = 4;
        this.e = rl60.b(new bn50(av40Var.p, b));
        mn50 mn50Var = new mn50(kz2Var, (byte) 1);
        mn50 mn50Var2 = new mn50(kz2Var, (byte) 2);
        mn50 mn50Var3 = new mn50(kz2Var, b);
        iu40 iu40Var = av40Var.g;
        rl60 rl60Var = av40Var.d;
        new ar40((wl60) iu40Var, (wl60) rl60Var, (wl60) mn50Var, (wl60) mn50Var2, (wl60) mn50Var3, (byte) 17);
        byte b2 = 0;
        new bn50(iu40Var, b2);
        mn50 mn50Var4 = new mn50(kz2Var, b2);
        new sf40(mn50Var4, (byte) 21);
        new iy40(rl60Var, iu40Var, (byte) 14);
        mn50 mn50Var5 = new mn50(kz2Var, (byte) 3);
        mn50 mn50Var6 = new mn50(kz2Var, (byte) 6);
        rl60 rl60Var2 = av40Var.O;
        new da50(rl60Var2, mn50Var5, mn50Var3, mn50Var4, rl60Var, mn50Var6, mn50Var6);
        new bi40((sl60) mn50Var4, (wl60) rl60Var2, (wl60) rl60Var, (byte) 26);
        mn50 mn50Var7 = new mn50(kz2Var, (byte) 5);
        rl60 rl60VarB = rl60.b(k4q.f);
        rl60 rl60VarB2 = rl60.b(hvo.k);
        rl60 rl60VarB3 = rl60.b(c5q.i);
        rl60 rl60VarB4 = rl60.b(p9q.T);
        int i = ul60.b;
        LinkedHashMap linkedHashMapB = zu50.b(4);
        ur50 ur50Var = ur50.GMS_SIGNALS;
        av50.a(ur50Var, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var, rl60VarB);
        ur50 ur50Var2 = ur50.BUILD_URL;
        av50.a(ur50Var2, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var2, rl60VarB2);
        ur50 ur50Var3 = ur50.HTTP;
        av50.a(ur50Var3, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var3, rl60VarB3);
        ur50 ur50Var4 = ur50.PRE_PROCESS;
        av50.a(ur50Var4, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var4, rl60VarB4);
        rl60 rl60VarB5 = rl60.b(new bi40((sl60) mn50Var7, (wl60) av40Var.g, (wl60) new ul60(linkedHashMapB), (byte) 8));
        int i2 = xl60.c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(rl60VarB5);
        this.f = rl60.b(new kl50(av40Var.d, new x050(new xl60(list, arrayList), (byte) 24)));
    }

    public /* synthetic */ gi40(av40 av40Var, gv40 gv40Var, Long l, String str) {
        this.b = (byte) 4;
        this.e = av40Var;
        this.f = gv40Var;
        this.c = l;
        this.d = str;
    }

    public gi40(fp50 fp50Var, ck40 ck40Var, jo joVar) {
        this.b = (byte) 10;
        this.f = null;
        this.c = fp50Var;
        this.d = ck40Var;
        this.e = joVar;
    }

    public gi40(xq50 xq50Var, l050 l050Var, Executor executor) {
        this.b = HttpConstants.CR;
        this.c = xq50Var;
        this.d = l050Var;
        this.e = executor;
    }

    public gi40(e570 e570Var, boolean[] zArr) {
        this.b = (byte) 29;
        this.c = e570Var;
        this.d = zArr;
        int i = e570Var.a;
        this.e = new boolean[i];
        this.f = new boolean[i];
    }

    public gi40(Context context, pt40 pt40Var, pt40 pt40Var2) {
        this.b = (byte) 1;
        this.c = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.e = pt40Var;
        this.d = pt40Var2;
        this.f = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public gi40(JsonReader jsonReader, zzbud zzbudVar) throws IOException {
        Bundle bundle;
        Bundle bundle2;
        this.b = (byte) 16;
        this.f = zzbudVar;
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && zzbudVar != null && (bundle2 = zzbudVar.n) != null) {
            n830.k(g470.A, bundle2, fa50.SERVER_RESPONSE_PARSE_START.zza());
        }
        ?? arrayList = Collections.EMPTY_LIST;
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        hp50 hp50Var = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("responses".equals(strNextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(strNextName2)) {
                        arrayList = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            arrayList.add(new fp50(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (strNextName2.equals("common")) {
                        hp50Var = new hp50(jsonReader);
                        if (((Boolean) qb40.d.c.a(xa40.c2)).booleanValue() && zzbudVar != null && (bundle = zzbudVar.n) != null) {
                            bundle.putLong(fa50.NORMALIZATION_AD_RESPONSE_START.zza(), hp50Var.s);
                            bundle.putLong(fa50.NORMALIZATION_AD_RESPONSE_END.zza(), hp50Var.t);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.endArray();
            } else if (strNextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String strNextString = null;
                    JSONObject jSONObjectI = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        if ("name".equals(strNextName3)) {
                            strNextString = jsonReader.nextString();
                        } else if ("info".equals(strNextName3)) {
                            jSONObjectI = al40.i(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (strNextString != null) {
                        arrayList2.add(new yp50(strNextString, jSONObjectI));
                    }
                    jsonReader.endObject();
                }
                jsonReader.endArray();
            }
        }
        this.e = arrayList2;
        this.c = arrayList;
        this.d = hp50Var == null ? new hp50(new JsonReader(new StringReader("{}"))) : hp50Var;
    }

    public gi40(g260 g260Var, ne20 ne20Var, on50 on50Var, on50 on50Var2) {
        Object objT;
        this.b = (byte) 15;
        if (g260Var != null) {
            objT = o160.t(g260Var);
        } else {
            m160 m160Var = o160.c;
            objT = g260.f;
        }
        this.c = objT;
        this.d = ne20Var;
        this.e = on50Var;
        this.f = on50Var2;
    }

    public gi40(yb60 yb60Var) {
        this.b = (byte) 25;
        this.c = new HashMap(yb60Var.a);
        this.d = new HashMap(yb60Var.b);
        this.e = new HashMap(yb60Var.c);
        this.f = new HashMap(yb60Var.d);
    }

    public gi40(Context context, Executor executor, rc2 rc2Var, tv50 tv50Var) {
        this.b = (byte) 19;
        this.c = context;
        this.d = executor;
        this.e = rc2Var;
    }

    public gi40(gi40 gi40Var, g620 g620Var) {
        this.b = (byte) 27;
        this.e = new HashMap();
        this.f = new HashMap();
        this.c = gi40Var;
        this.d = g620Var;
    }

    public gi40(uj60 uj60Var, String str) {
        this.b = (byte) 28;
        this.f = uj60Var;
        cn1.u(str);
        this.c = str;
        if (((ln60) uj60Var.c).h.e2(null, se40.j1)) {
            this.d = new Bundle();
        } else {
            this.d = new Bundle();
        }
    }
}
