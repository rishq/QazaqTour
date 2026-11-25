package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.core.CoreConstants;
import com.facebook.AccessToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.login.LoginClient;
import com.facebook.login.c;
import io.ktor.util.date.GMTDateParser;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q7c {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Serializable f;
    public final AbstractCollection g;
    public final Object h;
    public final Object i;

    public q7c(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, h3y h3yVar, wpi wpiVar, boolean z) {
        this.c = thread;
        this.f = copyOnWriteArraySet;
        this.e = wpiVar;
        this.i = new Object();
        this.g = new ArrayDeque();
        this.h = new ArrayDeque();
        if (looper == null || h3yVar == null || wpiVar == null) {
            this.d = null;
        } else {
            this.d = h3yVar.a(looper, new upi(this, (byte) 0));
        }
        this.b = z;
    }

    public void a(Object obj) {
        obj.getClass();
        synchronized (this.i) {
            try {
                if (this.a) {
                    return;
                }
                ((CopyOnWriteArraySet) this.f).add(new xpi(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        n3y n3yVar = (n3y) this.d;
        ArrayDeque arrayDeque = (ArrayDeque) this.g;
        if (this.b) {
            ln1.F(Thread.currentThread() == ((Thread) this.c));
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) this.h;
        if (arrayDeque2.isEmpty()) {
            return;
        }
        if (((wpi) this.e) != null) {
            n3yVar.getClass();
            Handler handler = n3yVar.a;
            if (!handler.hasMessages(1)) {
                m3y m3yVarA = n3yVar.a(1);
                Message message = m3yVarA.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                m3yVarA.a();
            }
        }
        boolean zIsEmpty = arrayDeque.isEmpty();
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        if (zIsEmpty) {
            while (!arrayDeque.isEmpty()) {
                ((Runnable) arrayDeque.peekFirst()).run();
                arrayDeque.removeFirst();
            }
        }
    }

    public void c() {
        String strI;
        pw5 pw5Var = zhj.e;
        final zhj zhjVarM = pw5Var.m();
        sw3 sw3Var = (sw3) this.h;
        final z340 z340Var = (z340) this.i;
        sw3Var.a.put(Integer.valueOf(rw3.Login.toRequestCode()), new qw3() { // from class: whj
            @Override // defpackage.qw3
            public final void a(Intent intent, int i) {
                zhjVarM.b(i, intent, z340Var);
            }
        });
        final zhj zhjVarM2 = pw5Var.m();
        Fragment fragment = (Fragment) this.c;
        sw3 sw3Var2 = (sw3) this.h;
        LinkedHashSet<String> linkedHashSet = (LinkedHashSet) this.g;
        q activity = fragment.getActivity();
        if (activity == null) {
            lr6.k(Intrinsics.j(fragment, "Cannot obtain activity context on the fragment "));
            return;
        }
        for (String str : linkedHashSet) {
            pw5 pw5Var2 = zhj.e;
            if (pw5.p(str)) {
                lr6.k(d6e.B("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                return;
            }
        }
        String strF = rr4.f();
        IntRange intRange = new IntRange(43, 128, 1);
        bxr bxrVar = cxr.b;
        bxrVar.getClass();
        try {
            int iE0 = gfj.e0(bxrVar, intRange);
            ArrayList arrayListT0 = CollectionsKt.t0(CollectionsKt.t0(CollectionsKt.t0(CollectionsKt.t0(CollectionsKt.s0(CollectionsKt.q0(new oi4('a', GMTDateParser.ZONE), new oi4('A', 'Z')), new oi4('0', '9')), Character.valueOf(CoreConstants.DASH_CHAR)), Character.valueOf(CoreConstants.DOT)), '_'), '~');
            ArrayList arrayList = new ArrayList(iE0);
            boolean z = false;
            for (int i = 0; i < iE0; i++) {
                Character ch2 = (Character) CollectionsKt.u0(arrayListT0, cxr.b);
                ch2.getClass();
                arrayList.add(ch2);
            }
            String strB0 = CollectionsKt.b0(arrayList, "", null, null, null, 62);
            if (!(strF.length() == 0 ? false : !(StringsKt.Q(strF, ' ', 0, 6) >= 0)) || !chj.N(strB0)) {
                k530.l("Failed requirement.");
                return;
            }
            HashSet hashSet = new HashSet(linkedHashSet);
            hashSet.add("openid");
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            setUnmodifiableSet.getClass();
            cs4 cs4Var = cs4.S256;
            try {
                strI = chj.I(strB0, cs4Var);
            } catch (FacebookException unused) {
                cs4Var = cs4.PLAIN;
                strI = strB0;
            }
            cs4 cs4Var2 = cs4Var;
            rhj rhjVar = zhjVarM2.a;
            LoginClient.Request request = new LoginClient.Request(rhjVar, CollectionsKt.Q0(setUnmodifiableSet), zhjVarM2.b, y8c.b(), rr4.f(), zhjVarM2.d, strF, strB0, strI, cs4Var2);
            Date date = AccessToken.m;
            request.g = hzg.A();
            request.k = null;
            request.l = false;
            request.n = false;
            request.o = false;
            final ijc ijcVar = new ijc(activity, sw3Var2);
            vhj vhjVarH = e0t.l.H(activity);
            String str2 = request.n ? "foa_mobile_login_start" : "fb_mobile_login_start";
            if (!qp6.a.contains(vhjVarH)) {
                try {
                    ScheduledExecutorService scheduledExecutorService = vhj.d;
                    Bundle bundleD = uhj.D(request.f);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("login_behavior", rhjVar.toString());
                        Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
                        jSONObject.put("request_code", rw3.Login.toRequestCode());
                        jSONObject.put("permissions", TextUtils.join(",", request.c));
                        jSONObject.put("default_audience", request.d.toString());
                        jSONObject.put("isReauthorize", request.g);
                        String str3 = vhjVarH.c;
                        if (str3 != null) {
                            jSONObject.put("facebookVersion", str3);
                        }
                        eij eijVar = request.m;
                        if (eijVar != null) {
                            jSONObject.put("target_app", eijVar.toString());
                        }
                        bundleD.putString("6_extras", jSONObject.toString());
                    } catch (JSONException unused2) {
                    }
                    vhjVarH.b.C(bundleD, str2);
                } catch (Throwable th) {
                    qp6.a(vhjVarH, th);
                }
            }
            chg chgVar = sw3.b;
            rw3 rw3Var = rw3.Login;
            int requestCode = rw3Var.toRequestCode();
            qw3 qw3Var = new qw3() { // from class: xhj
                @Override // defpackage.qw3
                public final void a(Intent intent, int i2) {
                    zhjVarM2.b(i2, intent, null);
                }
            };
            synchronized (chgVar) {
                HashMap map = sw3.c;
                if (!map.containsKey(Integer.valueOf(requestCode))) {
                    map.put(Integer.valueOf(requestCode), qw3Var);
                }
            }
            Intent intent = new Intent();
            intent.setClass(y8c.a(), FacebookActivity.class);
            intent.setAction(request.b.toString());
            Bundle bundle = new Bundle();
            bundle.putParcelable("request", request);
            intent.putExtra("com.facebook.LoginFragment:Request", bundle);
            if (y8c.a().getPackageManager().resolveActivity(intent, 0) != null) {
                try {
                    Parcelable.Creator<LoginClient> creator2 = LoginClient.CREATOR;
                    rw3Var.toRequestCode();
                    final j3h j3hVar = new j3h((byte) 3, z);
                    ek ekVarC = ((q) ijcVar.b).getActivityResultRegistry().c("facebook-login", new wj((byte) 8), new uj() { // from class: yhj
                        @Override // defpackage.uj
                        public final void a(Object obj) {
                            qw3 qw3Var2;
                            ijc ijcVar2 = ijcVar;
                            j3h j3hVar2 = j3hVar;
                            Pair pair = (Pair) obj;
                            sw3 sw3Var3 = (sw3) ijcVar2.c;
                            int requestCode2 = rw3.Login.toRequestCode();
                            Object obj2 = pair.first;
                            obj2.getClass();
                            int iIntValue = ((Number) obj2).intValue();
                            Intent intent2 = (Intent) pair.second;
                            qw3 qw3Var3 = (qw3) sw3Var3.a.get(Integer.valueOf(requestCode2));
                            if (qw3Var3 == null) {
                                synchronized (sw3.b) {
                                    qw3Var2 = (qw3) sw3.c.get(Integer.valueOf(requestCode2));
                                }
                                if (qw3Var2 != null) {
                                    qw3Var2.a(intent2, iIntValue);
                                }
                            } else {
                                qw3Var3.a(intent2, iIntValue);
                            }
                            yj yjVar = (yj) j3hVar2.c;
                            if (yjVar != null) {
                                yjVar.b();
                            }
                            j3hVar2.c = null;
                        }
                    });
                    j3hVar.c = ekVarC;
                    ekVarC.a(intent, null);
                    return;
                } catch (ActivityNotFoundException unused3) {
                }
            }
            FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            zhj.a((q) ijcVar.b, c.ERROR, null, facebookException, false, request);
            throw facebookException;
        } catch (IllegalArgumentException e) {
            wg3.r(e.getMessage());
        }
    }

    public void d(int i, vpi vpiVar) {
        if (this.b) {
            ln1.F(Thread.currentThread() == ((Thread) this.c));
        }
        ((ArrayDeque) this.h).add(new gy3(new CopyOnWriteArraySet((CopyOnWriteArraySet) this.f), i, vpiVar, (byte) 4));
    }

    public void e() {
        if (this.b) {
            ln1.F(Thread.currentThread() == ((Thread) this.c));
        }
        synchronized (this.i) {
            this.a = true;
        }
        for (xpi xpiVar : (CopyOnWriteArraySet) this.f) {
            wpi wpiVar = (wpi) this.e;
            xpiVar.d = true;
            if (wpiVar != null && xpiVar.c) {
                xpiVar.c = false;
                wpiVar.e(xpiVar.a, xpiVar.b.b());
            }
        }
        ((CopyOnWriteArraySet) this.f).clear();
    }

    public void f(int i, vpi vpiVar) {
        d(i, vpiVar);
        b();
    }

    public void g(Object obj) {
        synchronized (this.i) {
            try {
                if (this.a) {
                    return;
                }
                ((CopyOnWriteArraySet) this.f).add(new h850(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        ch50 ch50Var = (ch50) this.d;
        ArrayDeque arrayDeque = (ArrayDeque) this.g;
        k();
        ArrayDeque arrayDeque2 = (ArrayDeque) this.h;
        if (arrayDeque2.isEmpty()) {
            return;
        }
        Handler handler = ch50Var.a;
        Handler handler2 = ch50Var.a;
        if (!handler.hasMessages(1)) {
            vf50 vf50VarE = ch50.e();
            Message messageObtainMessage = handler2.obtainMessage(1);
            vf50VarE.a = messageObtainMessage;
            messageObtainMessage.getClass();
            handler2.sendMessageAtFrontOfQueue(messageObtainMessage);
            vf50VarE.a = null;
            ch50.d(vf50VarE);
        }
        boolean zIsEmpty = arrayDeque.isEmpty();
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        if (zIsEmpty) {
            while (!arrayDeque.isEmpty()) {
                ((Runnable) arrayDeque.peekFirst()).run();
                arrayDeque.removeFirst();
            }
        }
    }

    public void i(int i, g750 g750Var) {
        k();
        ((ArrayDeque) this.h).add(new hm1((Object) new CopyOnWriteArraySet((CopyOnWriteArraySet) this.f), i, (Object) g750Var, (byte) 9, false));
    }

    public void j() {
        k();
        synchronized (this.i) {
            this.a = true;
        }
        for (h850 h850Var : (CopyOnWriteArraySet) this.f) {
            s750 s750Var = (s750) this.e;
            h850Var.d = true;
            if (h850Var.c) {
                h850Var.c = false;
                s750Var.h(h850Var.a, h850Var.b.d());
            }
        }
        ((CopyOnWriteArraySet) this.f).clear();
    }

    public void k() {
        if (this.b) {
            i150.f(Thread.currentThread() == ((ch50) this.d).a.getLooper().getThread());
        }
    }

    public q7c(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, we50 we50Var, s750 s750Var, boolean z) {
        this.c = we50Var;
        this.f = copyOnWriteArraySet;
        this.e = s750Var;
        this.i = new Object();
        this.g = new ArrayDeque();
        this.h = new ArrayDeque();
        this.d = we50Var.a(looper, new tze(this, (byte) 2));
        this.b = z;
    }

    public q7c(Fragment fragment, t8c t8cVar, Set set, Set set2, Boolean bool) {
        set.getClass();
        set2.getClass();
        this.c = fragment;
        this.d = t8cVar;
        this.e = set2;
        this.f = bool;
        this.g = nuv.h(set2, set);
        this.h = new sw3();
        this.i = new z340((Object) this, (byte) 23);
    }

    public q7c(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public q7c(Looper looper, we50 we50Var, s750 s750Var) {
        this(new CopyOnWriteArraySet(), looper, we50Var, s750Var, true);
    }
}
