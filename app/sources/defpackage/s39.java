package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.animation.Animation;
import androidx.work.impl.WorkDatabase_Impl;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.reactivex.exceptions.CompositeException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class s39 implements zf1, kg1, oe5, zv3, bn4, wdx, mzn, hfw, iys {
    public static final Object e = new Object();
    public static j830 f;
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public s39(byte b) {
        this.b = b;
        switch (b) {
            case 11:
                this.c = new LinkedHashSet();
                this.d = new LinkedHashMap();
                break;
            case 14:
                this.c = new dmj();
                this.d = null;
                break;
            case 16:
                this.c = new AtomicInteger();
                this.d = new AtomicInteger();
                break;
            case 22:
                this.c = new Object();
                this.d = new LinkedHashMap();
                break;
            default:
                m4w m4wVarC = cn1.c(1, 0, null, 6);
                this.c = m4wVarC;
                this.d = oo3.r(m4wVarC);
                break;
        }
    }

    public static Task x(Context context, Intent intent, boolean z) {
        j830 j830Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (e) {
            try {
                j830Var = f;
                if (j830Var == null) {
                    j830Var = new j830(context);
                    f = j830Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return j830Var.b(intent).continueWith(new lz1((byte) 1), new rbc((byte) 0));
        }
        if (opv.d().g(context)) {
            zvz.J(context, j830Var, intent);
        } else {
            j830Var.b(intent);
        }
        return Tasks.d(-1);
    }

    public static String z(String str) {
        return (str == null || str.length() == 0) ? str : str.replace(ServerSentEventKt.SPACE, "_");
    }

    public od10 A(z6h z6hVar) {
        od10 od10VarU;
        vcw vcwVarB = z6hVar.b();
        return (vcwVarB == null || (od10VarU = z7j.U(vcwVarB)) == null) ? (jua) ((v2y) this.c).getValue() : od10VarU;
    }

    public ArrayList B(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.c;
        ivt ivtVarA = ivt.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
            }
            return arrayList;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public vmh C(t310 t310Var, z6h z6hVar) {
        t310Var.getClass();
        z6hVar.getClass();
        return (vmh) ((ybj) this.d).invoke(new b410(t310Var, z6hVar));
    }

    public Object D(dmj dmjVar) {
        return (vbw) this.d;
    }

    public Object E(float f2, float f3, Object obj, Object obj2, float f4, float f5, float f6) {
        dmj dmjVar = (dmj) this.c;
        dmjVar.a = f2;
        dmjVar.b = f3;
        dmjVar.c = obj;
        dmjVar.d = obj2;
        dmjVar.e = f4;
        dmjVar.f = f5;
        dmjVar.g = f6;
        return D(dmjVar);
    }

    public ArrayList F(List list, List list2, dkl dklVar) {
        List list3 = list;
        if (list3.isEmpty()) {
            if (list2 == null) {
                list2 = y9a.b;
            }
            list3 = list2;
        }
        List<clr> list4 = list3;
        ArrayList arrayList = new ArrayList(jz4.q(10, list4));
        for (clr clrVar : list4) {
            clrVar.getClass();
            dklVar.getClass();
            arrayList.add(((fzq) this.d).g(clrVar, dklVar));
        }
        return arrayList;
    }

    public void H(int i, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            yy0 yy0Var = "clx".equals(bundle2.getString("_o")) ? (rt60) this.c : (s0f) this.d;
            if (yy0Var == null) {
                return;
            }
            yy0Var.d(bundle2, string);
        }
    }

    public Task J(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.c;
        lz1 lz1Var = (lz1) this.d;
        byte b = 1;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.b(lz1Var, new qq5(context, intent, b)).continueWithTask(lz1Var, new qbc(context, intent, z2)) : x(context, intent, z2);
    }

    public o4x K(r830 r830Var) {
        o4x o4xVar;
        synchronized (this.c) {
            o4xVar = (o4x) ((LinkedHashMap) this.d).remove(r830Var);
        }
        return o4xVar;
    }

    public List L(String str) {
        List listM0;
        str.getClass();
        synchronized (this.c) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.f(((r830) entry.getKey()).a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.d).remove((r830) it.next());
                }
                listM0 = CollectionsKt.M0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM0;
    }

    public void M(String str, String str2) {
        str.getClass();
        str2.getClass();
        N(iag.SET, str, str2);
    }

    public synchronized void N(iag iagVar, String str, Object obj) {
        if (str.length() == 0) {
            w66 w66Var = w66.b;
            nat.N().warn("Attempting to perform operation " + iagVar.getOperationType() + " with a null or empty string property, ignoring");
            return;
        }
        if (obj == null) {
            w66 w66Var2 = w66.b;
            nat.N().warn("Attempting to perform operation " + iagVar.getOperationType() + " with null value for property " + str + ", ignoring");
            return;
        }
        if (((LinkedHashMap) this.d).containsKey(iag.CLEAR_ALL.getOperationType())) {
            w66 w66Var3 = w66.b;
            nat.N().warn("This Identify already contains a $clearAll operation, ignoring operation %s");
            return;
        }
        if (!((LinkedHashSet) this.c).contains(str)) {
            if (!((LinkedHashMap) this.d).containsKey(iagVar.getOperationType())) {
                ((LinkedHashMap) this.d).put(iagVar.getOperationType(), new LinkedHashMap());
            }
            Object obj2 = ((LinkedHashMap) this.d).get(iagVar.getOperationType());
            obj2.getClass();
            p310.c(obj2).put(str, obj);
            ((LinkedHashSet) this.c).add(str);
            return;
        }
        w66 w66Var4 = w66.b;
        nat.N().warn("Already used property " + str + " in previous operation, ignoring operation " + iagVar.getOperationType());
    }

    public void O(o4x o4xVar, c9j c9jVar) {
        ((iey) this.d).a(new p4x((wbr) this.c, o4xVar, c9jVar));
    }

    public void P(o4x o4xVar, int i) {
        o4xVar.getClass();
        ((iey) this.d).a(new bax((wbr) this.c, o4xVar, false, i));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a2  */
    public ptv Q(m410 m410Var, List list, z6h z6hVar) {
        od10 od10VarX;
        i410 i410Var = m410Var.a;
        ptv ptvVar = new ptv();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            vmh vmhVar = (vmh) it.next();
            do4 do4VarC = vmhVar.c0().C();
            if (do4VarC instanceof x9l) {
                Set setE = z6hVar.e();
                od10 od10VarG0 = vmhVar.g0();
                if (od10VarG0 instanceof zad) {
                    zad zadVar = (zad) od10VarG0;
                    vcw vcwVarX = zadVar.c;
                    if (!vcwVarX.c0().getParameters().isEmpty() && vcwVarX.c0().C() != null) {
                        List parameters = vcwVarX.c0().getParameters();
                        parameters.getClass();
                        List<t310> list2 = parameters;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                        for (t310 t310Var : list2) {
                            c410 r2xVar = (c410) CollectionsKt.W(t310Var.getIndex(), vmhVar.R());
                            boolean z = setE != null && setE.contains(t310Var);
                            if (r2xVar == null || z) {
                                r2xVar = new r2x(t310Var);
                            } else {
                                vmh vmhVarB = r2xVar.b();
                                vmhVarB.getClass();
                                if (i410Var.d(vmhVarB) == null) {
                                    r2xVar = new r2x(t310Var);
                                }
                            }
                            arrayList.add(r2xVar);
                        }
                        vcwVarX = f6j.X(vcwVarX, arrayList, null, 2);
                    }
                    vcw vcwVarX2 = zadVar.d;
                    if (!vcwVarX2.c0().getParameters().isEmpty() && vcwVarX2.c0().C() != null) {
                        List parameters2 = vcwVarX2.c0().getParameters();
                        parameters2.getClass();
                        List<t310> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                        for (t310 t310Var2 : list3) {
                            c410 r2xVar2 = (c410) CollectionsKt.W(t310Var2.getIndex(), vmhVar.R());
                            boolean z2 = setE != null && setE.contains(t310Var2);
                            if (r2xVar2 == null || z2) {
                                r2xVar2 = new r2x(t310Var2);
                            } else {
                                vmh vmhVarB2 = r2xVar2.b();
                                vmhVarB2.getClass();
                                if (i410Var.d(vmhVarB2) == null) {
                                    r2xVar2 = new r2x(t310Var2);
                                }
                            }
                            arrayList2.add(r2xVar2);
                        }
                        vcwVarX2 = f6j.X(vcwVarX2, arrayList2, null, 2);
                    }
                    od10VarX = isg.A(vcwVarX, vcwVarX2);
                } else {
                    if (!(od10VarG0 instanceof vcw)) {
                        k530.a();
                        return null;
                    }
                    vcw vcwVar = (vcw) od10VarG0;
                    if (vcwVar.c0().getParameters().isEmpty() || vcwVar.c0().C() == null) {
                        od10VarX = vcwVar;
                    } else {
                        List parameters3 = vcwVar.c0().getParameters();
                        parameters3.getClass();
                        List<t310> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                        for (t310 t310Var3 : list4) {
                            c410 r2xVar3 = (c410) CollectionsKt.W(t310Var3.getIndex(), vmhVar.R());
                            boolean z3 = setE != null && setE.contains(t310Var3);
                            if (r2xVar3 == null || z3) {
                                r2xVar3 = new r2x(t310Var3);
                            } else {
                                vmh vmhVarB3 = r2xVar3.b();
                                vmhVarB3.getClass();
                                if (i410Var.d(vmhVarB3) == null) {
                                    r2xVar3 = new r2x(t310Var3);
                                }
                            }
                            arrayList3.add(r2xVar3);
                        }
                        od10VarX = f6j.X(vcwVar, arrayList3, null, 2);
                    }
                }
                ptvVar.add(m410Var.f(c8j.T(od10VarX, od10VarG0), sc20.OUT_VARIANCE));
            } else if (do4VarC instanceof t310) {
                Set setE2 = z6hVar.e();
                if (setE2 == null || !setE2.contains(do4VarC)) {
                    List upperBounds = ((t310) do4VarC).getUpperBounds();
                    upperBounds.getClass();
                    ptvVar.addAll(Q(m410Var, upperBounds, z6hVar));
                } else {
                    ptvVar.add(A(z6hVar));
                }
            }
        }
        return luv.a(ptvVar);
    }

    public o4x R(r830 r830Var) {
        o4x o4xVar;
        synchronized (this.c) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
                Object o4xVar2 = linkedHashMap.get(r830Var);
                if (o4xVar2 == null) {
                    o4xVar2 = new o4x(r830Var);
                    linkedHashMap.put(r830Var, o4xVar2);
                }
                o4xVar = (o4x) o4xVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o4xVar;
    }

    public void S(fwx fwxVar) {
        ln1.f0((to6) this.d, null, null, new wi1(fwxVar, this, null, (byte) 4), 3);
    }

    public s39 T(int i, String str) {
        HashMap map = (HashMap) this.d;
        if (map == null) {
            map = new HashMap();
        }
        map.put(z(str), String.valueOf(i));
        return new s39((String) this.c, map);
    }

    public s39 U(long j, String str) {
        HashMap map = (HashMap) this.d;
        if (map == null) {
            map = new HashMap();
        }
        map.put(z(str), String.valueOf(j));
        return new s39((String) this.c, map);
    }

    public s39 V(String str, String str2) {
        HashMap map = (HashMap) this.d;
        if (map == null) {
            map = new HashMap();
        }
        map.put(z(str), str2);
        return new s39((String) this.c, map);
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        switch (this.b) {
            case 4:
                ((oe5) this.c).a();
                break;
            case 19:
                ((acr) this.c).close(null);
                break;
        }
    }

    @Override // defpackage.wdx
    public void b(int i) {
        int i2;
        e2s e2sVar = (e2s) this.d;
        if (i >= 40) {
            e2sVar.h(-1);
            return;
        }
        if (10 > i || i >= 20) {
            return;
        }
        synchronized (e2sVar.c) {
            i2 = e2sVar.d;
        }
        e2sVar.h(i2 / 2);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        switch (this.b) {
            case 4:
                ((oe5) this.c).c(cj9Var);
                break;
            case 19:
                AtomicReference atomicReference = (AtomicReference) this.d;
                while (!atomicReference.compareAndSet(null, cj9Var)) {
                    if (atomicReference.get() != null) {
                        cj9Var.dispose();
                        break;
                    }
                }
                break;
            case 20:
                break;
            default:
                jj9.replace((yd5) this.c, cj9Var);
                break;
        }
    }

    @Override // defpackage.kg1
    public List d(b1 b1Var, slr slrVar) {
        b1Var.getClass();
        List list = slrVar.f;
        list.getClass();
        return F(list, (List) slrVar.k(((to3) this.c).h), (dkl) b1Var.c);
    }

    @Override // defpackage.wdx
    public fyk e(MemoryCache$Key memoryCache$Key) {
        d2s d2sVar = (d2s) ((e2s) this.d).c(memoryCache$Key);
        if (d2sVar != null) {
            return new fyk(d2sVar.a, d2sVar.b);
        }
        return null;
    }

    @Override // defpackage.kg1
    public ArrayList f(pmr pmrVar, dkl dklVar) {
        pmrVar.getClass();
        dklVar.getClass();
        List list = pmrVar.s;
        list.getClass();
        return F(list, (List) pmrVar.k(((to3) this.c).k), dklVar);
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        try {
            al6.X0((acr) this.c, obj);
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.wdx
    public void h(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int i;
        int iT = eo1.t(bitmap);
        e2s e2sVar = (e2s) this.d;
        synchronized (e2sVar.c) {
            i = e2sVar.a;
        }
        e2s e2sVar2 = (e2s) this.d;
        if (iT <= i) {
            e2sVar2.d(memoryCache$Key, new d2s(bitmap, map, iT));
        } else {
            e2sVar2.e(memoryCache$Key);
            ((uv20) this.c).c(memoryCache$Key, bitmap, map, iT);
        }
    }

    @Override // defpackage.kg1
    public ArrayList i(umr umrVar, dkl dklVar) {
        umrVar.getClass();
        dklVar.getClass();
        List list = umrVar.l;
        list.getClass();
        return F(list, (List) umrVar.k(((to3) this.c).l), dklVar);
    }

    @Override // defpackage.zv3
    public Type j() {
        return (Type) this.c;
    }

    @Override // defpackage.kg1
    public List k(b1 b1Var, emr emrVar) {
        List list = emrVar.z;
        list.getClass();
        return F(list, null, (dkl) b1Var.c);
    }

    @Override // defpackage.kg1
    public List l(b1 b1Var, emr emrVar) {
        List list = emrVar.A;
        list.getClass();
        return F(list, null, (dkl) b1Var.c);
    }

    @Override // defpackage.kg1
    public List m(enr enrVar) {
        enrVar.getClass();
        flr flrVar = enrVar.f;
        List list = flrVar.A;
        list.getClass();
        return F(list, (List) flrVar.k(((to3) this.c).c), (dkl) enrVar.c);
    }

    @Override // defpackage.iys
    public /* synthetic */ void n(mh1 mh1Var, hey heyVar) {
        ((zg50) mh1Var).f((rc2) this.c, (LocationRequest) this.d, heyVar);
    }

    @Override // defpackage.kg1
    public List o(b1 b1Var, s4 s4Var, cf1 cf1Var) {
        dkl dklVar = (dkl) b1Var.c;
        to3 to3Var = (to3) this.c;
        cf1Var.getClass();
        if (s4Var instanceof jlr) {
            jlr jlrVar = (jlr) s4Var;
            List list = jlrVar.i;
            list.getClass();
            return F(list, (List) jlrVar.k(to3Var.b), dklVar);
        }
        if (s4Var instanceof xlr) {
            xlr xlrVar = (xlr) s4Var;
            List list2 = xlrVar.v;
            list2.getClass();
            return F(list2, (List) xlrVar.k(to3Var.d), dklVar);
        }
        if (!(s4Var instanceof emr)) {
            lr6.i(s4Var, "Unknown message: ");
            return null;
        }
        int i = y0.a[cf1Var.ordinal()];
        if (i == 1) {
            emr emrVar = (emr) s4Var;
            List list3 = emrVar.v;
            list3.getClass();
            return F(list3, (List) emrVar.k(to3Var.e), dklVar);
        }
        if (i == 2) {
            emr emrVar2 = (emr) s4Var;
            List list4 = emrVar2.w;
            list4.getClass();
            return F(list4, (List) emrVar2.k(to3Var.f), dklVar);
        }
        if (i != 3) {
            k530.f("Unsupported callable kind with property proto");
            return null;
        }
        emr emrVar3 = (emr) s4Var;
        List list5 = emrVar3.x;
        list5.getClass();
        return F(list5, (List) emrVar3.k(to3Var.g), dklVar);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        switch (this.b) {
            case 4:
                oe5 oe5Var = (oe5) this.c;
                try {
                    if (!((nyq) ((zd5) this.d).d).test(th)) {
                        oe5Var.onError(th);
                    } else {
                        oe5Var.a();
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    oe5Var.onError(new CompositeException(th, th2));
                    return;
                }
                break;
            case 19:
                ((acr) this.c).close(th);
                break;
            case 20:
                y.b((String) this.c, (String) this.d, th);
                break;
            default:
                ((hfw) this.d).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        ((hfw) this.d).onSuccess(obj);
    }

    @Override // defpackage.kg1
    public List p(b1 b1Var, s4 s4Var, cf1 cf1Var) {
        dkl dklVar = (dkl) b1Var.c;
        cf1Var.getClass();
        if (s4Var instanceof xlr) {
            List list = ((xlr) s4Var).w;
            list.getClass();
            return F(list, null, dklVar);
        }
        if (!(s4Var instanceof emr)) {
            lr6.i(s4Var, "Unknown message: ");
            return null;
        }
        int i = y0.a[cf1Var.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            lr6.i(cf1Var, "Unsupported callable kind with property proto for receiver annotations: ");
            return null;
        }
        List list2 = ((emr) s4Var).y;
        list2.getClass();
        return F(list2, null, dklVar);
    }

    @Override // defpackage.zv3
    public Object q(s2o s2oVar) {
        Executor executor = (Executor) this.d;
        return executor == null ? s2oVar : new tl8(executor, s2oVar);
    }

    @Override // defpackage.zf1
    public Object r(b1 b1Var, emr emrVar, vmh vmhVar) {
        vmhVar.getClass();
        return null;
    }

    @Override // defpackage.zf1
    public Object s(b1 b1Var, emr emrVar, vmh vmhVar) {
        vmhVar.getClass();
        zkr zkrVar = (zkr) z7j.K(emrVar, ((to3) this.c).i);
        if (zkrVar == null) {
            return null;
        }
        return ((fzq) this.d).P(vmhVar, zkrVar, (dkl) b1Var.c);
    }

    @Override // defpackage.bn4
    public an4 t(jn4 jn4Var) {
        jn4Var.getClass();
        lns lnsVar = (lns) this.c;
        r79 r79Var = (r79) this.d;
        r79Var.c().c.getClass();
        jos josVarA = dl5.A(lnsVar, jn4Var, b3l.g);
        if (josVarA == null) {
            return null;
        }
        zms.a(josVarA.a).equals(jn4Var);
        return r79Var.g(josVarA);
    }

    @Override // defpackage.kg1
    public List u(b1 b1Var, s4 s4Var, cf1 cf1Var, int i, xmr xmrVar) {
        cf1Var.getClass();
        xmrVar.getClass();
        List list = xmrVar.k;
        list.getClass();
        return F(list, (List) xmrVar.k(((to3) this.c).j), (dkl) b1Var.c);
    }

    @Override // defpackage.kg1
    public List v(b1 b1Var, s4 s4Var, cf1 cf1Var, int i, xmr xmrVar) {
        cf1Var.getClass();
        List listU = xmrVar != null ? u(b1Var, s4Var, cf1Var, i, xmrVar) : null;
        return listU == null ? y9a.b : listU;
    }

    public vly w(List list) throws IOException {
        ky9 ky9Var = null;
        try {
            int size = list.size();
            int i = 0;
            ky9 ky9Var2 = null;
            while (i < size) {
                try {
                    ky9 ky9Var3 = (ky9) list.get(i);
                    try {
                        ky9Var3.a((qz9) this.d);
                        i++;
                        ky9Var2 = ky9Var3;
                    } catch (Exception e2) {
                        e = e2;
                        ky9Var = ky9Var3;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((qz9) this.d).a.j());
                        sb2.append(", composition=");
                        sb2.append(((qz9) this.d).c());
                        sb2.append(", selection=");
                        qz9 qz9Var = (qz9) this.d;
                        sb2.append((Object) tny.h(uny.a(qz9Var.b, qz9Var.c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        CollectionsKt.a0(list, sb, "\n", null, null, new oq9(ky9Var, this), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    ky9Var = ky9Var2;
                }
            }
            qz9 qz9Var2 = (qz9) this.d;
            qz9Var2.getClass();
            vf1 vf1Var = new vf1(qz9Var2.a.toString());
            qz9 qz9Var3 = (qz9) this.d;
            long jA = uny.a(qz9Var3.b, qz9Var3.c);
            tny tnyVar = tny.g(((vly) this.c).b) ? null : new tny(jA);
            vly vlyVar = new vly(vf1Var, tnyVar != null ? tnyVar.a : uny.a(tny.e(jA), tny.f(jA)), ((qz9) this.d).c());
            this.c = vlyVar;
            return vlyVar;
        } catch (Exception e4) {
            e = e4;
        }
    }

    public boolean y(r830 r830Var) {
        boolean zContainsKey;
        synchronized (this.c) {
            zContainsKey = ((LinkedHashMap) this.d).containsKey(r830Var);
        }
        return zContainsKey;
    }

    private final void G() {
    }

    private final void I(cj9 cj9Var) {
    }

    public /* synthetic */ s39(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ s39(byte b, boolean z) {
        this.b = b;
    }

    public s39(wvh wvhVar, to6 to6Var) {
        this.b = (byte) 24;
        wvhVar.getClass();
        to6Var.getClass();
        this.c = wvhVar;
        this.d = to6Var;
    }

    public s39(z9l z9lVar, q3y q3yVar, to3 to3Var) {
        this.b = (byte) 2;
        z9lVar.getClass();
        to3Var.getClass();
        this.c = to3Var;
        this.d = new fzq(z9lVar, q3yVar);
    }

    public s39(String str) {
        this.b = HttpConstants.CR;
        this.c = z(str);
        this.d = null;
    }

    public s39(io6 io6Var) {
        this.b = (byte) 8;
        io6Var.getClass();
        this.c = io6Var;
        this.d = cn1.c(0, 0, null, 7);
    }

    public s39(pk5 pk5Var) {
        this.b = (byte) 23;
        fcj fcjVar = new fcj("Type parameter upper bound erasure results");
        this.c = myh.b(new a6h(this, (byte) 28));
        this.d = fcjVar.b(new gbw(this, (byte) 1));
    }

    public s39(String str, HashMap map) {
        this.b = HttpConstants.CR;
        this.c = z(str);
        if (!map.isEmpty()) {
            this.d = new HashMap(map);
        } else {
            this.d = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s39(WorkDatabase_Impl workDatabase_Impl) {
        this.b = (byte) 0;
        this.c = workDatabase_Impl;
        this.d = new r39(workDatabase_Impl, false, 0 == true ? 1 : 0);
    }

    public s39(vbw vbwVar) {
        this.b = (byte) 14;
        this.c = new dmj();
        this.d = vbwVar;
    }

    public s39(zd5 zd5Var, oe5 oe5Var) {
        this.b = (byte) 4;
        this.d = zd5Var;
        this.c = oe5Var;
    }

    public s39(wbr wbrVar, iey ieyVar) {
        this.b = (byte) 26;
        wbrVar.getClass();
        ieyVar.getClass();
        this.c = wbrVar;
        this.d = ieyVar;
    }

    public s39(Context context) {
        this.b = (byte) 1;
        this.c = context;
        this.d = new lz1((byte) 1);
    }

    public s39(int i, uv20 uv20Var) {
        this.b = (byte) 18;
        this.c = uv20Var;
        this.d = new e2s(i, this);
    }

    public s39(Animation animation) {
        this.b = (byte) 9;
        this.c = animation;
        this.d = null;
    }

    public s39(Animator animator) {
        this.b = (byte) 9;
        this.c = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.play(animator);
    }
}
