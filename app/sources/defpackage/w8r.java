package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.compose.runtime.b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.alltrails.alltrails.ui.referral.ReferralActivity;
import com.alltrails.alltrails.ui.referral.howitworks.ReferralHowItWorksFragment;
import com.alltrails.alltrails.ui.referral.invite.ReferralInviteFragment;
import com.alltrails.alltrails.ui.settings.contacts.remove.RemoveContactsFragment;
import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import io.ktor.server.request.RequestCookies;
import io.ktor.server.routing.RoutingPipelineCall;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w8r implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w8r(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:170:0x03dd A[Catch: all -> 0x036f, TRY_LEAVE, TryCatch #12 {all -> 0x036f, blocks: (B:71:0x0215, B:73:0x0223, B:74:0x022c, B:84:0x028e, B:86:0x0298, B:138:0x036e, B:134:0x0365, B:141:0x0373, B:170:0x03dd, B:176:0x0400, B:167:0x03d7, B:182:0x040d, B:185:0x0422, B:186:0x0429, B:187:0x042a, B:188:0x042d, B:189:0x042e, B:190:0x0443, B:75:0x0237, B:77:0x0242, B:83:0x026c, B:179:0x0403, B:180:0x0408, B:131:0x035e, B:87:0x02a1, B:89:0x02aa, B:92:0x02bb, B:121:0x034a, B:117:0x0343, B:124:0x034e, B:125:0x0353, B:126:0x0354, B:114:0x033c, B:164:0x03d0), top: B:286:0x0215, inners: #0, #4, #9, #13 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:282:0x0446 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v103, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v110, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v157 */
    /* JADX WARN: Type inference failed for: r0v84, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v99 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        Object objB;
        int iV;
        Object obj;
        boolean z;
        j1s j1sVar;
        Iterator it;
        ?? th;
        Object pair;
        ?? th2;
        Throwable th3;
        ?? r0;
        Pair pair2;
        Object value;
        prt prtVarE6;
        int i;
        byte b = this.b;
        boolean z2 = false;
        Object obj2 = null;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                x8r x8rVar = (x8r) obj3;
                x8rVar.g.invoke(Long.valueOf(x8rVar.e.a));
                return Unit.a;
            case 1:
                car carVar = ProUpgradeActivity.i;
                Intent intent = ((ProUpgradeActivity) obj3).getIntent();
                intent.getClass();
                t9h t9hVar = ProUpgradeActivity.j;
                try {
                    String stringExtra = intent.getStringExtra("arg:pro_upgrade_activity_trigger_data");
                    if (stringExtra != null) {
                        t9hVar.getClass();
                        objB = t9hVar.b(cn3.V(UpsellTrigger.Companion.serializer()), stringExtra);
                    } else {
                        objB = null;
                    }
                    break;
                } catch (Exception unused) {
                }
                UpsellTrigger upsellTrigger = (UpsellTrigger) objB;
                return upsellTrigger == null ? UpsellTrigger.Unknown.INSTANCE : upsellTrigger;
            case 2:
                agr agrVar = (agr) obj3;
                return LocalDate.of(agrVar.a, agrVar.b, 1);
            case 3:
                return Integer.valueOf(((mfr) obj3).c);
            case 4:
                yi10 yi10Var = (yi10) obj3;
                yi10Var.getClass();
                PurchaseErrorDialogFragment purchaseErrorDialogFragment = new PurchaseErrorDialogFragment();
                Bundle bundle = new Bundle();
                t8h t8hVar = u8h.d;
                try {
                    t8hVar.getClass();
                    bundle.putString("purchase_error_dialog_state_key", t8hVar.c(yi10.Companion.serializer(), yi10Var));
                    break;
                } catch (Exception unused2) {
                }
                purchaseErrorDialogFragment.setArguments(bundle);
                return purchaseErrorDialogFragment;
            case 5:
                ((crr) obj3).b.a();
                return Unit.a;
            case 6:
                return b.b(((o5f) obj3).b);
            case 7:
                int i2 = ReferralActivity.r;
                return Toast.makeText((ReferralActivity) obj3, R.string.error_occurred_retry_later, 0);
            case 8:
                el20 el20Var = ((ReferralHowItWorksFragment) obj3).g;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 9:
                el20 el20Var2 = ((ReferralInviteFragment) obj3).h;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 10:
                oms omsVar = (oms) obj3;
                omsVar.a.b(new iyv(omsVar.d, 2));
                return Unit.a;
            case 11:
                vms vmsVar = (vms) obj3;
                vmsVar.f.invoke(Long.valueOf(vmsVar.e.a));
                return Unit.a;
            case 12:
                h4o h4oVar = (h4o) obj3;
                if (h4oVar != null) {
                    h4oVar.c();
                }
                return Unit.a;
            case 13:
                return al6.u0((yc30) obj3);
            case 14:
                el20 el20Var3 = ((RemoveContactsFragment) obj3).b;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 15:
                el20 el20Var4 = ((ReportConditionsActivity) obj3).c;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 16:
                return ((RequestCookies) obj3).fetchCookies();
            case 17:
                ws10 ws10Var = ((s9) ((zt9) obj3).d).a.k;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 18:
                tat tatVar = (tat) obj3;
                ClassLoader classLoader = tatVar.c;
                mxc mxcVar = tatVar.d;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList<URL> list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (URL url : list) {
                    url.getClass();
                    if (Intrinsics.f(url.getProtocol(), Action.FILE_ATTRIBUTE)) {
                        String str = oqp.c;
                        pair2 = new Pair(mxcVar, pk5.F(new File(url.toURI())));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    URL url2 = (URL) it2.next();
                    url2.getClass();
                    String string = url2.toString();
                    string.getClass();
                    if (c.t(string, "jar:file:", z2) && (iV = StringsKt.V(string, "!", z2 ? 1 : 0, 6)) != -1) {
                        String str2 = oqp.c;
                        oqp oqpVarF = pk5.F(new File(URI.create(string.substring(4, iV))));
                        bch bchVarO = mxcVar.o(oqpVarF);
                        try {
                            long size = bchVarO.size();
                            long j = size - 22;
                            long j2 = 0;
                            if (j < 0) {
                                throw new IOException("not a zip: size=" + bchVarO.size());
                            }
                            long jMax = Math.max(size - 65558, 0L);
                            while (true) {
                                obj = obj2;
                                j1s j1sVar2 = new j1s(bchVarO.b(j));
                                try {
                                    long j3 = j2;
                                    if (j1sVar2.c() == 101010256) {
                                        int iF = j1sVar2.f() & 65535;
                                        int iF2 = j1sVar2.f() & 65535;
                                        long jF = j1sVar2.f() & 65535;
                                        z = z2;
                                        if (jF != (j1sVar2.f() & 65535) || iF != 0 || iF2 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        j1sVar2.skip(4L);
                                        long jC = ((long) j1sVar2.c()) & 4294967295L;
                                        int iF3 = j1sVar2.f() & 65535;
                                        vj3 vj3Var = new vj3(jF, iF3, jC);
                                        j1sVar2.g(iF3);
                                        j1sVar2.close();
                                        long j4 = j - 20;
                                        if (j4 > j3) {
                                            j1s j1sVar3 = new j1s(bchVarO.b(j4));
                                            try {
                                                if (j1sVar3.c() == 117853008) {
                                                    int iC = j1sVar3.c();
                                                    long jE = j1sVar3.e();
                                                    if (j1sVar3.c() != 1 || iC != 0) {
                                                        throw new IOException("unsupported zip: spanned");
                                                    }
                                                    j1s j1sVar4 = new j1s(bchVarO.b(jE));
                                                    try {
                                                        int iC2 = j1sVar4.c();
                                                        if (iC2 != 101075792) {
                                                            throw new IOException("bad zip: expected " + aij.z(101075792) + " but was " + aij.z(iC2));
                                                        }
                                                        j1sVar4.skip(12L);
                                                        int iC3 = j1sVar4.c();
                                                        int iC4 = j1sVar4.c();
                                                        long jE2 = j1sVar4.e();
                                                        if (jE2 != j1sVar4.e() || iC3 != 0 || iC4 != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        j1sVar4.skip(8L);
                                                        vj3 vj3Var2 = new vj3(jE2, iF3, j1sVar4.e());
                                                        try {
                                                            Unit unit = Unit.a;
                                                            try {
                                                                j1sVar4.close();
                                                                th = obj;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                            }
                                                            vj3Var = vj3Var2;
                                                            r0 = th;
                                                        } catch (Throwable th5) {
                                                            th3 = th5;
                                                            vj3Var = vj3Var2;
                                                            try {
                                                                j1sVar4.close();
                                                                Unit unit2 = Unit.a;
                                                            } catch (Throwable th6) {
                                                                lza.a(th3, th6);
                                                            }
                                                            r0 = th3;
                                                        }
                                                        if (r0 != 0) {
                                                            throw r0;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th3 = th7;
                                                    }
                                                }
                                                Unit unit3 = Unit.a;
                                                try {
                                                    j1sVar3.close();
                                                    th2 = obj;
                                                } catch (Throwable th8) {
                                                    th2 = th8;
                                                }
                                            } catch (Throwable th9) {
                                                try {
                                                    j1sVar3.close();
                                                    Unit unit4 = Unit.a;
                                                } catch (Throwable th10) {
                                                    lza.a(th9, th10);
                                                }
                                                th2 = th9;
                                            }
                                            if (th2 != 0) {
                                                throw th2;
                                            }
                                        }
                                        vj3 vj3Var3 = vj3Var;
                                        ArrayList arrayList3 = new ArrayList();
                                        j1s j1sVar5 = new j1s(bchVarO.b(vj3Var3.c));
                                        try {
                                            long j5 = vj3Var3.b;
                                            long j6 = j3;
                                            while (j6 < j5) {
                                                ve30 ve30VarH = aij.H(j1sVar5);
                                                j1sVar = j1sVar5;
                                                it = it2;
                                                try {
                                                    if (ve30VarH.h >= vj3Var3.c) {
                                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                                    }
                                                    oqp oqpVar = tat.f;
                                                    if (yg8.M(ve30VarH.a)) {
                                                        arrayList3.add(ve30VarH);
                                                    }
                                                    j6++;
                                                    it2 = it;
                                                    j1sVar5 = j1sVar;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    Throwable th12 = th;
                                                    try {
                                                        j1sVar.close();
                                                        Unit unit5 = Unit.a;
                                                    } catch (Throwable th13) {
                                                        lza.a(th12, th13);
                                                    }
                                                    th = th12;
                                                    if (th == 0) {
                                                        throw th;
                                                    }
                                                    we30 we30Var = new we30(oqpVarF, mxcVar, aij.q(arrayList3));
                                                    try {
                                                        bchVarO.close();
                                                        Unit unit6 = Unit.a;
                                                        break;
                                                    } catch (Throwable unused3) {
                                                    }
                                                    pair = new Pair(we30Var, tat.f);
                                                    if (pair != null) {
                                                        arrayList2.add(pair);
                                                    }
                                                    it2 = it;
                                                    obj2 = obj;
                                                    z2 = z;
                                                }
                                                break;
                                            }
                                            j1s j1sVar6 = j1sVar5;
                                            it = it2;
                                            Unit unit7 = Unit.a;
                                            try {
                                                j1sVar6.close();
                                                th = obj;
                                            } catch (Throwable th14) {
                                                th = th14;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            j1sVar = j1sVar5;
                                            it = it2;
                                        }
                                        if (th == 0) {
                                            throw th;
                                        }
                                        we30 we30Var2 = new we30(oqpVarF, mxcVar, aij.q(arrayList3));
                                        bchVarO.close();
                                        Unit unit8 = Unit.a;
                                        pair = new Pair(we30Var2, tat.f);
                                        break;
                                        if (bchVarO != null) {
                                            throw th;
                                        }
                                        try {
                                            bchVarO.close();
                                            Unit unit9 = Unit.a;
                                            throw th;
                                        } catch (Throwable th16) {
                                            lza.a(th, th16);
                                            throw th;
                                        }
                                    }
                                    boolean z3 = z2;
                                    Iterator it3 = it2;
                                    j1sVar2.close();
                                    j--;
                                    if (j < jMax) {
                                        throw new IOException("not a zip: end of central directory signature not found");
                                    }
                                    it2 = it3;
                                    obj2 = obj;
                                    j2 = j3;
                                    z2 = z3 ? 1 : 0;
                                } catch (Throwable th17) {
                                    j1sVar2.close();
                                    throw th17;
                                }
                            }
                        } catch (Throwable th18) {
                            if (bchVarO != null) {
                                throw th18;
                            }
                            bchVarO.close();
                            Unit unit10 = Unit.a;
                            throw th18;
                        }
                    } else {
                        z = z2 ? 1 : 0;
                        pair = obj2;
                        obj = pair;
                        it = it2;
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                    it2 = it;
                    obj2 = obj;
                    z2 = z;
                }
                return CollectionsKt.s0(arrayList, arrayList2);
            case 19:
                kmd.a((kmd) obj3);
                return Unit.a;
            case 20:
                oit oitVar = (oit) obj3;
                return CollectionsKt.S(nuv.g(oitVar.o, nuv.h(oitVar.m, oitVar.n)));
            case 21:
                nrt nrtVar = (nrt) obj3;
                boolean zD = nrtVar.U4().d();
                tfj tfjVar = nrtVar.h;
                if (zD) {
                    tfj.i(tfjVar, "ReviewViewModel", "Showing close dialog", null, 12);
                    b6x b6xVar = nrtVar.c;
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        ((prt) b6xVar.U4()).getClass();
                        cv5 cv5Var = nrtVar.d;
                        prtVarE6 = nrtVar.U4();
                        cv5Var.getClass();
                    } while (!e6xVar.k(value, cv5.j(prtVarE6, true)));
                } else {
                    tfj.i(tfjVar, "ReviewViewModel", "No review data changed, closing immediately", null, 12);
                    nrtVar.B6(false, nrtVar.m.i);
                }
                return Unit.a;
            case 22:
                q qVarRequireActivity = ((Fragment) obj3).requireActivity();
                qVarRequireActivity.getClass();
                gn.c(qVarRequireActivity, CommunityTab.FollowingFeed.b);
                return Unit.a;
            case 23:
                tco tcoVar = (tco) obj3;
                switch (tcoVar.a) {
                    case 0:
                        return new m520(tcoVar.b, tcoVar.c);
                    default:
                        return new m520(tcoVar.b, tcoVar.c);
                }
            case 24:
                hnt hntVar = (hnt) obj3;
                g1s g1sVar = hntVar.c.d;
                mr4 mr4VarG = a930.G(hntVar);
                t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
                rwj rwjVar = new rwj(g1sVar, (byte) 28);
                Collection collectionValues = ((jnt) g1sVar.b.getValue()).b.values();
                collectionValues.getClass();
                return oo3.U(rwjVar, mr4VarG, t4xVar, CollectionsKt.M0(collectionValues));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Runnable) obj3).run();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int i3 = p5u.a[((vok) ((v2y) ((phm) obj3).c).getValue()).ordinal()];
                if (i3 == 1) {
                    i = R.string.distance_miles_label;
                } else {
                    if (i3 != 2) {
                        k530.a();
                        return null;
                    }
                    i = R.string.distance_kilometers_label;
                }
                return Integer.valueOf(i);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return RoutingPipelineCall.parameters_delegate$lambda$1((RoutingPipelineCall) obj3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dhu dhuVar = (dhu) obj3;
                dhuVar.i.b(dhuVar.e, kf0.ServerError, gf0.Retry);
                dhuVar.f.invoke();
                return Unit.a;
            default:
                mk1 mk1Var = (mk1) obj3;
                mk1Var.getClass();
                ViewGroup viewGroup = (ViewGroup) mk1Var.findViewById(android.R.id.content);
                if (viewGroup == null) {
                    return null;
                }
                int childCount = viewGroup.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = viewGroup.getChildAt(i4);
                    if (childAt instanceof CoordinatorLayout) {
                        obj2 = (CoordinatorLayout) childAt;
                        if (obj2 != null) {
                            return obj2;
                        }
                        return viewGroup;
                    }
                }
                if (obj2 != null) {
                    return obj2;
                }
                return viewGroup;
        }
    }
}
