package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.c;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import com.qazaqtour.infra.map.data.offline.usecase.NoConnectionException;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lqw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lqw(lqw lqwVar, ylx ylxVar) {
        this.b = (byte) 12;
        this.c = lqwVar;
    }

    /* JADX WARN: Code duplicated, block: B:181:0x04a2  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        uyb uybVar;
        long j;
        of0 of0Var;
        String str;
        qc0 pc0Var;
        String strC;
        of0 of0Var2;
        String strC2;
        String strC3;
        Activity activity;
        ba00 ba00VarK0;
        p900 p900Var;
        cpy bpyVar;
        wvz wvzVar;
        bpy bpyVar2;
        byte b = this.b;
        byte b2 = 3;
        byte b3 = 2;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((nqw) obj2).setValue(obj);
                return Unit.a;
            case 1:
                ((r8i) obj).getClass();
                ((y0x) obj2).E6();
                return new ql((byte) 6);
            case 2:
                k0x k0xVar = (k0x) obj2;
                q0x q0xVar = (q0x) obj;
                q0xVar.getClass();
                boolean z = k0xVar.e;
                n6p n6pVar = k0xVar.c;
                String str2 = k0xVar.b;
                if (z) {
                    uybVar = new uyb(k0xVar.a, n6pVar, dpy.f(str2), (cpy) new bpy(R.string.parks_passport_stamp_book_explore_the_park_sheet_message_stamp_earned), true, (oh3) nh3.a, 64);
                } else {
                    if (z) {
                        k530.a();
                        return null;
                    }
                    uybVar = new uyb(k0xVar.a, n6pVar, dpy.f(str2), (cpy) new bpy(R.string.parks_passport_stamp_book_explore_the_park_sheet_message_stamp_not_earned_collect_enabled), false, (oh3) mh3.a, 64);
                }
                return q0x.a(q0xVar, null, true, uybVar, false, 9);
            case 3:
                StartActivity startActivity = (StartActivity) obj2;
                Throwable th = (Throwable) obj;
                y.b("StartActivity", "Error resuming mapbox downloads", th);
                if (!(th instanceof NoConnectionException)) {
                    hz0 hz0Var = startActivity.w;
                    if (hz0Var == null) {
                        Intrinsics.l("analyticsLogger");
                        throw null;
                    }
                    String message = th.getMessage();
                    if (message == null) {
                        message = th.toString();
                    }
                    hz0Var.b(new k1k(null, message, "reconciliation_error", null, null, null, null, "StartActivity"));
                }
                return Unit.a;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                return new Pair(str3, (t3x) obj2);
            case 5:
                Pair pair = (Pair) obj;
                pair.getClass();
                return new t3x(pair, (Pair) obj2);
            case 6:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((nqw) ((qbx) obj2).f).setValue(bool);
                return Unit.a;
            case 7:
                khx khxVar = (khx) obj2;
                String str4 = (String) obj;
                str4.getClass();
                hjc hjcVar = new hjc(str4, khxVar.e.c);
                ijc ijcVar = khxVar.f.g;
                a aVar = khxVar.g;
                if (aVar instanceof a.c) {
                    d0a d0aVarG = oy2.G(hjcVar);
                    j = 0;
                    pc0Var = new oc0((d0aVarG == null || (strC3 = d0aVarG.c("data-id")) == null) ? 0L : Long.parseLong(strC3), khxVar.h, mf0.Trail);
                    str = LinkHeader.Parameters.Rel;
                } else {
                    j = 0;
                    int i = khxVar.h;
                    long j2 = khxVar.c;
                    d0a d0aVarG2 = oy2.G(hjcVar);
                    if (d0aVarG2 == null || (strC = d0aVarG2.c(LinkHeader.Parameters.Rel)) == null) {
                        of0Var = null;
                    } else {
                        int iHashCode = strC.hashCode();
                        if (iHashCode != -1784475510) {
                            if (iHashCode != 523472794) {
                                if (iHashCode == 1114799355 && strC.equals("qazaqtour:activity")) {
                                    of0Var2 = of0.Activity;
                                } else {
                                    of0Var2 = of0.Unknown;
                                }
                            } else if (strC.equals("qazaqtour:trail")) {
                                of0Var2 = of0.Trail;
                            } else {
                                of0Var2 = of0.Unknown;
                            }
                        } else if (strC.equals("qazaqtour:list")) {
                            of0Var2 = of0.List;
                        } else {
                            of0Var2 = of0.Unknown;
                        }
                        of0Var = of0Var2;
                    }
                    af0 af0Var = af0.Unknown;
                    Long lValueOf = Long.valueOf(j2);
                    str = LinkHeader.Parameters.Rel;
                    pc0Var = new pc0(lValueOf, i, aVar, af0Var, of0Var, true);
                }
                sb60 sb60Var = (sb60) ijcVar.b;
                try {
                    d0a d0aVarG3 = oy2.G(hjcVar);
                    String strC4 = d0aVarG3 != null ? d0aVarG3.c(str) : null;
                    Long lValueOf2 = (d0aVarG3 == null || (strC2 = d0aVarG3.c("data-id")) == null) ? null : Long.valueOf(Long.parseLong(strC2));
                    if (lValueOf2 != null && lValueOf2.longValue() > j) {
                        ((wic) ijcVar.c).b(pc0Var);
                        if (strC4 != null) {
                            int iHashCode2 = strC4.hashCode();
                            if (iHashCode2 != -1784475510) {
                                if (iHashCode2 != 523472794) {
                                    if (iHashCode2 == 1114799355 && strC4.equals("qazaqtour:activity")) {
                                        prj.f((prj) sb60Var.d, new yrj(lValueOf2.longValue(), j), false, 6);
                                    }
                                } else if (strC4.equals("qazaqtour:trail")) {
                                    ygz.v((ygz) sb60Var.e, new y60(0L, lValueOf2.longValue(), new x60(null, null), 0L), null, 6);
                                }
                            } else if (strC4.equals("qazaqtour:list")) {
                                ut3.l0(ln1.D0(ln1.R(((jpi) ((jjc) sb60Var.f)).m0(lValueOf2.longValue())), "FeedDeepLinkNavigator", null, null, new oq9((Object) sb60Var, (byte) 24), 6), (Fragment) sb60Var.c);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    y.b("FeedDeepLinkListener", String.valueOf(th2.getMessage()), th2);
                }
                return Unit.a;
            case 8:
                return new mug(((long) gmk.b(((Number) ((ci9) obj2).e.getValue()).floatValue())) << 32);
            case 9:
                kvw kvwVar = ((laz) obj2).d;
                wyx.a.getClass();
                String str5 = w2l.s;
                tfj.k(kvwVar, "NoFile-SyncOrchestrationService", "Error processing sync", (Throwable) obj, null, null, 24);
                return whn.b;
            case 10:
                Drawable drawable = (Drawable) obj2;
                yr9 yr9Var = (yr9) obj;
                k74 k74VarK = yr9Var.B0().k();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (yr9Var.e() >> 32)), (int) Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)));
                drawable.draw(e31.b(k74VarK));
                return Unit.a;
            case 11:
                ((Function1) obj).invoke((bjy) obj2);
                return Unit.a;
            case 12:
                lqw lqwVar = (lqw) obj2;
                fr00 fr00Var = (fr00) obj;
                if (fr00Var instanceof zt) {
                    lqwVar.invoke(((zt) fr00Var).p);
                    return Boolean.TRUE;
                }
                k530.f("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 13:
                fly flyVar = (fly) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                float fA = flyVar.a() + fFloatValue;
                fqw fqwVar = flyVar.b;
                if (fA > fqwVar.g()) {
                    fFloatValue = fqwVar.g() - flyVar.a();
                } else if (fA < 0.0f) {
                    fFloatValue = -flyVar.a();
                }
                flyVar.a.h(flyVar.a() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 14:
                ThirdPartyReviewsFragment thirdPartyReviewsFragment = (ThirdPartyReviewsFragment) obj2;
                Throwable th3 = (Throwable) obj;
                w5u w5uVar = ThirdPartyReviewsFragment.t;
                th3.getClass();
                if (th3 instanceof l520) {
                    return (oen) thirdPartyReviewsFragment.p.getValue();
                }
                return th3 instanceof IOException ? (ien) thirdPartyReviewsFragment.r.getValue() : (ien) thirdPartyReviewsFragment.q.getValue();
            case 15:
                List list = (List) obj;
                list.getClass();
                return new de5(new rw7((qty) obj2, list, b2), b3);
            case 16:
                ((gj9) obj).getClass();
                return new ik((al5) obj2, (byte) 26);
            case 17:
                e6x e6xVar = ((a8z) obj2).l;
                e6xVar.getClass();
                e6xVar.m(null, p7z.a);
                return Unit.a;
            case 18:
                zgz zgzVar = (zgz) obj2;
                if (((Boolean) obj).booleanValue() && (activity = zgzVar.b) != null) {
                    gn.g(activity, mm0.ExploreCardMapThumbnail, null, null, SyslogConstants.LOG_CLOCK);
                }
                return Unit.a;
            case 19:
                bhz bhzVar = (bhz) obj2;
                if (((Boolean) obj).booleanValue()) {
                    gn.g(bhzVar.a, mm0.ExploreCardMapThumbnail, null, null, SyslogConstants.LOG_CLOCK);
                }
                return Unit.a;
            case 20:
                n0g n0gVar = (n0g) obj2;
                int iIntValue = ((Integer) obj).intValue();
                if (n0gVar != null) {
                    n0gVar.a(iIntValue);
                }
                return Unit.a;
            case 21:
                TrailDetailsActivity trailDetailsActivity = (TrailDetailsActivity) obj2;
                qn10 qn10Var = (qn10) obj;
                int i2 = TrailDetailsActivity.I;
                qn10Var.getClass();
                if (qn10Var instanceof ln10) {
                    lce lceVar = trailDetailsActivity.x;
                    if (lceVar == null) {
                        Intrinsics.l("galleryEventBridge");
                        throw null;
                    }
                    lceVar.a(jce.a, vbh.B(trailDetailsActivity.getLifecycle()));
                }
                return Unit.a;
            case 22:
                fvz fvzVar = (fvz) obj2;
                ((da00) obj).getClass();
                List<s900> list2 = fvzVar.k;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (s900 s900Var : list2) {
                    a9g a9gVar = a9g.b;
                    c9g c9gVar = c9g.b;
                    if (s900Var != null) {
                        r900 r900Var = s900Var.a;
                        x8g x8gVarL0 = waj.l0(r900Var);
                        int i3 = ea00.a[r900Var.ordinal()];
                        p900Var = new p900(x8gVarL0, (i3 == 8 || i3 == 27) ? a9gVar : c9gVar, new apy(s900Var.b), new woy(s900Var.c), waj.k0(r900Var, s900Var.d, fvzVar.j), false);
                    } else {
                        r900 r900Var2 = r900.InfoPermitRequired;
                        x8g x8gVarL1 = waj.l0(r900Var2);
                        int i4 = ea00.a[r900Var2.ordinal()];
                        e9g e9gVar = (i4 == 8 || i4 == 27) ? a9gVar : c9gVar;
                        bpy bpyVar3 = new bpy(R.string.permit_required_title);
                        bpy bpyVar4 = new bpy(R.string.permit_required_subtitle);
                        int i5 = wuz.a[((vuz) fvzVar.h.b.getValue()).ordinal()];
                        if (i5 == 1) {
                            ba00VarK0 = aa00.a;
                        } else if (i5 == 2) {
                            ba00VarK0 = z900.a;
                        } else {
                            if (i5 != 3 && i5 != 4) {
                                k530.a();
                                return null;
                            }
                            ba00VarK0 = waj.k0(r900Var2, null, null);
                        }
                        p900Var = new p900(x8gVarL1, e9gVar, bpyVar3, bpyVar4, ba00VarK0, true);
                    }
                    arrayList.add(p900Var);
                }
                return new da00(arrayList);
            case 23:
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                i1e i1eVar = ((yvz) obj2).e;
                cpy cpyVarM = qri.M(y20Var, new ylx(1, i1eVar, i1e.class, "getPricingText", "getPricingText(Lcom/qazaqtour/infra/purchases/domain/subscription/QazaqTourSubscription$TrialOffer;)Lcom/qazaqtour/denali/core/resourceful/TextUnresolved;", 0, (byte) 21));
                boolean z2 = y20Var instanceof x20;
                if (z2 || (y20Var instanceof e20)) {
                    bpyVar = sz6.a(y20Var);
                } else {
                    if (!(y20Var instanceof u20)) {
                        k530.a();
                        return null;
                    }
                    bpyVar = new bpy(R.string.continue_cta);
                }
                cpy cpyVar = bpyVar;
                if (z2) {
                    x20 x20Var = (x20) y20Var;
                    i1eVar.getClass();
                    tfj.i(i1eVar.a, "FreeTrialCopyEngine.GetTdpInlineUpsellText", "Getting copy for " + x20Var, null, 12);
                    a20 a20Var = x20Var.c.a;
                    if (coi.v(1, a20Var)) {
                        bpyVar2 = new bpy(R.string.mod_upsell_title_free_trial7_offer);
                    } else if (coi.v(2, a20Var)) {
                        bpyVar2 = new bpy(R.string.mod_upsell_title_free_trial14_offer);
                    } else {
                        bpyVar2 = yqk.s(a20Var, new t10(1)) ? new bpy(R.string.mod_upsell_title_free_trial1m_offer) : new bpy(R.string.mod_upsell_title_free_trial7_offer);
                    }
                    wvzVar = new wvz(bpyVar2, cpyVar, cpyVarM, new e5w(i1eVar.b.a(x20Var), mnx.INSTANCE), null, 16);
                } else if (y20Var instanceof u20) {
                    wvzVar = new wvz(new bpy(R.string.tdp_upsell_headline_variant_a), cpyVar, cpyVarM, null, null, 24);
                } else {
                    if (!(y20Var instanceof e20)) {
                        k530.a();
                        return null;
                    }
                    wvzVar = new wvz(new uoy(R.string.spotlight_upsell_offline_maps_generics_discount_title, new apy(mri.J((e20) y20Var, false))), cpyVar, cpyVarM, null, new c5w(new bpy(R.string.spotlight_upsell_offline_maps_discount_eyebrow_label)), 8);
                }
                return wvzVar;
            case 24:
                ((d000) obj2).a(new xpz(((Boolean) obj).booleanValue()));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Float.valueOf(((Float) obj).floatValue() * ((ivz) obj2).c);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                List list3 = (List) obj;
                dbu dbuVar = TrailDetailsRecordingListFragment.H;
                list3.getClass();
                e6x e6xVar2 = ((TrailDetailsRecordingListFragment) obj2).D;
                e6xVar2.getClass();
                e6xVar2.m(null, list3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Integer num = (Integer) obj;
                num.getClass();
                ((v93) obj2).g(num);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                fjz fjzVar = (fjz) obj;
                fjzVar.getClass();
                t60 t60Var = ((x200) obj2).b;
                c adapter = fjzVar.b.getAdapter();
                adapter.getClass();
                rgz rgzVar = (rgz) adapter;
                t60 t60Var2 = rgzVar.o;
                boolean zEquals = (t60Var2 != null ? t60Var2.f : 0).equals(t60Var.f);
                rgzVar.o = t60Var;
                if (!zEquals) {
                    ArrayList arrayList2 = rgzVar.n;
                    arrayList2.clear();
                    Iterator it = rgzVar.l.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((pgz) it.next());
                    }
                    rgzVar.notifyDataSetChanged();
                }
                return Unit.a;
            default:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(((y5u) obj2).c);
                return Unit.a;
        }
    }

    public /* synthetic */ lqw(vyx vyxVar, laz lazVar) {
        this.b = (byte) 9;
        this.c = lazVar;
    }

    public /* synthetic */ lqw(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
