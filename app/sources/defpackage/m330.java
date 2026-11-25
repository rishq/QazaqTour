package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.ViewGroup;
import ch.qos.logback.classic.Level;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.measurement.zzgt;
import com.google.android.gms.measurement.internal.zzno;
import com.google.android.gms.tasks.Task;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class m330 implements nz30, j33, oh40, wx50, c660, zc40, pr50, lo50, s5e, g750, wk6 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public m330(byte b) {
        this.b = b;
        switch (b) {
            case 20:
                this.d = y560.zza;
                break;
            default:
                this.c = new tnt((Context) null, 3);
                this.d = new dl30();
                break;
        }
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        ((ku60) obj).d((gu60) this.c, (w270) this.d);
    }

    @Override // defpackage.wx50
    /* JADX INFO: renamed from: b */
    public uy50 mo406b() {
        AtomicInteger atomicInteger = ts40.v;
        uy50 uy50VarMo406b = ((wx50) this.c).mo406b();
        byte[] bArr = (byte[]) this.d;
        return new rs40(new pv50(bArr), bArr.length, uy50VarMo406b);
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        Bundle bundle;
        switch (this.b) {
            case 11:
                fx40 fx40Var = (fx40) this.d;
                fx40Var.i.a(fx40Var.h.b(fx40Var.f, fx40Var.g, false, (String) this.c, (String) obj, fx40Var.a()));
                return;
            case 12:
                qp40.f.execute(new o340((kz40) this.d, (byte) 20));
                ((f2w) this.c).c((cz40) obj);
                return;
            case 13:
            case 14:
            default:
                synchronized (((ir50) this.d)) {
                    try {
                        ir50 ir50Var = (ir50) this.d;
                        ir50Var.d = null;
                        ir50Var.c.addFirst((bo50) this.c);
                        ir50 ir50Var2 = (ir50) this.d;
                        if (ir50Var2.e == 1) {
                            ir50Var2.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 15:
                ((gt40) obj).c1((String) this.c, (jf40) this.d);
                return;
            case 16:
                ((tb50) obj).n = true;
                ((oc50) this.d).e.b((String) this.c);
                return;
            case 17:
                fm40 fm40Var = (fm40) this.d;
                zzbud zzbudVar = (zzbud) this.c;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                try {
                    qa40 qa40Var = xa40.b2;
                    qb40 qb40Var = qb40.d;
                    if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        fm40Var.V2(parcelFileDescriptor);
                        return;
                    }
                    if (((Boolean) qb40Var.c.a(xa40.c2)).booleanValue() && (bundle = zzbudVar.n) != null) {
                        String strZza = fa50.BINDER_CALL_START.zza();
                        g470.A.getClass();
                        bundle.putLong(strZza, System.currentTimeMillis());
                    }
                    fm40Var.B1(parcelFileDescriptor, zzbudVar);
                    return;
                } catch (RemoteException e) {
                    zvz.O("Service can't call client", e);
                    return;
                }
        }
    }

    @Override // defpackage.nz30
    public void d(rd50 rd50Var) {
        xb4 xb4Var = (xb4) this.c;
        pz30 pz30Var = (pz30) this.d;
        SparseArray sparseArray = pz30Var.f;
        if (rd50Var.t() == 0 && (rd50Var.t() & 128) != 0) {
            rd50Var.k(6);
            int iN = rd50Var.n() / 4;
            for (int i = 0; i < iN; i++) {
                rd50Var.f(xb4Var.b, 0, 4);
                xb4Var.I(0);
                int iV = xb4Var.v(16);
                xb4Var.K(3);
                if (iV == 0) {
                    xb4Var.K(13);
                } else {
                    int iV2 = xb4Var.v(13);
                    if (sparseArray.get(iV2) == null) {
                        sparseArray.put(iV2, new oz30(new zez(pz30Var, iV2)));
                    }
                }
            }
            sparseArray.remove(0);
        }
    }

    @Override // defpackage.oh40
    public gi40 f(b140 b140Var) {
        gi40 gi40VarJ = ((gi40) this.c).j();
        gi40VarJ.o((String) this.d, b140Var);
        return gi40VarJ;
    }

    @Override // defpackage.zc40
    public JSONObject g() {
        return ((c750) this.c).s();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(String str, yk6 yk6Var) {
        l330 l330Var;
        Object objA;
        if (yk6Var instanceof l330) {
            l330Var = (l330) yk6Var;
            int i = l330Var.j;
            if ((i & Level.ALL_INT) != 0) {
                l330Var.j = i - Level.ALL_INT;
            } else {
                l330Var = new l330(this, yk6Var);
            }
        } else {
            l330Var = new l330(this, yk6Var);
        }
        Object obj = l330Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l330Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            f4k f4kVar = new f4k((Object) this, (Object) str, continuation, (byte) 26);
            lpn lpnVar = new lpn(2, continuation, (byte) 27);
            l330Var.j = 1;
            objA = yzaVar.a(f4kVar, lpnVar, l330Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((j330) objA) : new lyi(thB);
    }

    @Override // defpackage.zc40
    public void i() {
        g260 g260Var = k650.q;
        c750 c750Var = (c750) this.c;
        Map mapO = c750Var.o();
        if (mapO == null) {
            return;
        }
        int i = g260Var.e;
        int i2 = 0;
        while (i2 < i) {
            Object obj = mapO.get((String) g260Var.get(i2));
            i2++;
            if (obj != null) {
                c750Var.onClick((ViewGroup) this.d);
                return;
            }
        }
    }

    @Override // defpackage.lo50
    public /* bridge */ /* synthetic */ lpi j(ne20 ne20Var, ko50 ko50Var) {
        return t(ne20Var, ko50Var, null);
    }

    @Override // defpackage.lo50
    public /* synthetic */ Object k() {
        return (l050) this.c;
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        Bundle bundle;
        return (task.isSuccessful() && (bundle = (Bundle) task.getResult()) != null && bundle.containsKey("google.messenger")) ? ((ldu) this.c).a((Bundle) this.d).onSuccessTask(og9.d, e0t.B) : task;
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        synchronized (((wgw) this.d).e) {
            ((e840) this.c).b(new RuntimeException("Connection failed."));
        }
    }

    @Override // defpackage.zc40
    public void m(MotionEvent motionEvent) {
        ((c750) this.c).onTouch(null, motionEvent);
    }

    public void n(String str) {
        si30 si30Var = si30.a;
        si30Var.a(new SprigEvent(EventName.REPLAY_EVENTS_UPLOAD_COMPLETED, null));
        si30Var.a(new SprigEvent(EventName.REPLAY_EVENTS_UPLOADED_COMPLETED, null));
        ((eg30) this.c).invoke(new cg30(((yh30) this.d).a));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011e A[Catch: all -> 0x0042, DONT_GENERATE, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x0016, B:8:0x0022, B:14:0x0077, B:16:0x0083, B:19:0x0090, B:21:0x0092, B:23:0x0099, B:25:0x00a1, B:27:0x00a5, B:28:0x00a9, B:29:0x00b3, B:31:0x00b9, B:32:0x00e9, B:34:0x00ef, B:36:0x00f9, B:37:0x00fc, B:38:0x0103, B:39:0x0105, B:41:0x010f, B:44:0x011c, B:46:0x011e, B:48:0x0120, B:49:0x0124, B:11:0x0045, B:13:0x004b), top: B:74:0x0016 }] */
    public Object o() {
        zk60 zk60Var = (zk60) this.c;
        String str = (String) this.d;
        ContentResolver contentResolver = ((Context) zk60Var.c).getContentResolver();
        cf7 cf7Var = ia60.a;
        String str2 = null;
        if (contentResolver == null) {
            cf7Var.getClass();
            k530.f("ContentResolver needed with GservicesDelegateSupplier.init()");
            return null;
        }
        synchronized (cf7Var) {
            try {
                HashMap map = (HashMap) cf7Var.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) cf7Var.c;
                byte b = 1;
                if (map == null) {
                    atomicBoolean.set(false);
                    cf7Var.d = new HashMap(16, 1.0f);
                    cf7Var.i = new Object();
                    contentResolver.registerContentObserver(w960.a, true, new h47(cf7Var, b));
                } else if (atomicBoolean.getAndSet(false)) {
                    ((HashMap) cf7Var.d).clear();
                    ((HashMap) cf7Var.e).clear();
                    ((HashMap) cf7Var.f).clear();
                    ((HashMap) cf7Var.g).clear();
                    ((HashMap) cf7Var.h).clear();
                    cf7Var.i = new Object();
                    cf7Var.b = false;
                }
                Object obj = cf7Var.i;
                if (((HashMap) cf7Var.d).containsKey(str)) {
                    String str3 = (String) ((HashMap) cf7Var.d).get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : (String[]) cf7Var.j) {
                    if (str.startsWith(str4)) {
                        if (!cf7Var.b) {
                            try {
                                HashMap mapE = y060.e(contentResolver, (String[]) cf7Var.j, new s760((byte) 4));
                                if (!mapE.isEmpty()) {
                                    Set setKeySet = mapE.keySet();
                                    setKeySet.removeAll(((HashMap) cf7Var.e).keySet());
                                    setKeySet.removeAll(((HashMap) cf7Var.f).keySet());
                                    setKeySet.removeAll(((HashMap) cf7Var.g).keySet());
                                    setKeySet.removeAll(((HashMap) cf7Var.h).keySet());
                                }
                                if (!mapE.isEmpty()) {
                                    if (((HashMap) cf7Var.d).isEmpty()) {
                                        cf7Var.d = mapE;
                                    } else {
                                        ((HashMap) cf7Var.d).putAll(mapE);
                                    }
                                }
                                cf7Var.b = true;
                            } catch (zzgt unused) {
                            }
                            if (((HashMap) cf7Var.d).containsKey(str)) {
                                String str5 = (String) ((HashMap) cf7Var.d).get(str);
                                str2 = str5 != null ? str5 : null;
                            }
                        }
                        return str2;
                    }
                }
                try {
                    String strD = y060.d(contentResolver, str);
                    if (strD != null && strD.equals(null)) {
                        strD = null;
                    }
                    synchronized (cf7Var) {
                        try {
                            if (obj == cf7Var.i) {
                                ((HashMap) cf7Var.d).put(str, strD);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (strD != null) {
                        return strD;
                    }
                    return null;
                } catch (zzgt unused2) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    @Override // defpackage.s5e
    public void onFailure(Throwable th) {
        int i;
        zzno zznoVar = (zzno) this.c;
        uq60 uq60Var = (uq60) this.d;
        uq60Var.S1();
        byte b = 0;
        uq60Var.k = false;
        ln60 ln60Var = (ln60) uq60Var.c;
        if (!ln60Var.h.e2(null, se40.M0)) {
            uq60Var.v2();
            uq60Var.j().h.a(th, "registerTriggerAsync failed with throwable");
            return;
        }
        if (ln60Var.h.e2(null, se40.K0)) {
            String message = th.getMessage();
            uq60Var.o = false;
            if (message == null) {
                i = 2;
            } else if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                if (message.contains("Background")) {
                    uq60Var.o = true;
                }
                i = 1;
            } else if (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) {
                i = 2;
            } else {
                i = 3;
            }
        } else {
            i = 2;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            uq60Var.j().k.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", qc60.a2(ln60Var.o().b2()), qc60.a2(th.toString()));
            uq60Var.l = 1;
            uq60Var.q2().add(zznoVar);
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            uq60Var.j().h.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", qc60.a2(ln60Var.o().b2()), th);
            SparseArray sparseArrayD2 = uq60Var.K1().d2();
            sparseArrayD2.put(zznoVar.d, Long.valueOf(zznoVar.c));
            uq60Var.K1().Y1(sparseArrayD2);
            uq60Var.l = 1;
            uq60Var.v2();
            return;
        }
        uq60Var.q2().add(zznoVar);
        if (uq60Var.l > 32) {
            uq60Var.l = 1;
            uq60Var.j().k.c("registerTriggerAsync failed. May try later. App ID, throwable", qc60.a2(ln60Var.o().b2()), qc60.a2(th.toString()));
            return;
        }
        uq60Var.j().k.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", qc60.a2(ln60Var.o().b2()), qc60.a2(String.valueOf(uq60Var.l)), qc60.a2(th.toString()));
        int i3 = uq60Var.l;
        is60 is60Var = uq60Var.m;
        if (is60Var == null) {
            is60Var = new is60(uq60Var, ln60Var, b);
            uq60Var.m = is60Var;
        }
        is60Var.b(i3 * 1000);
        uq60Var.l <<= 1;
    }

    @Override // defpackage.s5e
    public void onSuccess(Object obj) {
        zzno zznoVar = (zzno) this.c;
        String str = zznoVar.b;
        uq60 uq60Var = (uq60) this.d;
        uq60Var.S1();
        if (!((ln60) uq60Var.c).h.e2(null, se40.M0)) {
            uq60Var.k = false;
            uq60Var.v2();
            uq60Var.j().o.a(str, "registerTriggerAsync ran. uri");
            return;
        }
        SparseArray sparseArrayD2 = uq60Var.K1().d2();
        sparseArrayD2.put(zznoVar.d, Long.valueOf(zznoVar.c));
        uq60Var.K1().Y1(sparseArrayD2);
        uq60Var.k = false;
        uq60Var.l = 1;
        uq60Var.j().o.a(str, "Successfully registered trigger URI");
        uq60Var.v2();
    }

    public cs30 p(Object... objArr) {
        Constructor constructorB;
        synchronized (((AtomicBoolean) this.d)) {
            if (!((AtomicBoolean) this.d).get()) {
                try {
                    constructorB = ((zr30) this.c).b();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.d).set(true);
                    constructorB = null;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorB = null;
        }
        if (constructorB == null) {
            return null;
        }
        try {
            return (cs30) constructorB.newInstance(objArr);
        } catch (Exception e2) {
            i1f.n("Unexpected error creating extractor", e2);
            return null;
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 11:
                fx40 fx40Var = (fx40) this.d;
                fx40Var.i.a(fx40Var.h.b(fx40Var.f, fx40Var.g, false, (String) this.c, null, fx40Var.a()));
                return;
            case 12:
                qp40.f.execute(new o340((kz40) this.d, (byte) 20));
                ((f2w) this.c).s(th);
                return;
            case 13:
            case 14:
            default:
                synchronized (((ir50) this.d)) {
                    ((ir50) this.d).d = null;
                    break;
                }
                return;
            case 15:
            case 16:
                return;
            case 17:
                try {
                    fm40 fm40Var = (fm40) this.d;
                    Parcelable.Creator<zzbb> creator = zzbb.CREATOR;
                    zze zzeVarA = qq50.a(th);
                    fm40Var.A2(new zzbb(nz50.c(th.getMessage()) ? zzeVarA.c : th.getMessage(), zzeVarA.b));
                    return;
                } catch (RemoteException e) {
                    zvz.O("Service can't call client", e);
                    return;
                }
        }
    }

    public lpi t(ne20 ne20Var, ko50 ko50Var, l050 l050Var) {
        cv40 cv40VarI = ko50Var.i((jo50) ne20Var.d);
        no50 no50Var = new no50();
        switch (cv40VarI.a) {
            case 0:
                cv40VarI.c = no50Var;
                break;
            default:
                cv40VarI.c = no50Var;
                break;
        }
        l050 l050Var2 = (l050) cv40VarI.c();
        this.c = l050Var2;
        nz40 nz40VarG = l050Var2.g();
        br50 br50Var = new br50();
        a660 a660VarR = a660.r(nz40VarG.b());
        df40 df40Var = new df40(br50Var, nz40VarG, (byte) 11);
        y560 y560Var = (y560) this.d;
        return ha50.g(ha50.h(a660VarR, df40Var, y560Var), new dx30((Object) br50Var, (byte) 8), y560Var);
    }

    public Set u(i050 i050Var) {
        return Collections.singleton(new i450(i050Var, qp40.g));
    }

    public Set v(i050 i050Var) {
        return Collections.singleton(new i450(i050Var, qp40.g));
    }

    private final void q(Throwable th) {
    }

    private final void r(Throwable th) {
    }

    @Override // defpackage.zc40
    public JSONObject b() {
        return ((c750) this.c).u();
    }

    @Override // defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
        ih50 ih50Var = (ih50) this.c;
        db40 db40Var = (db40) this.d;
        eb40 eb40Var = (eb40) ih50Var.d;
        Parcel parcelL0 = eb40Var.l0();
        m540.e(parcelL0, db40Var);
        eb40Var.E1(1, parcelL0);
    }

    public /* synthetic */ m330(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ m330(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }

    public m330(pz30 pz30Var) {
        this.b = (byte) 6;
        this.d = pz30Var;
        byte b = 4;
        this.c = new xb4(new byte[4], (int) b, b);
    }

    public m330(zr30 zr30Var) {
        this.b = (byte) 4;
        this.c = zr30Var;
        this.d = new AtomicBoolean(false);
    }

    public m330(s0f s0fVar, s39 s39Var) {
        this.b = (byte) 18;
        this.d = s39Var;
        s0fVar.y(new o350(this));
        this.c = new HashSet();
    }

    public /* synthetic */ m330(byte b, boolean z) {
        this.b = b;
    }

    @Override // defpackage.nz30
    public void e(uh50 uh50Var, es30 es30Var, a010 a010Var) {
    }
}
