package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzazw;
import com.google.android.gms.internal.ads.zzeez;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hys implements f2, hu5, ix30, i33, etk, gtk, itk, a350, zt40 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public hys(ArrayList arrayList) {
        this.b = (byte) 23;
        this.c = Collections.unmodifiableList(new ArrayList(arrayList));
        int size = arrayList.size();
        this.d = new long[size + size];
        for (int i = 0; i < arrayList.size(); i++) {
            ky30 ky30Var = (ky30) arrayList.get(i);
            long[] jArr = (long[]) this.d;
            int i2 = i + i;
            jArr[i2] = ky30Var.b;
            jArr[i2 + 1] = ky30Var.c;
        }
        long[] jArr2 = (long[]) this.d;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.e = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public static void A(xhu xhuVar, pd00 pd00Var) {
        pd00 pd00VarB = ((v78) xhuVar).A.b(pd00Var.getRemoteId());
        pd00Var.setLocalId(pd00VarB != null ? pd00VarB.getLocalId() : pd00Var.getLocalId());
        pd00Var.setLocalId(((v78) xhuVar).A.c(pd00Var));
    }

    public static Intent i(Intent intent, ResultReceiver resultReceiver, String str, String str2) {
        Intent intent2 = new Intent("com.google.android.wearable.intent.action.REMOTE_INTENT");
        intent2.putExtra("com.google.android.wearable.intent.extra.INTENT", intent);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.getClass();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        resultReceiver2.getClass();
        intent2.putExtra("com.google.android.wearable.intent.extra.RESULT_RECEIVER", resultReceiver2);
        if (str != null) {
            intent2.putExtra("com.google.android.wearable.intent.extra.NODE_ID", str);
        }
        intent2.setPackage(str2);
        return intent2;
    }

    public void B(int i) {
        String strValueOf = String.valueOf(i);
        t670 t670Var = new t670();
        ((mxt) this.e).d = t670Var;
        this.e = t670Var;
        t670Var.c = strValueOf;
        t670Var.b = "filterType";
    }

    public void C(Object obj, String str) {
        mxt mxtVar = new mxt();
        ((mxt) this.e).d = mxtVar;
        this.e = mxtVar;
        mxtVar.c = obj;
        mxtVar.b = str;
    }

    @Override // defpackage.hu5
    public void Q() {
        StartActivity startActivity = (StartActivity) this.c;
        String str = (String) this.d;
        Throwable th = (Throwable) this.e;
        startActivity.getClass();
        String strZ = s39.z("Update_Error_Action");
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String message = th.getMessage();
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("error"), message);
        String strZ2 = s39.z(strK);
        HashMap map3 = map2.isEmpty() ? null : new HashMap(map2);
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("action"), "retry");
        uq50.e0(new s39(strZ2, map3));
        startActivity.H();
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((y050) obj).k((qm40) this.c, (String) this.d, (String) this.e);
    }

    @Override // defpackage.ix30
    public int b() {
        return ((long[]) this.e).length;
    }

    @Override // defpackage.f2
    public i2 c(i2 i2Var, String str) {
        nqp nqpVar = (nqp) this.c;
        r9t r9tVar = (r9t) this.e;
        o8t o8tVar = (o8t) this.d;
        nqp nqpVar2 = o8tVar.c;
        if (!(nqpVar2 != null)) {
            l9t l9tVarC = o8tVar.d(null).c(i2Var, r9tVar);
            this.d = l9tVarC.a.d(null).d(nqpVar);
            return l9tVarC.b;
        }
        if (str.equals(nqpVar2.a)) {
            o8t o8tVar2 = (o8t) this.d;
            nqp nqpVar3 = o8tVar2.c.b;
            if (nqpVar3 != null) {
                l9t l9tVarC2 = o8tVar2.d(nqpVar3).c(i2Var, r9tVar);
                this.d = l9tVarC2.a.d(null).d(nqpVar);
                return l9tVarC2.b;
            }
        }
        return i2Var;
    }

    public Object clone() {
        switch (this.b) {
            case 21:
                ms30 ms30Var = (ms30) ((ms30) this.c).clone();
                hys hysVar = new hys((byte) 21);
                hysVar.c = ms30Var;
                hysVar.d = (ms30) ms30Var.clone();
                hysVar.e = new ArrayList();
                Iterator it = ((ArrayList) this.e).iterator();
                while (it.hasNext()) {
                    ((ArrayList) hysVar.e).add((ms30) ((ms30) it.next()).clone());
                }
                return hysVar;
            default:
                return super.clone();
        }
    }

    public void d() {
        Object value;
        pu00 pu00Var;
        e6x e6xVar = (e6x) this.d;
        do {
            value = e6xVar.getValue();
            pu00Var = (pu00) value;
            pu00Var.getClass();
        } while (!e6xVar.k(value, pu00.a(pu00Var, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
    }

    @Override // defpackage.ix30
    public ArrayList e(long j) {
        List list = (List) this.c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.d;
            int i2 = i + i;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                ky30 ky30Var = (ky30) list.get(i);
                yx40 yx40Var = ky30Var.a;
                if (yx40Var.e == -3.4028235E38f) {
                    arrayList2.add(ky30Var);
                } else {
                    arrayList.add(yx40Var);
                }
            }
        }
        Collections.sort(arrayList2, new yj30((byte) 9));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            yx40 yx40Var2 = ((ky30) arrayList2.get(i3)).a;
            arrayList.add(new yx40(yx40Var2.a, yx40Var2.b, yx40Var2.c, yx40Var2.d, (-1) - i3, 1, yx40Var2.g, yx40Var2.h, yx40Var2.i, yx40Var2.l, yx40Var2.m, yx40Var2.j, yx40Var2.k, yx40Var2.n, yx40Var2.o));
        }
        return arrayList;
    }

    @Override // defpackage.hu5
    public void e0() {
        StartActivity startActivity = (StartActivity) this.c;
        String str = (String) this.d;
        Throwable th = (Throwable) this.e;
        startActivity.getClass();
        String strZ = s39.z("Update_Error_Action");
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, str, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String message = th.getMessage();
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("error"), message);
        String strZ2 = s39.z(strK);
        HashMap map3 = map2.isEmpty() ? null : new HashMap(map2);
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("action"), "support");
        uq50.e0(new s39(strZ2, map3));
        startActivity.I();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object f(long j, yk6 yk6Var) {
        cjz cjzVar;
        Object objI;
        if (yk6Var instanceof cjz) {
            cjzVar = (cjz) yk6Var;
            int i = cjzVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cjzVar.j = i - Level.ALL_INT;
            } else {
                cjzVar = new cjz(this, yk6Var);
            }
        } else {
            cjzVar = new cjz(this, yk6Var);
        }
        cjz cjzVar2 = cjzVar;
        Object obj = cjzVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cjzVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            o220 o220Var = (o220) this.c;
            cjzVar2.j = 1;
            objI = ((p320) o220Var).i(1001L, j, cjzVar2);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objI = ((gct) obj).b;
        }
        Throwable thB = gct.b(objI);
        if (thB == null) {
            return new j220(((j020) objI).e());
        }
        tfj.k(((ofy) this.e).a(), "TrailCompletionRepositoryImpl", "Failed to read the completed list", thB, null, null, 24);
        return null;
    }

    public void g(long j, lop lopVar) {
        if (lopVar.a() < 9) {
            return;
        }
        int iM = lopVar.m();
        int iM2 = lopVar.m();
        int iZ = lopVar.z();
        if (iM == 434 && iM2 == 1195456820 && iZ == 3) {
            ((uy2) this.e).a(j, lopVar);
        }
    }

    public void h(otx otxVar, Map.Entry entry) {
        otx otxVar2 = (otx) entry.getValue();
        chj.D("SurfaceProcessorNode", "     -> outputEdge = " + otxVar2);
        hv2 hv2Var = null;
        hv2 hv2Var2 = new hv2(otxVar.g.a, ((fu2) entry.getKey()).d, otxVar.c ? (k34) this.d : null, ((fu2) entry.getKey()).f, ((fu2) entry.getKey()).g);
        int i = ((fu2) entry.getKey()).c;
        otxVar2.getClass();
        egj.R();
        otxVar2.a();
        oo3.D("Consumer can only be linked once.", !otxVar2.j);
        otxVar2.j = true;
        ntx ntxVar = otxVar2.l;
        ed4 ed4VarC0 = k4q.c0(ntxVar.c(), new mtx(otxVar2, ntxVar, i, hv2Var2, hv2Var), doj.D());
        ed4VarC0.k(new b6e(ed4VarC0, new dgn(this, otxVar2), (byte) 0), doj.D());
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        synchronized (((wgw) this.e).e) {
            try {
                wgw wgwVar = (wgw) this.e;
                if (wgwVar.c) {
                    return;
                }
                wgwVar.c = true;
                z640 z640Var = (z640) wgwVar.d;
                if (z640Var == null) {
                    return;
                }
                lpi lpiVarA = qp40.a.a(new hb4(this, z640Var, (zzazw) this.c, false, (e840) this.d, (byte) 8));
                e840 e840Var = (e840) this.d;
                e840Var.b.k(new b6e(e840Var, lpiVarA, false, (byte) 20), qp40.g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(e7c e7cVar, a010 a010Var) {
        jbz[] jbzVarArr = (jbz[]) this.d;
        for (int i = 0; i < jbzVarArr.length; i++) {
            a010Var.a();
            a010Var.b();
            jbz jbzVarI = e7cVar.I(a010Var.d, 3);
            a aVar = (a) ((List) this.c).get(i);
            String str = aVar.p;
            ln1.u("Invalid closed caption MIME type provided: %s", str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            nud nudVar = new nud();
            a010Var.b();
            nudVar.a = a010Var.e;
            nudVar.n = b4l.n("video/mp2t");
            nudVar.o = b4l.n(str);
            nudVar.e = aVar.e;
            nudVar.d = aVar.d;
            nudVar.O = aVar.P;
            nudVar.r = aVar.s;
            yjx.s(nudVar, jbzVarI);
            jbzVarArr[i] = jbzVarI;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public Object k(long j, yk6 yk6Var) {
        x3w x3wVar;
        Object objA;
        ofy ofyVar = (ofy) this.e;
        if (yk6Var instanceof x3w) {
            x3wVar = (x3w) yk6Var;
            int i = x3wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                x3wVar.j = i - Level.ALL_INT;
            } else {
                x3wVar = new x3w(this, yk6Var);
            }
        } else {
            x3wVar = new x3w(this, yk6Var);
        }
        x3w x3wVar2 = x3wVar;
        Object obj = x3wVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x3wVar2.j;
        byte b = 12;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 27);
            lpn lpnVar = new lpn(2, continuation, b);
            x3wVar2.j = 1;
            objA = yzaVar.a(ii1Var, lpnVar, x3wVar2);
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
        if (thB != null) {
            tfj.k(ofyVar.a(), "ShareableLinkRepository", "Failed to get shareable link", thB, null, null, 24);
            return null;
        }
        String str = (String) objA;
        tfj.i(ofyVar.a(), "ShareableLinkRepository", rr4.l("Shareable link response: ", str), null, 12);
        return str;
    }

    public Typeface l() {
        Object obj = this.e;
        obj.getClass();
        return (Typeface) obj;
    }

    public ycd m(long j) {
        return j740.v(new ycn(((y1q) this.d).b.c(j), (byte) 10));
    }

    public ycd n() {
        return j740.v(ut3.g0(((zif) ((yif) this.c)).a(lfe.b), ((w110) this.d).a.b(v110.d, Boolean.FALSE), ((s0o) this.e).b(0L), new ja0(4, null, (byte) 7)));
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        a850 a850Var = (a850) this.c;
        gt40 gt40Var = (gt40) this.d;
        e840 e840Var = (e840) this.e;
        if (!((Boolean) qb40.d.c.a(xa40.R3)).booleanValue()) {
            zzfx zzfxVar = a850Var.a.a;
            if (zzfxVar != null && gt40Var.q() != null) {
                gt40Var.q().d4(zzfxVar);
            }
            e840Var.c();
            return;
        }
        if (!z) {
            StringBuilder sbM = yjx.m(i, "Native Video WebView failed to load. Error code: ", ", Description: ", str, ", Failing URL: ");
            sbM.append(str2);
            e840Var.b(new zzeez(1, sbM.toString()));
        } else {
            zzfx zzfxVar2 = a850Var.a.a;
            if (zzfxVar2 != null && gt40Var.q() != null) {
                gt40Var.q().d4(zzfxVar2);
            }
            e840Var.c();
        }
    }

    public ycd p(long j) {
        Continuation continuation = null;
        return p45.G(new xdd(new cgu(new wc1(this, j, continuation, (byte) 20)), new mkq(3, continuation, (byte) 3), (byte) 1), (io6) this.e);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q(UpsellTrigger upsellTrigger, List list, yk6 yk6Var) {
        k9t k9tVar;
        y2r y2rVar;
        Object objA;
        wrs wrsVar;
        Object next;
        nnx nnxVarA;
        if (yk6Var instanceof k9t) {
            k9tVar = (k9t) yk6Var;
            int i = k9tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                k9tVar.j = i - Level.ALL_INT;
            } else {
                k9tVar = new k9t(this, yk6Var);
            }
        } else {
            k9tVar = new k9t(this, yk6Var);
        }
        Object obj = k9tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k9tVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (!(upsellTrigger instanceof UpsellTrigger.GenericWithParams.WithCustomOffers)) {
                s9 s9Var = (s9) this.e;
                s9Var.getClass();
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                if (ws10Var.g() != null && (((dte) this.c).c() instanceof e3r) && (y2rVar = (y2r) CollectionsKt.z0(list)) != null) {
                    y2r.Companion.getClass();
                    nnx nnxVarF = o2r.f(y2rVar);
                    if (nnxVarF != null) {
                        onx.Companion.getClass();
                        if (nnxVarF.equals(lnx.INSTANCE)) {
                            ote oteVar = (ote) this.d;
                            k9tVar.j = 1;
                            objA = oteVar.a(k9tVar);
                            if (objA == vo6Var) {
                                return vo6Var;
                            }
                        }
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        objA = ((gct) obj).b;
        ect ectVar = gct.c;
        if (objA instanceof fct) {
            objA = null;
        }
        cus cusVar = objA instanceof cus ? (cus) objA : null;
        if (cusVar != null) {
            inx inxVar = onx.Companion;
            nnx nnxVar = cusVar.a().b;
            inxVar.getClass();
            if (!inx.f(nnxVar)) {
                cusVar = null;
            }
        } else {
            cusVar = null;
        }
        if (cusVar != null) {
            if (cusVar instanceof wts) {
                Iterator it = ((wts) cusVar).c.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    inx inxVar2 = onx.Companion;
                    nnxVarA = ((wrs) next).a();
                    inxVar2.getClass();
                } while (!inx.e(nnxVarA));
                wrsVar = (wrs) next;
            } else if (cusVar instanceof aus) {
                wrsVar = ((aus) cusVar).d;
            } else if (cusVar instanceof pts) {
                wrsVar = ((pts) cusVar).d;
            } else if (cusVar instanceof sts) {
                wrsVar = ((sts) cusVar).d;
            } else if (cusVar instanceof mts) {
                wrsVar = ((mts) cusVar).d;
            } else {
                k530.a();
            }
            ors orsVar = wrsVar instanceof ors ? (ors) wrsVar : null;
            if (orsVar != null) {
                return new zm10(orsVar.a, cusVar.a());
            }
        }
        return null;
    }

    public boolean r() {
        if (((w5x) this.c).getValue() != this.e) {
            return true;
        }
        hys hysVar = (hys) this.d;
        return hysVar != null && hysVar.r();
    }

    public ycd s(long j) {
        return j740.v(ued.c(j740.v(((qf4) this.c).a.a(ggc.Permits)), new zsd(j, this, null, (byte) 5)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        if (r2.collect(r9, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(long r7, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.md00
            if (r0 == 0) goto L13
            r0 = r9
            md00 r0 = (defpackage.md00) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L1a
        L13:
            md00 r0 = new md00
            yk6 r9 = (defpackage.yk6) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r9)
            goto L80
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L33:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L4f
        L39:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r6.c
            qf4 r9 = (defpackage.qf4) r9
            r0.h = r7
            r0.k = r4
            hgc r9 = r9.a
            ggc r2 = defpackage.ggc.Permits
            java.lang.Object r9 = r9.b(r2, r0)
            if (r9 != r1) goto L4f
            goto L7f
        L4f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L5a
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5a:
            java.lang.Object r9 = r6.e
            s0o r9 = (defpackage.s0o) r9
            r4 = 0
            ycd r9 = r9.b(r4)
            ycd r9 = defpackage.j740.v(r9)
            atu r2 = new atu
            r4 = 11
            r2.<init>(r9, r4)
            cvn r9 = new cvn
            r4 = 3
            r9.<init>(r6, r7, r4)
            r0.h = r7
            r0.k = r3
            java.lang.Object r6 = r2.collect(r9, r0)
            if (r6 != r1) goto L80
        L7f:
            return r1
        L80:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hys.t(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public String toString() {
        switch (this.b) {
            case 22:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append(CoreConstants.CURLY_LEFT);
                mxt mxtVar = (mxt) ((mxt) this.d).d;
                String str = "";
                while (mxtVar != null) {
                    Object obj = mxtVar.c;
                    sb.append(str);
                    String str2 = (String) mxtVar.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    mxtVar = (mxt) mxtVar.d;
                    str = ", ";
                }
                sb.append(CoreConstants.CURLY_RIGHT);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u() {
        cn1.t("#008 Must be called on the main UI thread.");
        zvz.R("Adapter called onAdFailedToLoad with error 0.");
        try {
            ((zi40) this.c).y(0);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public void v(uc50 uc50Var) {
        cn1.t("#008 Must be called on the main UI thread.");
        int i = uc50Var.c;
        String str = (String) uc50Var.d;
        String str2 = (String) uc50Var.e;
        StringBuilder sbM = yjx.m(i, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbM.append(str2);
        zvz.R(sbM.toString());
        try {
            ((zi40) this.c).E0(uc50Var.o());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.ix30
    public long w(int i) {
        long[] jArr = (long[]) this.e;
        i150.d(i >= 0);
        i150.d(i < jArr.length);
        return jArr[i];
    }

    public void x(uc50 uc50Var) {
        cn1.t("#008 Must be called on the main UI thread.");
        int i = uc50Var.c;
        String str = (String) uc50Var.d;
        String str2 = (String) uc50Var.e;
        StringBuilder sbM = yjx.m(i, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbM.append(str2);
        zvz.R(sbM.toString());
        try {
            ((zi40) this.c).E0(uc50Var.o());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public void y(uc50 uc50Var) {
        cn1.t("#008 Must be called on the main UI thread.");
        int i = uc50Var.c;
        String str = (String) uc50Var.d;
        String str2 = (String) uc50Var.e;
        StringBuilder sbM = yjx.m(i, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbM.append(str2);
        zvz.R(sbM.toString());
        try {
            ((zi40) this.c).E0(uc50Var.o());
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d5, code lost:
    
        if (r2 == r5) goto L34;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00ec, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(long r18, long r20, boolean r22, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hys.z(long, long, boolean, yk6):java.lang.Object");
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    @Override // defpackage.i33
    public void g0(int i) {
    }

    public hys(wgw wgwVar, zzazw zzazwVar, e840 e840Var) {
        this.b = (byte) 25;
        this.c = zzazwVar;
        this.d = e840Var;
        this.e = wgwVar;
    }

    public /* synthetic */ hys(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public hys(zi40 zi40Var) {
        this.b = (byte) 27;
        this.c = zi40Var;
    }

    public /* synthetic */ hys(String str) {
        this.b = (byte) 22;
        mxt mxtVar = new mxt();
        this.d = mxtVar;
        this.e = mxtVar;
        this.c = str;
    }

    public hys(lyg lygVar, lyg lygVar2) {
        this.b = (byte) 26;
        this.c = lygVar;
        this.d = lygVar2;
    }

    public hys(jpv jpvVar, yza yzaVar, ofy ofyVar) {
        this.b = (byte) 6;
        jpvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.c = jpvVar;
        this.d = yzaVar;
        this.e = ofyVar;
    }

    public hys(yif yifVar, w110 w110Var, s0o s0oVar) {
        this.b = (byte) 7;
        yifVar.getClass();
        s0oVar.getClass();
        this.c = yifVar;
        this.d = w110Var;
        this.e = s0oVar;
    }

    public hys(xhu xhuVar, io6 io6Var, ofy ofyVar) {
        this.b = (byte) 3;
        xhuVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.c = xhuVar;
        this.d = io6Var;
        this.e = ofyVar;
    }

    public hys(qf4 qf4Var, y1q y1qVar, s0o s0oVar) {
        this.b = (byte) 14;
        s0oVar.getClass();
        this.c = qf4Var;
        this.d = y1qVar;
        this.e = s0oVar;
    }

    public hys(o220 o220Var, pyx pyxVar, ofy ofyVar) {
        this.b = HttpConstants.CR;
        o220Var.getClass();
        pyxVar.getClass();
        ofyVar.getClass();
        this.c = o220Var;
        this.d = pyxVar;
        this.e = ofyVar;
    }

    public hys(s9 s9Var) {
        this.b = (byte) 16;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        String strM = ws10Var.m();
        this.c = strM;
        e6x e6xVarO = al6.O(pu00.a(pu00.i, null, null, null, null, null, null, strM, null, 191));
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
    }

    public hys(hz0 hz0Var, s9 s9Var, ofy ofyVar) {
        this.b = (byte) 11;
        hz0Var.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        this.c = hz0Var;
        this.d = s9Var;
        this.e = ofyVar;
    }

    public hys(ofy ofyVar) {
        this.b = (byte) 2;
        ofyVar.getClass();
        this.c = ofyVar;
        m4w m4wVarC = cn1.c(0, 1, im3.DROP_OLDEST, 1);
        this.d = m4wVarC;
        this.e = oo3.r(m4wVarC);
    }

    public hys(hn3 hn3Var) {
        this.b = (byte) 4;
        this.c = hn3Var;
        e6x e6xVarO = al6.O(bcv.a);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
    }

    public hys(dte dteVar, ote oteVar, s9 s9Var) {
        this.b = (byte) 1;
        dteVar.getClass();
        oteVar.getClass();
        s9Var.getClass();
        this.c = dteVar;
        this.d = oteVar;
        this.e = s9Var;
    }

    public hys(List list) {
        this.b = (byte) 18;
        this.c = list;
        this.d = new jbz[list.size()];
        uy2 uy2Var = new uy2(new ozz(this, (byte) 24));
        this.e = uy2Var;
        uy2Var.m(3);
    }

    public hys(nq00 nq00Var, s0o s0oVar, io6 io6Var) {
        this.b = (byte) 15;
        nq00Var.getClass();
        s0oVar.getClass();
        io6Var.getClass();
        this.c = nq00Var;
        this.d = s0oVar;
        this.e = io6Var;
    }

    public hys(IntRange intRange, Method[] methodArr, Method method) {
        this.b = (byte) 19;
        intRange.getClass();
        this.c = intRange;
        this.d = methodArr;
        this.e = method;
    }

    public hys(Context context) {
        this.b = (byte) 0;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.c = context;
        this.d = executorServiceNewSingleThreadExecutor;
        this.e = new gp30(context, null, j740.m, tx20.b, j1f.c);
    }

    public hys(k34 k34Var, gr8 gr8Var) {
        this.b = (byte) 10;
        this.d = k34Var;
        this.c = gr8Var;
    }

    public hys(m510 m510Var, hys hysVar) {
        this.b = (byte) 17;
        this.c = m510Var;
        this.d = hysVar;
        this.e = m510Var.getValue();
    }

    public hys(o8t o8tVar, r9t r9tVar) {
        this.b = (byte) 8;
        this.d = o8tVar;
        this.e = r9tVar;
        this.c = o8tVar.c;
    }

    public hys(byte b) {
        this.b = b;
        switch (b) {
            case 21:
                break;
            default:
                this.c = new onj(8);
                break;
        }
    }

    public hys(dmv dmvVar) {
        this.b = (byte) 20;
        this.d = new AtomicBoolean(true);
        this.e = dmvVar;
    }
}
