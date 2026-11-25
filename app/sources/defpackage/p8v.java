package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.a;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p8v {
    public final /* synthetic */ uhl a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ o8v c;
    public final /* synthetic */ to6 d;
    public final /* synthetic */ foj e;

    public /* synthetic */ p8v(uhl uhlVar, Activity activity, o8v o8vVar, to6 to6Var, foj fojVar) {
        this.a = uhlVar;
        this.b = activity;
        this.c = o8vVar;
        this.d = to6Var;
        this.e = fojVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(n8v n8vVar) {
        Object next;
        o8v o8vVar = this.c;
        iso isoVar = o8vVar.a;
        juo juoVar = o8vVar.b;
        hso hsoVar = (hso) this.a.getValue();
        hsoVar.getClass();
        if (n8vVar instanceof k8v) {
            hsoVar.t6(((k8v) n8vVar).a);
        } else if (n8vVar instanceof l8v) {
            hsoVar.g2(((l8v) n8vVar).a);
        } else if (!(n8vVar instanceof j8v)) {
            k530.a();
            return;
        }
        p3h p3hVarB = n8vVar.b();
        if (p3hVarB != null) {
            hsoVar.R2(p3hVarB);
        }
        Activity activity = this.b;
        if (activity != null) {
            to6 to6Var = this.d;
            to6Var.getClass();
            foj fojVar = this.e;
            fojVar.getClass();
            if (!(n8vVar instanceof j8v)) {
                if (!(n8vVar instanceof m8v)) {
                    k530.a();
                    return;
                }
                m8v m8vVar = (m8v) n8vVar;
                if (m8vVar instanceof k8v) {
                    long j = ((k8v) m8vVar).a;
                    juoVar.getClass();
                    gn.n(activity, j);
                    return;
                } else {
                    if (!(m8vVar instanceof l8v)) {
                        k530.a();
                        return;
                    }
                    long j2 = ((l8v) m8vVar).a;
                    juoVar.getClass();
                    juoVar.b.b(j2, x120.Trail, to6Var);
                    return;
                }
            }
            j8v j8vVar = (j8v) n8vVar;
            baw bawVar = o8vVar.c;
            np4 np4VarA = j8vVar.a();
            paq paqVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (np4VarA instanceof hp4) {
                String str = ((hp4) np4VarA).a;
                hk8.Companion.getClass();
                hk8 hk8VarA = ek8.a(str);
                if (hk8VarA == null) {
                    return;
                }
                ln1.f0(to6Var, null, null, new g5t((Object) o8vVar, (Object) hk8VarA, (Continuation) (objArr2 == true ? 1 : 0), (byte) 22), 3);
                return;
            }
            if (!(np4VarA instanceof kp4)) {
                if (np4VarA instanceof ip4) {
                    ln1.f0(to6Var, null, null, new k3v(o8vVar, (ip4) np4VarA, activity, objArr == true ? 1 : 0, (byte) 1), 3);
                    return;
                }
                if (np4VarA instanceof jp4) {
                    l3j.M(activity, Uri.parse(((jp4) np4VarA).a), 60);
                    return;
                }
                if (Intrinsics.f(np4VarA, lp4.a)) {
                    UpsellTrigger upsellTrigger = isoVar.a;
                    if (upsellTrigger != null) {
                        ((car) bawVar).c(activity, upsellTrigger, fojVar);
                        return;
                    }
                    return;
                }
                if (!(np4VarA instanceof mp4)) {
                    k530.a();
                    return;
                }
                mp4 mp4Var = (mp4) np4VarA;
                String str2 = mp4Var.b;
                nnx nnxVar = mp4Var.a;
                Iterator<E> it = mx0.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.f(((mx0) next).getAnalyticsValue(), str2));
                mx0 mx0Var = (mx0) next;
                if (mx0Var == null) {
                    mx0Var = mx0.Unknown;
                }
                UpsellTrigger.GenericWithParams.MembershipBenefitsCard membershipBenefitsCard = new UpsellTrigger.GenericWithParams.MembershipBenefitsCard(nnxVar, mx0Var);
                if (mx0Var == mx0.Unknown) {
                    tfj.h(o8vVar.g.a(), "SectionClickHandler", "Unknown mini-upsell trigger: ".concat(str2), null, null, null, 28);
                }
                ((car) bawVar).c(activity, membershipBenefitsCard, fojVar);
                return;
            }
            kp4 kp4Var = (kp4) np4VarA;
            if (!(j8vVar instanceof h8v)) {
                if (!(j8vVar instanceof i8v)) {
                    k530.a();
                    return;
                }
                paqVar = ((i8v) j8vVar).c;
            }
            y6s y6sVar = kp4Var.a;
            String str3 = kp4Var.b;
            if (y6sVar.equals(v6s.a)) {
                juoVar.getClass();
                gn.m(activity, str3);
                return;
            }
            if (y6sVar.equals(t6s.a)) {
                bpg bpgVar = isoVar.c;
                juoVar.getClass();
                bpgVar.getClass();
                v2y v2yVar = gn.a;
                gn.e(activity, bi6.ListsUi, str3, bpgVar, false);
                return;
            }
            if (y6sVar.equals(u6s.a)) {
                juoVar.getClass();
                int i = ParkActivity.L;
                activity.startActivity(a.b(activity, str3));
                return;
            }
            if (y6sVar.equals(x6s.a)) {
                bpg bpgVar2 = isoVar.c;
                juoVar.getClass();
                bpgVar2.getClass();
                v2y v2yVar2 = gn.a;
                gn.e(activity, bi6.ChallengeUi, str3, bpgVar2, false);
                return;
            }
            if (y6sVar.equals(s6s.a)) {
                bpg bpgVar3 = isoVar.c;
                juoVar.getClass();
                bpgVar3.getClass();
                v2y v2yVar3 = gn.a;
                gn.e(activity, bi6.ChallengeUi, str3, bpgVar3, true);
                return;
            }
            if (!y6sVar.equals(w6s.a)) {
                k530.a();
                return;
            }
            am0 am0Var = isoVar.b;
            juoVar.getClass();
            am0Var.getClass();
            uwl uwlVar = juoVar.a;
            qaq qaqVar = new qaq(str3, paqVar, am0Var);
            uwlVar.getClass();
            uwlVar.a.add(qaqVar);
        }
    }
}
