package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.homepage.b;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.map.RecordingTrailSubmitDialogFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.shared.tooltips.domain.Tooltip;
import com.braze.models.cards.BannerImageCard;
import com.braze.models.cards.CaptionedImageCard;
import com.braze.models.cards.ShortNewsCard;
import com.braze.models.cards.TextAnnouncementCard;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.braze.ui.widget.BannerImageCardView;
import com.braze.ui.widget.CaptionedImageCardView;
import com.braze.ui.widget.ShortNewsCardView;
import com.braze.ui.widget.TextAnnouncementCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mapbox.maps.IndoorFloor;
import com.mapbox.maps.IndoorManager;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eu implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eu(List list, iu iuVar) {
        this.b = (byte) 1;
        this.d = list;
        this.c = iuVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v20 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        byte b = this.b;
        lr10 lr10Var = 0;
        Object obj = null;
        a8k a8kVar = null;
        Object obj2 = null;
        a8k a8kVar2 = null;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((cu) ((iu) obj4).a).b((SaveToListItem) obj3);
                return;
            case 1:
                j020 j020Var = (j020) CollectionsKt.U((List) obj3);
                ((cu) ((iu) obj4).a).a(j020Var.e(), j020Var.b());
                return;
            case 2:
                ((BannerImageCardView) obj4).lambda$onSetCard$0((BannerImageCard) obj3, view);
                return;
            case 3:
                ((CaptionedImageCardView) obj4).lambda$onSetCard$0((CaptionedImageCard) obj3, view);
                return;
            case 4:
                MaterialTimePicker materialTimePicker = (MaterialTimePicker) obj3;
                LocalTime localTimeOf = LocalTime.of(materialTimePicker.c0(), materialTimePicker.d0());
                localTimeOf.getClass();
                ((Function1) obj4).invoke(new ns6(localTimeOf));
                return;
            case 5:
                view.performHapticFeedback(1);
                ((pkc) obj4).g.f(((idg) obj3).b, null, false);
                return;
            case 6:
                HomepageFragment homepageFragment = (HomepageFragment) obj4;
                HomepageState homepageState = (HomepageState) obj3;
                c56 c56Var = HomepageFragment.G;
                c cVarD0 = homepageFragment.d0();
                homepageState.getClass();
                ln1.f0(a930.G(cVarD0), null, null, new b(cVarD0, homepageState, null), 3);
                ((q5z) homepageFragment.B.getValue()).E6(a.c(Tooltip.ExploreList.MapCta.INSTANCE));
                return;
            case 7:
                InAppMessageFullView.m84resetMessageMargins$lambda2$lambda1((InAppMessageFullView) obj4, (View) obj3, view);
                return;
            case 8:
                ckg ckgVar = (ckg) obj4;
                IndoorFloor indoorFloor = (IndoorFloor) obj3;
                yjg yjgVar = ckgVar.h;
                if (yjgVar != null) {
                    String id = indoorFloor.getId();
                    id.getClass();
                    if (!Intrinsics.f(yjgVar.h, id)) {
                        yjgVar.h = id;
                        ckg ckgVar2 = yjgVar.c;
                        if (ckgVar2 == null) {
                            Intrinsics.l("indoorSelectorView");
                            throw null;
                        }
                        ckgVar2.c(id, yjgVar.g);
                        Iterator it = yjgVar.f.iterator();
                        while (it.hasNext()) {
                            IndoorManager indoorManager = ((xjg) it.next()).a.d;
                            if (indoorManager != null) {
                                indoorManager.selectFloor(id);
                            }
                        }
                    }
                }
                ckgVar.d(indoorFloor.getId());
                return;
            case 9:
                MaterialTimePicker materialTimePicker2 = (MaterialTimePicker) obj3;
                ((LiveShareSettingsFragment) obj4).T().B6(new hwi(materialTimePicker2.c0(), materialTimePicker2.d0()));
                return;
            case 10:
                a8k a8kVar3 = (a8k) obj3;
                ((c8k) obj4).d.w0(a8kVar3.getMapLocalId(), a8kVar3.getLocalId());
                return;
            case 11:
                y7n y7nVar = (y7n) obj4;
                qig qigVar = (qig) obj3;
                y7nVar.getClass();
                qigVar.getClass();
                k3l k3lVar = y7nVar.b.b;
                t7n t7nVar = qigVar.b;
                boolean z = t7nVar instanceof l7n;
                if ((z ? (l7n) t7nVar : null) != null) {
                    ((nu5) k3lVar.f).c4(qigVar);
                } else {
                    y.h("NotificationsActionHandler", "Can't dismiss notifications of type " + tos.a.b(qig.class).A());
                }
                if (z) {
                    int i = qigVar.a;
                    l7n l7nVar = (l7n) t7nVar;
                    mr10 mr10Var = l7nVar.i;
                    lr10Var = mr10Var instanceof lr10 ? (lr10) mr10Var : 0;
                    hr10 hr10VarI = l7nVar.i();
                    if (hr10VarI == null || lr10Var == 0) {
                        return;
                    }
                    y7nVar.a(new u8n(lr10Var.b.a, hr10VarI, i, lr10Var.e));
                    return;
                }
                return;
            case 12:
                e9q e9qVar = (e9q) obj4;
                pd00 pd00Var = (pd00) obj3;
                FrameLayout frameLayout = e9qVar.b.u;
                frameLayout.getClass();
                int visibility = frameLayout.getVisibility();
                u8k u8kVar = e9qVar.a;
                if (visibility == 0) {
                    switch (u8kVar.b) {
                        case 0:
                            ftg ftgVar = u8kVar.c;
                            List list2 = (List) ((mgl) ftgVar.f).d();
                            if (list2 != null) {
                                for (Object obj5 : list2) {
                                    pd00 trailPhoto = ((a8k) obj5).getTrailPhoto();
                                    if (trailPhoto != null ? gn1.F(trailPhoto, pd00Var) : false) {
                                        obj = obj5;
                                        a8kVar = (a8k) obj;
                                    }
                                }
                                a8kVar = (a8k) obj;
                            }
                            if (a8kVar == null || (list = (List) ((mgl) ftgVar.f).d()) == null) {
                                return;
                            }
                            com.alltrails.alltrails.ui.navigator.a aVar = ((dsm) ((ji3) u8kVar.g).c.c).h;
                            aVar.getClass();
                            aVar.L6(new ssm(list, a8kVar, aVar.p));
                            return;
                        default:
                            ykg ykgVar = ((ki3) u8kVar.g).c;
                            Object objD = ((mgl) u8kVar.c.g).d();
                            objD.getClass();
                            ykgVar.N(pd00Var, (List) objD);
                            return;
                    }
                }
                switch (u8kVar.b) {
                    case 0:
                        List list3 = (List) ((mgl) u8kVar.c.f).d();
                        if (list3 != null) {
                            for (Object obj6 : list3) {
                                pd00 trailPhoto2 = ((a8k) obj6).getTrailPhoto();
                                if (trailPhoto2 != null ? gn1.F(trailPhoto2, pd00Var) : false) {
                                    obj2 = obj6;
                                    a8kVar2 = (a8k) obj2;
                                }
                            }
                            a8kVar2 = (a8k) obj2;
                        }
                        if (a8kVar2 != null) {
                            ijc ijcVarC = u8kVar.c();
                            ((dsm) ijcVarC.b).h.B6(new zxl(a8kVar2, (String) ijcVarC.c));
                            return;
                        }
                        return;
                    default:
                        kvf kvfVar = ((ki3) u8kVar.g).b;
                        String str = (String) ((mgl) u8kVar.c.h).d();
                        if (str == null) {
                            str = "";
                        }
                        com.alltrails.alltrails.ui.navigator.a aVar2 = ((dsm) kvfVar.b).h;
                        aVar2.getClass();
                        aVar2.L6(new osm(pd00Var, str));
                        return;
                }
            case 13:
                RecordingTrailSubmitDialogFragment recordingTrailSubmitDialogFragment = (RecordingTrailSubmitDialogFragment) obj3;
                TextInputEditText textInputEditText = (TextInputEditText) ((ei) obj4).c;
                String strValueOf = String.valueOf(textInputEditText.getText());
                ijf parentFragment = recordingTrailSubmitDialogFragment.getParentFragment();
                yb00 yb00Var = parentFragment instanceof yb00 ? (yb00) parentFragment : null;
                byte b2 = 15;
                if (yb00Var != null) {
                    q activity = ((RecordingDetailFragment) yb00Var).getActivity();
                    RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
                    if (recordingDetailActivity != null) {
                        recordingDetailActivity.W(new nln(strValueOf, b2));
                    }
                    y.a("RecordingTrailSubmitDialogFragment", "parentFragment accepted result '" + strValueOf + "'");
                }
                jk activity2 = recordingTrailSubmitDialogFragment.getActivity();
                yb00 yb00Var2 = activity2 instanceof yb00 ? (yb00) activity2 : null;
                if (yb00Var2 != null) {
                    String strValueOf2 = String.valueOf(textInputEditText.getText());
                    q activity3 = ((RecordingDetailFragment) yb00Var2).getActivity();
                    RecordingDetailActivity recordingDetailActivity2 = activity3 instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity3 : null;
                    if (recordingDetailActivity2 != null) {
                        recordingDetailActivity2.W(new nln(strValueOf2, b2));
                    }
                    y.a("RecordingTrailSubmitDialogFragment", "activity accepted result '" + strValueOf + "'");
                }
                recordingTrailSubmitDialogFragment.V(false, false);
                return;
            case 14:
                ((eev) obj4).f.w((x3h) obj3);
                return;
            case 15:
                u2w u2wVar = (u2w) obj3;
                Function1 function1 = ((t2w) obj4).d;
                if (function1 != null) {
                    function1.invoke(u2wVar.a);
                    return;
                }
                return;
            case 16:
                ((ShortNewsCardView) obj4).lambda$onSetCard$0((ShortNewsCard) obj3, view);
                return;
            case 17:
                ((TextAnnouncementCardView) obj4).lambda$onSetCard$0((TextAnnouncementCard) obj3, view);
                return;
            default:
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = (TrailDetailsRecordingListFragment) obj4;
                Context context = (Context) obj3;
                dbu dbuVar = TrailDetailsRecordingListFragment.H;
                lmz lmzVar = trailDetailsRecordingListFragment.l;
                if (lmzVar == null) {
                    Intrinsics.l("trailDetailsAnalyticsLogger");
                    throw null;
                }
                lmzVar.a(trailDetailsRecordingListFragment.a0(), zg3.Activities);
                FirebaseAnalytics firebaseAnalytics = r01.a;
                HashMap map = new HashMap();
                map.put("action_type", "tracks");
                r01.d("Trail Action", map);
                ln1.f0(nn1.H(trailDetailsRecordingListFragment), null, null, new sey((Object) trailDetailsRecordingListFragment, (Object) context, (Continuation) lr10Var, (byte) 22), 3);
                return;
        }
    }

    public /* synthetic */ eu(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
