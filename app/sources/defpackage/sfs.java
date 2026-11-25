package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sfs extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfs(ld8 ld8Var, byte b) {
        super(1, ld8Var, ld8.class, "removeEvent", "removeEvent(J)V", 0);
        this.b = b;
        switch (b) {
            case 11:
                super(1, ld8Var, ld8.class, "removeIdentify", "removeIdentify(J)V", 0);
                break;
            case 12:
                super(1, ld8Var, ld8.class, "removeInterceptedIdentify", "removeInterceptedIdentify(J)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String packageName;
        Object value;
        Object value2;
        Object obj2;
        Object value3;
        i5t i5tVar;
        Object value4;
        wn0 wn0Var;
        Object value5;
        Object value6;
        tsu tsuVar;
        byte b = 4;
        byte b2 = 1;
        uj0 uj0Var = 0;
        uj0Var = 0;
        uj0Var = 0;
        uj0Var = 0;
        uj0Var = 0;
        switch (this.b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                RecordingEditActivity recordingEditActivityA0 = ((RecordingEditFragment) this.receiver).a0();
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Uri) it.next()).toString());
                }
                x93 x93Var = recordingEditActivityA0.w;
                x93Var.getClass();
                ut3.l0(ln1.D0(new nhn(new nhn(x93Var, (byte) 1), (byte) 3).s(new g9s(new yyq(recordingEditActivityA0, arrayList, (byte) 19), b), Integer.MAX_VALUE).m(300L).n(new i8c(b)), "RecordingDetailActivity", null, null, new jfs(recordingEditActivityA0, b2), 6), recordingEditActivityA0);
                return Unit.a;
            case 1:
                List list3 = (List) obj;
                list3.getClass();
                mgl mglVar = ((RecordingSaveFlowFragment) this.receiver).c0().f;
                Collection collection = (List) mglVar.d();
                if (collection == null) {
                    collection = y9a.b;
                }
                Collection collection2 = collection;
                List list4 = list3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Uri) it2.next()).toString());
                }
                mglVar.k(CollectionsKt.s0(collection2, arrayList2));
                return Unit.a;
            case 2:
                ComponentName componentName = (ComponentName) obj;
                RecordingShareFragment recordingShareFragment = (RecordingShareFragment) this.receiver;
                recordingShareFragment.c0().h.k(Boolean.TRUE);
                hz0 hz0Var = recordingShareFragment.k;
                if (hz0Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                    packageName = "Unknown";
                }
                hz0Var.b(new lyv(packageName, null, null, null, ys0.Activity, 466));
                return Unit.a;
            case 3:
                q0e q0eVar = (q0e) obj;
                q0eVar.getClass();
                xis xisVar = (xis) this.receiver;
                xisVar.getClass();
                try {
                    q0eVar.g("UPDATE sync_status_overall\nSET timestamp = 0\nWHERE type = 'lists';");
                    break;
                } catch (Exception e) {
                    tfj.k(xisVar.c.a(), "RecreateUserListTableMigration", "Could not reset lists last sync timestamp", e, null, null, 24);
                }
                return Unit.a;
            case 4:
                rg5 rg5Var = (rg5) obj;
                rg5Var.getClass();
                ((g4k) ((a2k) this.receiver)).I6(rg5Var);
                return Unit.a;
            case 5:
                String str = (String) obj;
                str.getClass();
                ums umsVar = (ums) this.receiver;
                umsVar.getClass();
                switch (str.hashCode()) {
                    case -1052618729:
                        if (str.equals("native")) {
                            uj0Var = uj0.ShareContentDrawer;
                        }
                        break;
                    case 114009:
                        if (str.equals("sms")) {
                            uj0Var = uj0.SmsShareContentDrawer;
                        }
                        break;
                    case 1450381530:
                        if (str.equals("facebook_messenger")) {
                            uj0Var = uj0.InviteFlowScreen;
                        }
                        break;
                    case 1934780818:
                        if (str.equals("whatsapp")) {
                            uj0Var = uj0.InviteFlowScreen;
                        }
                        break;
                }
                cl20 cl20Var = umsVar.h;
                pms pmsVar = umsVar.e;
                String str2 = ((qms) oo3.s(umsVar.g).b.getValue()).c;
                pmsVar.getClass();
                cl20Var.b(new oms(pmsVar.a, str, str2, uj0Var));
                return Unit.a;
            case 6:
                yqs yqsVar = (yqs) obj;
                yqsVar.getClass();
                drs drsVar = (drs) this.receiver;
                ers ersVar = ers.a;
                e6x e6xVar = drsVar.h;
                hz0 hz0Var2 = drsVar.d;
                if (yqsVar instanceof tqs) {
                    tqs tqsVar = (tqs) yqsVar;
                    String str3 = tqsVar.a;
                    String str4 = tqsVar.b;
                    String str5 = tqsVar.c;
                    do {
                        value2 = e6xVar.getValue();
                        obj2 = (hrs) value2;
                        if (Intrinsics.f(obj2, ersVar)) {
                            sy0 sy0Var = mqs.b.a;
                            if (sy0Var != null) {
                                hz0Var2.b(sy0Var);
                            }
                            ln1.f0(a930.G(drsVar), null, null, new yz0(drsVar, str3, str4, str5, null, (byte) 24), 3);
                            obj2 = grs.a;
                        }
                    } while (!e6xVar.k(value2, obj2));
                } else {
                    byte b3 = 26;
                    if (yqsVar.equals(vqs.a)) {
                        sy0 sy0Var2 = nqs.b.a;
                        if (sy0Var2 != null) {
                            hz0Var2.b(sy0Var2);
                        }
                        ln1.f0(a930.G(drsVar), null, null, new riq(drsVar, new zqs(R.string.rei_membership_lookup), (Continuation) uj0Var, b3), 3);
                    } else if (yqsVar.equals(wqs.a)) {
                        ln1.f0(a930.G(drsVar), null, null, new riq(drsVar, new zqs(R.string.rei_membership_signup), (Continuation) uj0Var, b3), 3);
                    } else if (yqsVar.equals(sqs.a)) {
                        ln1.f0(a930.G(drsVar), null, null, new riq(drsVar, ars.a, (Continuation) uj0Var, b3), 3);
                    } else if (yqsVar.equals(uqs.a)) {
                        do {
                            value = e6xVar.getValue();
                        } while (!e6xVar.k(value, ersVar));
                    } else {
                        if (!yqsVar.equals(xqs.a)) {
                            k530.a();
                            return null;
                        }
                        sy0 sy0Var3 = lqs.b.a;
                        if (sy0Var3 != null) {
                            hz0Var2.b(sy0Var3);
                        }
                    }
                }
                return Unit.a;
            case 7:
                x20 x20Var = (x20) obj;
                x20Var.getClass();
                return ((h1e) this.receiver).a(x20Var);
            case 8:
                ((q3c) this.receiver).h7(((Number) obj).intValue());
                return Unit.a;
            case 9:
                String str6 = (String) obj;
                str6.getClass();
                ((c) this.receiver).F6(str6);
                return Unit.a;
            case 10:
                long jLongValue = ((Number) obj).longValue();
                ld8 ld8Var = (ld8) this.receiver;
                synchronized (ld8Var) {
                    ld8Var.i(jLongValue, "events");
                }
                return Unit.a;
            case 11:
                long jLongValue2 = ((Number) obj).longValue();
                ld8 ld8Var2 = (ld8) this.receiver;
                synchronized (ld8Var2) {
                    ld8Var2.i(jLongValue2, "identifys");
                }
                return Unit.a;
            case 12:
                long jLongValue3 = ((Number) obj).longValue();
                ld8 ld8Var3 = (ld8) this.receiver;
                synchronized (ld8Var3) {
                    if (ld8Var3.e >= 4) {
                        ld8Var3.i(jLongValue3, "identify_interceptor");
                    }
                }
                return Unit.a;
            case 13:
                List list5 = (List) obj;
                list5.getClass();
                h5t h5tVar = (h5t) this.receiver;
                h5tVar.getClass();
                b6x b6xVar = h5tVar.c;
                e6x e6xVar2 = b6xVar.c;
                do {
                    value3 = e6xVar2.getValue();
                    i5tVar = (i5t) b6xVar.U4();
                    i5tVar.getClass();
                } while (!e6xVar2.k(value3, i5t.c(i5tVar, 0L, null, null, isg.d0(list5), false, 23)));
                return Unit.a;
            case 14:
                String str7 = (String) obj;
                str7.getClass();
                hb30 hb30Var = (hb30) this.receiver;
                hb30Var.getClass();
                b6x b6xVar2 = hb30Var.c;
                b6xVar2.getClass();
                e6x e6xVar3 = b6xVar2.c;
                do {
                    value4 = e6xVar3.getValue();
                    ((ib30) b6xVar2.U4()).getClass();
                    kdw kdwVar = hb30Var.e;
                    ib30 ib30Var = (ib30) b6xVar2.U4();
                    kdwVar.getClass();
                    ib30Var.getClass();
                } while (!e6xVar3.k(value4, new ib30(str7)));
                return Unit.a;
            case 15:
                rkt rktVar = (rkt) obj;
                rktVar.getClass();
                ((nrt) this.receiver).G6(rktVar);
                return Unit.a;
            case 16:
                ift iftVar = (ift) obj;
                iftVar.getClass();
                ((nrt) this.receiver).F6(iftVar);
                return Unit.a;
            case 17:
                m7q m7qVar = (m7q) obj;
                m7qVar.getClass();
                ((a8q) this.receiver).D6(m7qVar);
                return Unit.a;
            case 18:
                hpd hpdVar = (hpd) obj;
                hpdVar.getClass();
                cl20 cl20Var2 = ((wlt) this.receiver).i;
                if (hpdVar instanceof gpd) {
                    cl20Var2.b(new tlt(new ppy(hpdVar.a()), ((gpd) hpdVar).b));
                } else {
                    if (!(hpdVar instanceof fpd)) {
                        k530.a();
                        return null;
                    }
                    cl20Var2.b(new slt(new ppy(R.string.follow_status_null_state_error_snackbar)));
                }
                return Unit.a;
            case 19:
                mlt mltVar = (mlt) obj;
                mltVar.getClass();
                e000 e000Var = (e000) this.receiver;
                e000Var.getClass();
                e000Var.a.invoke(new esz(mltVar));
                return Unit.a;
            case 20:
                qot qotVar = (qot) obj;
                qotVar.getClass();
                e000 e000Var2 = (e000) this.receiver;
                e000Var2.getClass();
                stt sttVar = e000Var2.c.n;
                long j = sttVar.m;
                lbd lbdVar = sttVar.f;
                if (qotVar instanceof pot) {
                    tot totVar = ((pot) qotVar).a;
                    lbdVar.getClass();
                    totVar.getClass();
                    lbdVar.a.b(new qen(yn0.TrailDetailsReviewSearch, lbd.a(totVar), Long.valueOf(j), 1));
                } else {
                    if (!(qotVar instanceof oot)) {
                        k530.a();
                        return null;
                    }
                    oot ootVar = (oot) qotVar;
                    sot sotVar = ootVar.a;
                    tot totVar2 = ootVar.b;
                    lbdVar.getClass();
                    sotVar.getClass();
                    totVar2.getClass();
                    hz0 hz0Var3 = lbdVar.a;
                    yn0 yn0Var = yn0.TrailDetailsReviewSearch;
                    int i = rot.b[sotVar.ordinal()];
                    if (i == 1) {
                        wn0Var = wn0.Retry;
                    } else if (i == 2) {
                        wn0Var = wn0.ClearSearch;
                    } else {
                        if (i != 3) {
                            k530.a();
                            return null;
                        }
                        wn0Var = wn0.ClearFilter;
                    }
                    hz0Var3.b(new fen(wn0Var, yn0Var, lbd.a(totVar2), Long.valueOf(j), 1));
                }
                return Unit.a;
            case 21:
                String str8 = (String) obj;
                str8.getClass();
                ((lf7) this.receiver).Q1(str8);
                return Unit.a;
            case 22:
                rau rauVar = (rau) obj;
                rauVar.getClass();
                ((lf7) this.receiver).f(rauVar);
                return Unit.a;
            case 23:
                rau rauVar2 = (rau) obj;
                rauVar2.getClass();
                ((lf7) this.receiver).f(rauVar2);
                return Unit.a;
            case 24:
                rau rauVar3 = (rau) obj;
                rauVar3.getClass();
                ((lf7) this.receiver).f(rauVar3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                long j2 = ((l220) obj).a;
                xcj xcjVar = ((SaveToListBottomSheetFragment) this.receiver).x;
                if (xcjVar != null) {
                    xcj.f(xcjVar, j2, f6l.AddingNonPublicContentToListModal);
                    return Unit.a;
                }
                Intrinsics.l("logCollabListModalAnalytics");
                throw null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((SavedActivity) this.receiver).U(((Boolean) obj).booleanValue());
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                long j3 = ((v30) obj).a;
                imi imiVar = (imi) this.receiver;
                imiVar.g.b.l().b(new chz(ov0.SavedTab, ae0.SavedTabRecentlyViewedList, null, null, null, null, am0.Saved, null, null, cv0.Card, String.valueOf(j3), 1703673));
                SavedActivity savedActivity = ((imu) imiVar.f).a;
                Intent intent = new Intent(savedActivity, (Class<?>) TrailDetailsActivity.class);
                intent.putExtra("TRAIL_REMOTE_ID", j3);
                intent.putExtra("TRAIL_ACTION", (Parcelable) null);
                intent.putExtra("SHOW_CLOSE_NAV_ID", false);
                intent.putExtra("TOOLTIP_ID", (String) null);
                savedActivity.startActivity(intent);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                String str9 = (String) obj;
                str9.getClass();
                e6x e6xVar4 = ((epu) ((iou) this.receiver)).g;
                do {
                    value5 = e6xVar4.getValue();
                } while (!e6xVar4.k(value5, jpu.a((jpu) value5, str9, null, 5)));
                return Unit.a;
            default:
                wo9 wo9Var = (wo9) obj;
                wo9Var.getClass();
                osu osuVar = (osu) ((pqu) this.receiver);
                osuVar.getClass();
                b6x b6xVar3 = osuVar.c;
                b6xVar3.getClass();
                e6x e6xVar5 = b6xVar3.c;
                do {
                    value6 = e6xVar5.getValue();
                    tsuVar = (tsu) b6xVar3.U4();
                    tsuVar.getClass();
                    osuVar.h.getClass();
                } while (!e6xVar5.k(value6, usu.c(tsuVar)));
                if (wo9Var == wo9.Closest) {
                    ln1.f0(a930.G(osuVar), null, null, new gmq((Object) osuVar, (Object) wo9Var, (Continuation) uj0Var, (byte) 27), 3);
                } else {
                    e6x e6xVar6 = osuVar.q;
                    e6xVar6.getClass();
                    e6xVar6.m(null, wo9Var);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sfs(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfs(SaveToListBottomSheetFragment saveToListBottomSheetFragment) {
        super(1, saveToListBottomSheetFragment, SaveToListBottomSheetFragment.class, "onListItemPrivateAcceptClicked", "onListItemPrivateAcceptClicked-10hbPXQ(J)V", 0);
        this.b = (byte) 25;
    }
}
