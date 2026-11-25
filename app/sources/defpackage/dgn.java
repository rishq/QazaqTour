package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.StartActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.PutDataRequest;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dgn implements qcg, h46, e3l, f2, hu5, t5e, ugg, OnCompleteListener, s9v, x3o {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public dgn(y20 y20Var, mx0 mx0Var, mps mpsVar) {
        Object u2rVar;
        lps lpsVar;
        this.b = (byte) 6;
        y20Var.getClass();
        mpsVar.getClass();
        y2r.Companion.getClass();
        boolean z = y20Var instanceof u20;
        if (z) {
            u2rVar = new x2r(((u20) y20Var).a);
        } else if (y20Var instanceof e20) {
            e20 e20Var = (e20) y20Var;
            u2rVar = new r2r(e20Var.a, e20Var.d, e20Var.e);
        } else {
            if (!(y20Var instanceof x20)) {
                k530.a();
                throw null;
            }
            x20 x20Var = (x20) y20Var;
            u2rVar = new u2r(x20Var.a, x20Var.d);
        }
        n20 n20Var = y20Var.b().b;
        if (z) {
            lpsVar = new lps(null, null, null, n20Var.b, f9j.E(n20Var.a), n20Var.d, 7);
        } else if (y20Var instanceof x20) {
            lpsVar = new lps(f9j.E(((x20) y20Var).c.a), null, null, n20Var.b, f9j.E(n20Var.a), n20Var.d, 6);
        } else {
            if (!(y20Var instanceof e20)) {
                k530.a();
                throw null;
            }
            n20 n20Var2 = ((e20) y20Var).c;
            lpsVar = new lps(null, Long.valueOf(n20Var2.b), f9j.E(n20Var2.a), n20Var.b, f9j.E(n20Var.a), n20Var.d, 1);
        }
        kps kpsVar = new kps(mx0Var, mpsVar, lpsVar, y20Var instanceof e20 ? ((e20) y20Var).e : null);
        this.c = u2rVar;
        this.d = kpsVar;
    }

    public static String k(dgn dgnVar, String str) {
        LocalTime localTimeNow = LocalTime.now();
        localTimeNow.getClass();
        String strL = dgnVar.l(str);
        z4f z4fVarK = pw5.k(localTimeNow);
        if (z4fVarK == null) {
            return strL;
        }
        String string = ((Context) dgnVar.c).getString(z4fVarK.getGreetStringWithActivity(), strL);
        string.getClass();
        return string;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        lm20 lm20Var = (lm20) this.d;
        i530 i530VarI = tj20.i(i530Var, view);
        if (i530VarI.a.s()) {
            return i530VarI;
        }
        Rect rect = (Rect) this.c;
        rect.left = i530VarI.b();
        rect.top = i530VarI.d();
        rect.right = i530VarI.c();
        rect.bottom = i530VarI.a();
        int childCount = lm20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            i530 i530VarC = tj20.c(i530VarI, lm20Var.getChildAt(i));
            rect.left = Math.min(i530VarC.b(), rect.left);
            rect.top = Math.min(i530VarC.d(), rect.top);
            rect.right = Math.min(i530VarC.c(), rect.right);
            rect.bottom = Math.min(i530VarC.a(), rect.bottom);
        }
        return i530VarI.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // defpackage.hu5
    public void Q() {
        StartActivity startActivity = (StartActivity) this.c;
        zf10 zf10Var = (zf10) this.d;
        startActivity.getClass();
        String strZ = s39.z("Update_Network_Prompt_Action");
        String string = zf10Var.toString();
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, string, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String strValueOf = String.valueOf(zf10Var.getAllowContinueInEnglish());
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("allow_continue_in_en"), strValueOf);
        String strZ2 = s39.z(strK);
        HashMap map3 = map2.isEmpty() ? null : new HashMap(map2);
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("action"), "retry");
        uq50.e0(new s39(strZ2, map3));
        al5 al5Var = startActivity.i;
        if (al5Var == null) {
            al5Var = new al5();
            startActivity.i = al5Var;
        }
        ag10 ag10Var = (ag10) startActivity.D.getValue();
        ag10Var.getClass();
        byte b = 0;
        Class<StartActivity> cls = StartActivity.class;
        al5Var.a(cn1.h0(new rew(new xf10(ag10Var, b), b).l(tvu.a).g(tvu.e), new esu(1, (StartActivity) this.c, cls, "updateError", "updateError(Ljava/lang/Throwable;)V", 0, (byte) 27), new esu(1, (StartActivity) this.c, cls, "handleCanUpdateLocale", "handleCanUpdateLocale(Z)V", 0, (byte) 26)));
    }

    @Override // defpackage.s9v
    public void a(lop lopVar) {
        yz00 yz00Var = (yz00) this.d;
        SparseArray sparseArray = yz00Var.h;
        xb4 xb4Var = (xb4) this.c;
        if (lopVar.z() == 0 && (lopVar.z() & 128) != 0) {
            lopVar.N(6);
            int iA = lopVar.a() / 4;
            for (int i = 0; i < iA; i++) {
                lopVar.k(xb4Var.b, 0, 4);
                xb4Var.m(0);
                int iG = xb4Var.g(16);
                xb4Var.o(3);
                if (iG == 0) {
                    xb4Var.o(13);
                } else {
                    int iG2 = xb4Var.g(13);
                    if (sparseArray.get(iG2) == null) {
                        sparseArray.put(iG2, new eav(new zez(yz00Var, iG2)));
                        yz00Var.n++;
                    }
                }
            }
            if (yz00Var.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // defpackage.e3l
    public d3l build() {
        return (d3l) ((ov9) this.c).C((String) this.d, null, null, o42.e);
    }

    @Override // defpackage.f2
    public i2 c(i2 i2Var, String str) {
        l9t l9tVarC = ((o8t) this.c).c(i2Var, (r9t) this.d);
        this.c = l9tVarC.a;
        return l9tVarC.b;
    }

    public void d(xej xejVar) {
        if (((AtomicBoolean) ((c9j) this.d).e).get()) {
            return;
        }
        gco gcoVarA = ((d9o) ((cal) this.c).c).a();
        gcoVarA.getClass();
        gcoVarA.p.add(xejVar);
    }

    public void e(afj afjVar) {
        if (((AtomicBoolean) ((c9j) this.d).e).get()) {
            return;
        }
        gco gcoVarA = ((d9o) ((cal) this.c).c).a();
        gcoVarA.getClass();
        gcoVarA.q.add(afjVar);
    }

    @Override // defpackage.hu5
    public void e0() {
        StartActivity startActivity = (StartActivity) this.c;
        zf10 zf10Var = (zf10) this.d;
        startActivity.getClass();
        String strZ = s39.z("Update_Network_Prompt_Action");
        String string = zf10Var.toString();
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, string, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String strValueOf = String.valueOf(zf10Var.getAllowContinueInEnglish());
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("allow_continue_in_english"), strValueOf);
        String strZ2 = s39.z(strK);
        HashMap map3 = map2.isEmpty() ? null : new HashMap(map2);
        if (map3 == null) {
            map3 = new HashMap();
        }
        map3.put(s39.z("action"), "continue_in_en");
        uq50.e0(new s39(strZ2, map3));
        y.e("StartActivity", "restartInEnglish");
        v2y v2yVar = b8j.a;
        try {
            new File(startActivity.getFilesDir(), "localizationoverride.flg").createNewFile();
        } catch (IOException unused) {
            y.c("LocaleUtil", "Error creating localization override file", true);
        }
        PendingIntent activity = PendingIntent.getActivity(startActivity.getApplicationContext(), 54321, new Intent(startActivity.getApplicationContext(), (Class<?>) StartActivity.class), 335544320);
        Object systemService = startActivity.getApplicationContext().getSystemService("alarm");
        systemService.getClass();
        ((AlarmManager) systemService).set(1, System.currentTimeMillis() + 100, activity);
        System.exit(0);
    }

    public void f(ouw ouwVar) {
        if (((AtomicBoolean) ((c9j) this.d).e).get()) {
            return;
        }
        gco gcoVarA = ((d9o) ((cal) this.c).c).a();
        gcoVarA.getClass();
        gcoVarA.n.add(ouwVar);
    }

    public void g(evw evwVar) {
        if (((AtomicBoolean) ((c9j) this.d).e).get()) {
            return;
        }
        gco gcoVarA = ((d9o) ((cal) this.c).c).a();
        gcoVarA.getClass();
        gcoVarA.o.add(evwVar);
    }

    public hdv h(double d, double d2, double d3, String str, String str2) {
        fdv fdvVar;
        String strB;
        int i = gdv.a[((vok) ((v2y) this.d).getValue()).ordinal()];
        apy apyVar = null;
        if (i == 1) {
            fdvVar = new fdv(n3l.j(d), n3l.h(d2), n3l.h(d3), R.string.distance_miles_unit_only_ultra_short, R.string.elevation_feet_unit_only_ultra_short);
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            fdvVar = new fdv(n3l.i(d), d2, d3, R.string.distance_kilometers_unit_only_ultra_short, R.string.elevation_meters_unit_only_ultra_short);
        }
        double d4 = fdvVar.a;
        if (d4 >= 1000.0d) {
            strB = ec10.c(d4);
            strB.getClass();
        } else {
            strB = ec10.b(d4);
            strB.getClass();
        }
        apy apyVarJ = j(fdvVar.d, strB);
        String strC = ec10.c(fdvVar.b);
        strC.getClass();
        int i2 = fdvVar.e;
        apy apyVarJ2 = j(i2, strC);
        String strC2 = ec10.c(fdvVar.c);
        strC2.getClass();
        apy apyVarJ3 = j(i2, strC2);
        if (str != null && str2 != null) {
            apyVar = new apy(d6e.B(str, ServerSentEventKt.SPACE, str2));
        }
        return new hdv(apyVarJ, apyVarJ2, apyVarJ3, apyVar);
    }

    @Override // defpackage.ugg
    public qi6 i() {
        qi6 qi6Var = (qi6) ((ThreadLocal) ((vwh) this.d).c).get();
        return qi6Var == null ? (qi6) ((v2y) this.c).getValue() : qi6Var;
    }

    public apy j(int i, String str) {
        return new apy(d6e.o(str, ServerSentEventKt.SPACE, ((Context) this.c).getString(i)));
    }

    public String l(String str) {
        String string = null;
        String strQ = str != null ? c.q(str, "-", "_", false) : null;
        if (strQ == null) {
            strQ = "hiking";
        }
        String strConcat = "recording_name_".concat(strQ);
        Context context = ((i51) this.d).b;
        try {
            string = context.getResources().getString(context.getResources().getIdentifier(strConcat, "string", context.getPackageName()));
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message != null) {
                y.c("RecordingNameGenerator", message, true);
            }
            Unit unit = Unit.a;
        }
        if (string == null) {
            return str == null ? "" : str;
        }
        return string;
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        Object obj = rcgVar.b;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ((Function1) this.c).invoke(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(yk6 yk6Var) {
        oio oioVar;
        Object objA;
        if (yk6Var instanceof oio) {
            oioVar = (oio) yk6Var;
            int i = oioVar.j;
            if ((i & Level.ALL_INT) != 0) {
                oioVar.j = i - Level.ALL_INT;
            } else {
                oioVar = new oio(this, yk6Var);
            }
        } else {
            oioVar = new oio(this, yk6Var);
        }
        Object obj = oioVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oioVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.d;
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 12);
            pio pioVar = new pio(2, continuation);
            oioVar.j = 1;
            objA = yzaVar.a(hp2Var, pioVar, oioVar);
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
        return thB == null ? new oyi((List) objA) : new lyi(thB);
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        Object obj = rcgVar.b;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ((Function1) this.d).invoke(str);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        task.getClass();
        PutDataRequest putDataRequestZ = PutDataRequest.Z(zv20.MapStyle.getRoute());
        byte[] bytes = ((String) this.d).getBytes(Charsets.UTF_8);
        bytes.getClass();
        putDataRequestZ.c.putParcelable("style_json", new Asset(bytes, null, null, null));
        ((odz) this.c).c().d(putDataRequestZ);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        int i = ((otx) this.c).f;
        if (i == 2 && (th instanceof CancellationException)) {
            chj.D("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        chj.d0("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + tsi.G(i), th);
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        ttx ttxVar = (ttx) obj;
        ttxVar.getClass();
        ((gr8) ((hys) this.d).c).a(ttxVar);
    }

    public y8o p() {
        return ((AtomicBoolean) ((c9j) this.d).e).get() ? (y8o) ((d9o) ((cal) this.c).c).b().e.getValue() : w5n.a;
    }

    public String q(wgh wghVar) {
        String str;
        synchronized (((yy3) this.c)) {
            str = (String) ((yy3) this.c).c(wghVar);
        }
        if (str == null) {
            jgu jguVar = (jgu) ((ko40) this.d).acquire();
            try {
                wghVar.b(jguVar.b);
                byte[] bArrDigest = jguVar.b.digest();
                char[] cArr = ta20.b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = i * 2;
                        char[] cArr2 = ta20.a;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((ko40) this.d).a(jguVar);
            } catch (Throwable th) {
                ((ko40) this.d).a(jguVar);
                throw th;
            }
        }
        synchronized (((yy3) this.c)) {
            ((yy3) this.c).i(wghVar, str);
        }
        return str;
    }

    public Object r() {
        if (s()) {
            return this.c;
        }
        k530.f("No value in this thread (hasValue should be checked before)");
        return null;
    }

    public boolean s() {
        return ((Thread) this.d) == Thread.currentThread();
    }

    public ycd t(long j) {
        Continuation continuation = null;
        return j740.v(new xdd(new ced(new s4j(((p320) ((o220) this.c)).d(j), this, (byte) 29), new cb9(2, continuation, (byte) 23)), new k1g((Object) this, continuation, (byte) 15), (byte) 1));
    }

    public String toString() {
        switch (this.b) {
            case 10:
                StringBuffer stringBuffer = new StringBuffer("[");
                dgn dgnVar = (dgn) this.d;
                if (dgnVar != null) {
                    byte b = 10;
                    this = new dgn(this.c, (Object) null, b);
                    while (dgnVar != null) {
                        dgn dgnVar2 = new dgn(dgnVar.c, this, b);
                        dgnVar = (dgn) dgnVar.d;
                        this = dgnVar2;
                    }
                }
                while (this != null) {
                    dgn dgnVar3 = (dgn) this.d;
                    stringBuffer.append(this.c.toString());
                    if (dgnVar3 != null) {
                        stringBuffer.append(" <= ");
                    }
                    this = dgnVar3;
                }
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009f A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:43:0x00e5, B:21:0x0043, B:36:0x0097, B:37:0x0099, B:39:0x009f, B:40:0x00a2, B:24:0x004d, B:31:0x006e, B:33:0x0072, B:27:0x0054), top: B:51:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
    
        if (defpackage.p45.o(r12, defpackage.k6l.SINGLE, r1) == r2) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(defpackage.h40 r12, java.lang.String r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dgn.u(h40, java.lang.String, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object v(long j, yk6 yk6Var) {
        ecp ecpVar;
        nn9 nn9Var;
        ntk ntkVar;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof ecp) {
            ecpVar = (ecp) yk6Var;
            int i = ecpVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ecpVar.k = i - Level.ALL_INT;
            } else {
                ecpVar = new ecp(this, yk6Var);
            }
        } else {
            ecpVar = new ecp(this, yk6Var);
        }
        Object objO = ecpVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ecpVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            ycd ycdVarG = ((ybp) this.c).g(j);
            ecpVar.h = j;
            ecpVar.k = 1;
            objO = cn3.O(ycdVarG, ecpVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = ecpVar.h;
            hzg.W(objO);
        }
        i9p i9pVar = objO instanceof i9p ? (i9p) objO : null;
        if (i9pVar == null || (nn9Var = i9pVar.b) == null) {
            nn9Var = ln9.a;
        }
        if (nn9Var instanceof fn9) {
            if (i9pVar == null || (ntkVar = i9pVar.c) == null) {
                ntkVar = new ntk(0.0d);
            }
            bcp bcpVar = new bcp(ntkVar);
            tfj.i(ofyVar.a(), "ParkDownloadRequestedUseCase", d6e.B("Park download ", q6p.d(j), " is already downloaded"), null, 12);
            return bcpVar;
        }
        if ((nn9Var instanceof kn9) || (nn9Var instanceof in9)) {
            tfj.i(ofyVar.a(), "ParkDownloadRequestedUseCase", d6e.B("Park download ", q6p.d(j), " is in progress"), null, 12);
            return zbp.a;
        }
        if ((nn9Var instanceof ln9) || (nn9Var instanceof mn9)) {
            tfj.i(ofyVar.a(), "ParkDownloadRequestedUseCase", d6e.B("Park ", q6p.d(j), " not downloaded, showing education modal"), null, 12);
            return acp.a;
        }
        if (nn9Var instanceof gn9) {
            tfj.i(ofyVar.a(), "ParkDownloadRequestedUseCase", d6e.B("Park download ", q6p.d(j), " failed, showing retry dialog"), null, 12);
            return ccp.a;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object w(long j, yk6 yk6Var) {
        eux euxVar;
        Object next;
        phm phmVar = (phm) this.d;
        if (yk6Var instanceof eux) {
            euxVar = (eux) yk6Var;
            int i = euxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                euxVar.j = i - Level.ALL_INT;
            } else {
                euxVar = new eux(this, yk6Var);
            }
        } else {
            euxVar = new eux(this, yk6Var);
        }
        Object objR = euxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = euxVar.j;
        if (i2 == 0) {
            hzg.W(objR);
            mxt mxtVar = (mxt) this.c;
            euxVar.j = 1;
            objR = mxtVar.r(j, false, euxVar);
            if (objR == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objR);
        }
        wux wuxVar = (wux) ((pyi) objR).b();
        if (wuxVar != null) {
            List<tux> list = wuxVar.b;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((tux) next).a.a, "unknown"));
            tux tuxVar = (tux) next;
            Float fValueOf = tuxVar != null ? Float.valueOf(tuxVar.b) : null;
            if (fValueOf == null || fValueOf.floatValue() <= 40.0f) {
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (tux tuxVar2 : list) {
                    apy apyVarF = dpy.f(tuxVar2.a.b);
                    long jB = uq50.b(Color.parseColor(tuxVar2.a.c));
                    float f = tuxVar2.b;
                    arrayList.add(new qux(apyVarF, jB, new pux(f, phm.F(f)), phmVar.D(tuxVar2.c)));
                }
                return new rux(isg.c0(arrayList), true);
            }
        }
        return oux.a;
    }

    @Override // defpackage.h46
    public ddw x(String str) {
        str.getClass();
        return ((b0s) this.d).a(str);
    }

    public void y(String str, String str2) {
        if (((AtomicBoolean) ((c9j) this.d).e).get()) {
            return;
        }
        gco gcoVarA = ((d9o) ((cal) this.c).c).a();
        gcoVarA.getClass();
        gcoVarA.l.put(str, str2);
    }

    @Override // defpackage.h46
    public ddw z(boolean z) {
        return ((b0s) this.d).a(((f46) this.c).b);
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    @Override // defpackage.s9v
    public void b(pvy pvyVar, e7c e7cVar, a010 a010Var) {
    }

    public dgn(Function0 function0) {
        this.b = (byte) 24;
        this.c = myh.b(new eaw(function0, (byte) 8));
        this.d = new vwh((byte) 12);
    }

    public dgn(sfk sfkVar, ofy ofyVar) {
        this.b = (byte) 21;
        sfkVar.getClass();
        ofyVar.getClass();
        this.c = sfkVar;
        this.d = ofyVar;
    }

    public dgn(Context context) {
        this.b = (byte) 8;
        i51 i51Var = new i51(context, (byte) 2);
        context.getClass();
        this.c = context;
        this.d = i51Var;
    }

    public dgn(s9 s9Var, ofy ofyVar) {
        this.b = (byte) 11;
        s9Var.getClass();
        ofyVar.getClass();
        this.c = s9Var;
        this.d = ofyVar;
    }

    public dgn(n030 n030Var, Context context) {
        this.b = (byte) 15;
        this.c = context;
        this.d = myh.b(new p77(n030Var, (byte) 5));
    }

    public dgn(ArrayList arrayList) {
        this.b = (byte) 26;
        this.c = arrayList;
        this.d = new zeh(arrayList);
    }

    public dgn(ybp ybpVar, ofy ofyVar) {
        this.b = (byte) 3;
        ybpVar.getClass();
        ofyVar.getClass();
        this.c = ybpVar;
        this.d = ofyVar;
    }

    public dgn(o220 o220Var, ofy ofyVar) {
        this.b = (byte) 1;
        o220Var.getClass();
        ofyVar.getClass();
        this.c = o220Var;
        this.d = ofyVar;
    }

    public dgn(byte b) {
        this.b = b;
        switch (b) {
            case 20:
                break;
            default:
                this.c = new yy3(1000L, (byte) 2);
                this.d = uwm.I(10, new igu((byte) 0));
                break;
        }
    }

    public dgn(Object obj) {
        this.b = (byte) 17;
        this.c = obj;
        this.d = Thread.currentThread();
    }

    public /* synthetic */ dgn(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public dgn(f46 f46Var, b0s b0sVar) {
        this.b = (byte) 7;
        b0sVar.getClass();
        this.c = f46Var;
        this.d = b0sVar;
    }

    public dgn(hys hysVar, otx otxVar) {
        this.b = (byte) 22;
        this.d = hysVar;
        this.c = otxVar;
    }

    public dgn(paz pazVar, y8o y8oVar) {
        this.b = (byte) 18;
        pazVar.getClass();
        y8oVar.getClass();
        this.c = pazVar;
        this.d = y8oVar;
    }

    public dgn(lm20 lm20Var) {
        this.b = (byte) 29;
        this.d = lm20Var;
        this.c = new Rect();
    }

    public dgn(yz00 yz00Var) {
        this.b = (byte) 27;
        this.d = yz00Var;
        this.c = new xb4(new byte[4], 4, (byte) 1);
    }
}
