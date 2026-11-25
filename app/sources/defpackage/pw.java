package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pw extends e98 {
    public final vy2 i;
    public final qw j;
    public final aih k;
    public final kbo l;
    public final hct m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw(qtg qtgVar, vy2 vy2Var, qw qwVar, aih aihVar, kbo kboVar) {
        super(qtgVar, new t040(new u6((byte) 12)), "aei_data_source");
        hct hctVar = hct.c;
        aihVar.getClass();
        kboVar.getClass();
        this.i = vy2Var;
        this.j = qwVar;
        this.k = aihVar;
        this.l = kboVar;
        this.m = hctVar;
    }

    public static boolean g(io1 io1Var) {
        return io1Var.j != null && io1Var.f.intValue() == 5;
    }

    @Override // defpackage.e98
    public final void f() {
        this.i.a.submit(new a7(this, (byte) 2)).getClass();
    }

    public final void h() {
        kaz kazVar;
        kaz kazVar2;
        io1 io1Var;
        Integer num;
        Integer num2;
        ActivityManager activityManager = (ActivityManager) this.j.invoke();
        if (activityManager == null) {
            return;
        }
        zs5 zs5Var = (zs5) this.f;
        ho1 ho1Var = (ho1) zs5Var.t.e;
        byte b = 0;
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, (ho1Var == null || (num2 = ho1Var.c) == null) ? 0 : num2.intValue());
        historicalProcessExitReasons.getClass();
        List listF0 = CollectionsKt.F0(16, historicalProcessExitReasons);
        aih aihVar = this.k;
        Set setG = ((t4w) aihVar).g("io.embrace.aeiHashCode");
        if (setG == null) {
            setG = jaa.b;
        }
        List list = listF0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ApplicationExitInfo applicationExitInfoC = rbc.c(obj);
            applicationExitInfoC.getClass();
            if (!setG.contains(applicationExitInfoC.getTimestamp() + "_" + applicationExitInfoC.getPid())) {
                arrayList.add(obj);
            }
        }
        List listP0 = CollectionsKt.p0(list, CollectionsKt.Q0(arrayList));
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listP0));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoC2 = rbc.c(it.next());
            applicationExitInfoC2.getClass();
            arrayList2.add(applicationExitInfoC2.getTimestamp() + "_" + applicationExitInfoC2.getPid());
        }
        ((t4w) aihVar).b(new ow(CollectionsKt.Q0(arrayList2), b));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ApplicationExitInfo applicationExitInfoC3 = rbc.c(it2.next());
            applicationExitInfoC3.getClass();
            hct hctVar = this.m;
            ho1 ho1Var2 = (ho1) zs5Var.t.e;
            int iIntValue = (ho1Var2 == null || (num = ho1Var2.a) == null) ? 10485760 : num.intValue();
            try {
                String strA = sp1.a(applicationExitInfoC3, hctVar, iIntValue);
                kazVar2 = strA == null ? null : strA.length() > iIntValue ? new kaz(sdx.J(iIntValue, strA), "Trace was too large, sending truncated trace") : new kaz(strA, null);
            } catch (IOException e) {
                kazVar = new kaz(null, rr4.l("ioexception: ", e.getMessage()));
                kazVar2 = kazVar;
            } catch (OutOfMemoryError e2) {
                kazVar = new kaz(null, rr4.l("oom: ", e2.getMessage()));
                kazVar2 = kazVar;
            } catch (Throwable th) {
                kazVar = new kaz(null, rr4.l("error: ", th.getMessage()));
                kazVar2 = kazVar;
            }
            if (kazVar2 == null) {
                io1Var = null;
            } else {
                byte[] processStateSummary = applicationExitInfoC3.getProcessStateSummary();
                if (processStateSummary == null) {
                    processStateSummary = new byte[0];
                }
                String str = new String(processStateSummary, Charsets.UTF_8);
                String strConcat = "";
                nbr nbrVar = (str.length() == 65 && str.charAt(32) == '_') ? new nbr(str.substring(0, 32), str.substring(33)) : new nbr("", "");
                if (!nbrVar.c && str.length() != 0 && !((Regex) sp1.a.getValue()).f(str)) {
                    strConcat = "invalid session ID: ".concat(str);
                }
                io1Var = new io1(nbrVar.a, nbrVar.b, strConcat, Integer.valueOf(applicationExitInfoC3.getImportance()), Long.valueOf(applicationExitInfoC3.getPss()), Integer.valueOf(applicationExitInfoC3.getReason()), Long.valueOf(applicationExitInfoC3.getRss()), Integer.valueOf(applicationExitInfoC3.getStatus()), Long.valueOf(applicationExitInfoC3.getTimestamp()), (String) kazVar2.a, applicationExitInfoC3.getDescription(), (String) kazVar2.b, applicationExitInfoC3.getPid());
            }
            kbo kboVar = this.l;
            Integer numValueOf = (io1Var == null || !g(io1Var)) ? null : Integer.valueOf(d3j.O(kboVar, ibo.CRASH, null, null, 6));
            Integer numValueOf2 = io1Var != null ? g(io1Var) ? Integer.valueOf(d3j.O(kboVar, ibo.AEI_CRASH, null, null, 6)) : null : null;
            if (io1Var != null) {
                hvo.r(this, null, new ai((Object) this, (Object) io1Var, (Object) numValueOf, (Object) numValueOf2, (byte) 1), 3);
            }
        }
    }
}
