package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.map.RecordingTrailSubmitDialogFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.referral.howitworks.ReferralHowItWorksFragment;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.seemoreview.SeeMoreView;
import com.alltrails.tagcloud.TagCloud;
import com.google.android.material.textfield.TextInputEditText;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class edq implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ edq(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Object value;
        f45 f45VarB6;
        pd00 trailPhoto;
        byte b = this.b;
        Continuation continuation = null;
        byte b2 = 6;
        byte b3 = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                fdq fdqVar = (fdq) obj;
                tcn tcnVar = fdqVar.f;
                rcn rcnVar = tcnVar.c;
                qig qigVar = fdqVar.e;
                rcnVar.a(qigVar);
                k3l k3lVar = tcnVar.b;
                t7n t7nVar = qigVar.b;
                boolean z = t7nVar instanceof r7n;
                Continuation continuation2 = null;
                r7n r7nVar = z ? (r7n) t7nVar : null;
                if (r7nVar != null) {
                    if (r7nVar instanceof o7n) {
                        ((b55) ((lnc) k3lVar.c)).e();
                    } else if (r7nVar instanceof l7n) {
                        Long lG = ((l7n) r7nVar).g();
                        if (lG != null) {
                            ((b55) ((lnc) k3lVar.c)).a.D(lG.longValue(), null);
                        }
                    } else if (r7nVar instanceof n7n) {
                        Long lG2 = ((n7n) r7nVar).g();
                        if (lG2 != null) {
                            ((b55) ((lnc) k3lVar.c)).a.D(lG2.longValue(), null);
                        }
                    } else if (r7nVar instanceof k7n) {
                        ((b55) ((lnc) k3lVar.c)).a.D(((k7n) r7nVar).i.getRemoteId(), null);
                    } else if (r7nVar instanceof g7n) {
                        g7n g7nVar = (g7n) r7nVar;
                        i7n i7nVar = g7nVar.k;
                        if (i7nVar != null) {
                            ((b55) ((lnc) k3lVar.c)).h(new ydw(null, false, new vyu(g7nVar.b), i7nVar.a));
                        } else {
                            y.a("NotificationRowGroupieItem", "Unable to navigate to commented post, no link is available.");
                        }
                    } else {
                        if (!(r7nVar instanceof h7n)) {
                            k530.a();
                            return;
                        }
                        i7n i7nVar2 = ((h7n) r7nVar).j;
                        if (i7nVar2 != null) {
                            k3lVar.v(i7nVar2.a);
                        } else {
                            y.a("NotificationRowGroupieItem", "Unable to navigate to liked post, no link is available.");
                        }
                    }
                }
                r7n r7nVar2 = z ? (r7n) t7nVar : null;
                if (r7nVar2 != null) {
                    if ((r7nVar2 instanceof o7n) || (r7nVar2 instanceof l7n) || (r7nVar2 instanceof n7n) || (r7nVar2 instanceof g7n) || (r7nVar2 instanceof h7n)) {
                        NotificationsInboxFragment notificationsInboxFragment = (NotificationsInboxFragment) k3lVar.e;
                        notificationsInboxFragment.getClass();
                        hdn hdnVarA0 = notificationsInboxFragment.a0();
                        r7n r7nVarR = iym.r(t7nVar);
                        if (r7nVarR == null || qigVar.e) {
                            return;
                        }
                        ln1.f0(a930.G(hdnVarA0), null, null, new qcm((Object) hdnVarA0, (Object) qigVar, (Object) r7nVarR, continuation2, (byte) 12), 3);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                f04 f04Var = (f04) obj;
                if (f04Var.b) {
                    ((zgq) f04Var.e).c.invoke();
                } else {
                    ((zgq) f04Var.f).c.invoke();
                }
                f04Var.e(!f04Var.b);
                return;
            case 2:
                kiq kiqVar = (kiq) obj;
                kiqVar.o(!kiqVar.P1);
                return;
            case 3:
                kiq kiqVar2 = ((aiq) obj).e;
                zhq zhqVar = kiqVar2.O1;
                if (zhqVar == null || !((m2b) zhqVar).u(29)) {
                    return;
                }
                yez yezVarT = ((m2b) kiqVar2.O1).t();
                zhq zhqVar2 = kiqVar2.O1;
                String str = va20.a;
                yr8 yr8Var = (yr8) yezVarT;
                yr8Var.getClass();
                xr8 xr8Var = new xr8(yr8Var);
                xr8Var.b(1);
                xr8Var.i(1, false);
                ((m2b) zhqVar2).O(xr8Var.a());
                kiqVar2.n.c[1] = kiqVar2.getResources().getString(R.string.exo_track_selection_auto);
                kiqVar2.s.dismiss();
                return;
            case 4:
                fiq fiqVar = (fiq) obj;
                kiq kiqVar3 = fiqVar.d;
                int bindingAdapterPosition = fiqVar.getBindingAdapterPosition();
                float[] fArr = kiq.f2;
                View view2 = kiqVar3.H;
                if (bindingAdapterPosition == 0) {
                    diq diqVar = kiqVar3.o;
                    view2.getClass();
                    kiqVar3.d(diqVar, view2);
                    return;
                } else {
                    if (bindingAdapterPosition != 1) {
                        kiqVar3.s.dismiss();
                        return;
                    }
                    aiq aiqVar = kiqVar3.q;
                    view2.getClass();
                    kiqVar3.d(aiqVar, view2);
                    return;
                }
            case 5:
                kiq kiqVar4 = ((aiq) obj).e;
                zhq zhqVar3 = kiqVar4.O1;
                if (zhqVar3 == null || !((m2b) zhqVar3).u(29)) {
                    return;
                }
                yez yezVarT2 = ((m2b) kiqVar4.O1).t();
                zhq zhqVar4 = kiqVar4.O1;
                yr8 yr8Var2 = (yr8) yezVarT2;
                yr8Var2.getClass();
                xr8 xr8Var2 = new xr8(yr8Var2);
                xr8Var2.b(3);
                xr8Var2.d();
                xr8Var2.f();
                xr8Var2.h();
                ((m2b) zhqVar4).O(xr8Var2.a());
                kiqVar4.s.dismiss();
                return;
            case 6:
                piq piqVar = (piq) obj;
                piqVar.g();
                if (view.getId() == R.id.exo_overflow_show) {
                    piqVar.r.start();
                    return;
                } else {
                    if (view.getId() == R.id.exo_overflow_hide) {
                        piqVar.s.start();
                        return;
                    }
                    return;
                }
            case 7:
                ((l6r) obj).g.invoke();
                return;
            case 8:
                r7r r7rVar = (r7r) obj;
                r7rVar.g.invoke(r7rVar.e.e);
                return;
            case 9:
                ((o7r) obj).u.callOnClick();
                return;
            case 10:
                g9r g9rVar = (g9r) obj;
                g9rVar.g.invoke(g9rVar.e.c);
                return;
            case 11:
                Dialog dialog = ((RecentReviewsDialogFragment) obj).m;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            case 12:
                ((RecordingTelemetryFragment) obj).V(false, false);
                return;
            case 13:
                ((RecordingTrailSubmitDialogFragment) obj).V(false, false);
                return;
            case 14:
                mr5 mr5Var = ReferralHowItWorksFragment.j;
                ums umsVar = (ums) ((ReferralHowItWorksFragment) obj).h.getValue();
                yj0 yj0Var = yj0.HowItWorks;
                yj0Var.getClass();
                d0e d0eVar = umsVar.c;
                cl20 cl20Var = d0eVar.d;
                ((tms) d0eVar.c).getClass();
                tms tmsVar = umsVar.f;
                String str2 = umsVar.B6().c;
                tmsVar.getClass();
                cl20Var.b(new sms(tmsVar.g, str2, false, yj0Var));
                return;
            case 15:
                ((m4v) obj).c.invoke();
                return;
            case 16:
                SeeMoreView seeMoreView = (SeeMoreView) obj;
                seeMoreView.setExpanded(!seeMoreView.t);
                seeMoreView.p();
                seeMoreView.A.g(Boolean.TRUE);
                return;
            case 17:
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) obj;
                usu usuVar = SingleCommunityFeedPostFragment.D;
                String strValueOf = String.valueOf(singleCommunityFeedPostFragment.c0().u.getText());
                la5 la5VarD0 = singleCommunityFeedPostFragment.d0();
                b6x b6xVar = la5VarD0.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((f45) b6xVar.U4()).getClass();
                    chg chgVar = la5VarD0.e;
                    f45VarB6 = la5VarD0.U4();
                    chgVar.getClass();
                } while (!e6xVar.k(value, chg.J(f45VarB6, true)));
                ln1.f0(a930.G(la5VarD0), null, null, new le3((Object) strValueOf, (Object) la5VarD0, continuation, (byte) 18), 3);
                return;
            case 18:
                TagCloud.c((TagCloud) obj, view);
                return;
            case 19:
                q activity = ((dbz) obj).c.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 20:
                TrackingSaveTrailSelectionListActivity trackingSaveTrailSelectionListActivity = ((TrackingSaveTrailSelectionListFragment) obj).r;
                if (trackingSaveTrailSelectionListActivity != null) {
                    trackingSaveTrailSelectionListActivity.setResult(1);
                    trackingSaveTrailSelectionListActivity.finish();
                    return;
                }
                return;
            case 21:
                TrailPhotoEditFragment trailPhotoEditFragment = (TrailPhotoEditFragment) obj;
                pd00 pd00Var = trailPhotoEditFragment.f;
                if (pd00Var != null && !pd00Var.equals(pd00.NONE)) {
                    pd00 pd00Var2 = trailPhotoEditFragment.f;
                    if (pd00Var2 != null) {
                        yxd yxdVar = trailPhotoEditFragment.l;
                        if (yxdVar == null) {
                            Intrinsics.l("binding");
                            throw null;
                        }
                        pd00Var2.setTitle(String.valueOf(((TextInputEditText) yxdVar.e).getText()));
                    }
                    pd00 pd00Var3 = trailPhotoEditFragment.f;
                    if (pd00Var3 != null) {
                        pd00Var3.setMarkedForSync(true);
                    }
                    pd00 pd00Var4 = trailPhotoEditFragment.f;
                    if (pd00Var4 != null) {
                        Bundle arguments = trailPhotoEditFragment.getArguments();
                        if (arguments != null) {
                            arguments.getLong("TRAIL_PHOTO_LOCAL_ID", 0L);
                        }
                        de00 de00Var = trailPhotoEditFragment.h;
                        if (de00Var != null) {
                            de00Var.c(pd00Var4, false).E(tvu.a).w(tvu.e).b(new vnh(new sni(new j900(b2), (byte) 1), new qbz(new j900((byte) 7), (byte) 4), new fm2(trailPhotoEditFragment, HttpConstants.CR)));
                            return;
                        } else {
                            Intrinsics.l("trailPhotoRepository");
                            throw null;
                        }
                    }
                    return;
                }
                a8k a8kVar = trailPhotoEditFragment.g;
                if (a8kVar == null || a8kVar.equals(a8k.NONE)) {
                    return;
                }
                a8k a8kVar2 = trailPhotoEditFragment.g;
                if (a8kVar2 != null && (trailPhoto = a8kVar2.getTrailPhoto()) != null) {
                    yxd yxdVar2 = trailPhotoEditFragment.l;
                    if (yxdVar2 == null) {
                        Intrinsics.l("binding");
                        throw null;
                    }
                    trailPhoto.setTitle(String.valueOf(((TextInputEditText) yxdVar2.e).getText()));
                }
                a8k a8kVar3 = trailPhotoEditFragment.g;
                if (a8kVar3 != null) {
                    a8kVar3.setMarkedForSync(true);
                }
                t8k t8kVar = trailPhotoEditFragment.i;
                if (t8kVar == null) {
                    Intrinsics.l("mapPhotoWorker");
                    throw null;
                }
                yd5 yd5VarH0 = cn1.h0(ln1.S(new rew(new qoi(t8kVar, trailPhotoEditFragment.g, (byte) 8), b3)), bro.o, new vd00(trailPhotoEditFragment, (byte) 2));
                al5 al5VarW = trailPhotoEditFragment.W();
                al5VarW.getClass();
                al5VarW.a(yd5VarH0);
                return;
            case 22:
                kmu kmuVar = UserDetailsFragment.z;
                x73 x73Var = ((xu5) obj).d;
                view.getClass();
                x73Var.onClick(view);
                return;
            case 23:
                u420 u420Var = (u420) obj;
                if (!u420Var.e.b) {
                    view.getClass();
                    evg.U(view, 0, new gc10(u420Var, b2));
                    return;
                }
                PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
                final qnt qntVar = u420Var.h;
                final pjt pjtVar = u420Var.f;
                emt emtVar = u420Var.e;
                final cot cotVar = emtVar.a;
                boolean z2 = emtVar.k instanceof tpt;
                popupMenu.inflate(R.menu.trail_review_item_popup_menu);
                popupMenu.getMenu().findItem(R.id.review_item_edit).setVisible(z2);
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: w420
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        int itemId = menuItem.getItemId();
                        qnt qntVar2 = qntVar;
                        cot cotVar2 = cotVar;
                        if (itemId == R.id.review_item_delete) {
                            qntVar2.w3(cotVar2);
                            return true;
                        }
                        if (itemId != R.id.review_item_edit) {
                            return false;
                        }
                        qntVar2.B1(cotVar2.e, cotVar2.b, cotVar2.a, pjtVar);
                        return true;
                    }
                });
                popupMenu.show();
                return;
            case 24:
                ((Function1) obj).invoke(view);
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((er20) obj).b.b.invoke();
                return;
            default:
                ((m030) obj).cancel();
                return;
        }
    }
}
