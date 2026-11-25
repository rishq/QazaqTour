package com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingSaveConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingSaveDismissalDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import defpackage.a28;
import defpackage.a930;
import defpackage.aot;
import defpackage.art;
import defpackage.b7s;
import defpackage.ced;
import defpackage.cn1;
import defpackage.d9s;
import defpackage.e9s;
import defpackage.ejt;
import defpackage.el20;
import defpackage.fhf;
import defpackage.fit;
import defpackage.fjt;
import defpackage.g7;
import defpackage.g9s;
import defpackage.gjt;
import defpackage.gr0;
import defpackage.hyd;
import defpackage.hz0;
import defpackage.i8c;
import defpackage.i9s;
import defpackage.isg;
import defpackage.jhs;
import defpackage.jjt;
import defpackage.jtr;
import defpackage.kgt;
import defpackage.khs;
import defpackage.kjt;
import defpackage.kr0;
import defpackage.ky2;
import defpackage.lhs;
import defpackage.ln1;
import defpackage.lt;
import defpackage.mgl;
import defpackage.mjt;
import defpackage.myh;
import defpackage.n4l;
import defpackage.net;
import defpackage.nhs;
import defpackage.nit;
import defpackage.nn1;
import defpackage.nt;
import defpackage.ohs;
import defpackage.p45;
import defpackage.p9q;
import defpackage.phn;
import defpackage.qin;
import defpackage.qr0;
import defpackage.qt;
import defpackage.r01;
import defpackage.s39;
import defpackage.sfs;
import defpackage.shu;
import defpackage.sno;
import defpackage.t18;
import defpackage.ths;
import defpackage.tos;
import defpackage.tvu;
import defpackage.u18;
import defpackage.ucs;
import defpackage.uos;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vs6;
import defpackage.w8b;
import defpackage.wco;
import defpackage.wvh;
import defpackage.y;
import defpackage.y9a;
import defpackage.yyq;
import defpackage.z18;
import defpackage.z68;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/recordingdetail/recordingsaveflow/RecordingSaveFlowFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Llt;", "<init>", "()V", "", "rating", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingSaveFlowFragment extends BottomSheetDialogFragment implements lt {
    public u18 A;
    public final g7 B;
    public a28 C;
    public final g7 D;
    public wvh E;
    public final v2y r;
    public final v2y s;
    public el20 t;
    public final g7 u;
    public final g7 v;
    public z18 w;
    public final g7 x;
    public t18 y;
    public final g7 z;

    public RecordingSaveFlowFragment() {
        byte b = 0;
        this.r = myh.b(new khs(this, b));
        byte b2 = 1;
        this.s = myh.b(new khs(this, b2));
        byte b3 = 2;
        khs khsVar = new khs(this, b3);
        uos uosVar = tos.a;
        this.u = new g7(uosVar.b(art.class), new ohs(this, b), khsVar, new ohs(this, b2));
        byte b4 = 3;
        this.v = new g7(uosVar.b(net.class), new ohs(this, b3), new khs(this, b4), new ohs(this, b4));
        this.x = p45.z(this, uosVar.b(aot.class), new lhs(this, b), new nhs(this, this, b));
        this.z = p45.z(this, uosVar.b(kgt.class), new lhs(this, b2), new nhs(this, this, b2));
        this.B = p45.z(this, uosVar.b(ths.class), new lhs(this, b3), new nhs(this, this, b3));
        this.D = p45.z(this, uosVar.b(shu.class), new lhs(this, b4), new nhs(this, this, b4));
    }

    @Override // defpackage.lt
    public final void I() {
        ln1.f0(nn1.H(this), null, null, new sno(this, null, HttpConstants.CR), 3);
    }

    @Override // defpackage.lt
    public final void c(qt qtVar) {
        c0().c.getClass();
        ucs.a("flow");
        p9q.H(this, true);
    }

    public final net c0() {
        return (net) this.v.getValue();
    }

    public final shu d0() {
        return (shu) this.D.getValue();
    }

    public final Long e0() {
        return (Long) this.r.getValue();
    }

    @Override // defpackage.lt
    public final void n(qt qtVar) {
        if (!(qtVar instanceof nt)) {
            y.c("RecordingSaveFlowFragment", "Got a photo item of unexpected type.", true);
            return;
        }
        nt ntVar = (nt) qtVar;
        Long l = ntVar.c;
        if (l != null) {
            q activity = getActivity();
            RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
            if (recordingDetailActivity != null) {
                ut3.l0(ln1.C0(ln1.Q(recordingDetailActivity.J().a0(l.longValue())), "RecordingDetailActivity", new d9s(recordingDetailActivity, (byte) 12), 2), recordingDetailActivity);
                return;
            }
            return;
        }
        net netVarC0 = c0();
        String str = ntVar.d;
        str.getClass();
        mgl mglVar = netVarC0.f;
        Iterable iterable = (List) mglVar.d();
        if (iterable == null) {
            iterable = y9a.b;
        }
        mglVar.k(CollectionsKt.o0(str, iterable));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        p9q.G(this, i, i2, intent, new sfs(1, this, RecordingSaveFlowFragment.class, "handlePhotoUris", "handlePhotoUris(Ljava/util/List;)V", 0, (byte) 1));
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        isg.J(this);
        super.onAttach(context);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        kr0 kr0Var;
        dialogInterface.getClass();
        Integer num = (Integer) d0().g.d();
        int iIntValue = num != null ? num.intValue() : 0;
        ths thsVar = (ths) this.B.getValue();
        jjt jjtVar = mjt.USER_ACTIVITY_REVIEW.getSteps().get(iIntValue);
        if (jjtVar == null) {
            kr0Var = kr0.MobileNameTrip;
        } else if (jjtVar instanceof gjt) {
            kr0Var = kr0.MobileStarRating;
        } else if (jjtVar instanceof ejt) {
            kr0Var = kr0.MobileTextReview;
        } else if (jjtVar instanceof fjt) {
            kr0Var = kr0.MobileAddPhotos;
        } else {
            kr0Var = kr0.MobileNameTrip;
        }
        uq50.O(new ced(new w8b(new w8b(thsVar.g, (byte) 3), (byte) 1), new n4l((Object) thsVar, (Object) kr0Var, (Continuation) null, (byte) 19), (byte) 2), a930.G(thsVar));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Z(0, R.style.BottomSheetAdjustResizeDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        byte b = 0;
        hyd hydVar = (hyd) z68.c(layoutInflater, R.layout.fragment_recording_save_flow, viewGroup, false);
        hydVar.s(getViewLifecycleOwner());
        hydVar.v = d0();
        synchronized (hydVar) {
            hydVar.z |= 32;
        }
        hydVar.m(56);
        hydVar.p();
        d0().h.e(getViewLifecycleOwner(), new vs6(new yyq(this, hydVar, (byte) 21), (byte) 6));
        ((aot) this.x.getValue()).g.e(getViewLifecycleOwner(), new vs6(new jhs(this, b), (byte) 6));
        byte b2 = 5;
        ((kgt) this.z.getValue()).h.e(getViewLifecycleOwner(), new vs6(new jhs(this, b2), (byte) 6));
        d0().n.e(getViewLifecycleOwner(), new vs6(new jhs(this, (byte) 2), (byte) 6));
        ((art) this.u.getValue()).e.e(getViewLifecycleOwner(), new vs6(new jhs(this, (byte) 6), (byte) 6));
        q activity = getActivity();
        RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
        if (recordingDetailActivity != null) {
            ut3.l0(ln1.D0(new qin(new qin(new qin(new phn(recordingDetailActivity.K(), new b7s(new jhs(this, (byte) 7), b2), cn1.f, cn1.e), new g9s(new jtr((byte) 27), (byte) 11), (byte) 0), new g9s(new jtr((byte) 28), (byte) 9), (byte) 0), new g9s(new jtr((byte) 26), (byte) 10), (byte) 0).w(tvu.e), "RecordingSaveFlowFragment", null, null, new jhs(this, (byte) 4), 6), this);
        }
        View view = hydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        y.a("RecordingSaveFlowFragment", "dismiss fragment, time to save");
        Integer num = (Integer) d0().g.d();
        byte b = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z = iIntValue == d0().e.size() - 1;
        Float f = (Float) ((aot) this.x.getValue()).e.d();
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        ths thsVar = (ths) this.B.getValue();
        Continuation continuation = null;
        if (z) {
            thsVar.d.a.b(new ky2((byte) 1));
        } else {
            thsVar.c.getClass();
            String strZ = s39.z("User_Exits_Review_Flow");
            HashMap map = new HashMap();
            map.put(s39.z("step_number"), String.valueOf(iIntValue));
            r01.d(s39.z(strZ), !map.isEmpty() ? new HashMap(map) : null);
        }
        shu shuVarD0 = d0();
        net netVarC0 = c0();
        List list = (List) netVarC0.e.d();
        int size = list != null ? list.size() : 0;
        List list2 = (List) netVarC0.f.d();
        int size2 = size + (list2 != null ? list2.size() : 0);
        String str = (String) ((kgt) this.z.getValue()).g.d();
        if (str == null) {
            str = "";
        }
        Long lE0 = e0();
        g7 g7Var = this.u;
        String str2 = (String) ((art) g7Var.getValue()).g.d();
        String str3 = str2 == null ? "" : str2;
        art artVar = (art) g7Var.getValue();
        boolean z2 = !Intrinsics.f(artVar.g.d(), artVar.h);
        qr0 qr0Var = (qr0) this.s.getValue();
        qr0Var.getClass();
        hz0 hz0Var = shuVarD0.c;
        List list3 = shuVarD0.e;
        hz0Var.b(new nit(true, fit.a((jjt) CollectionsKt.d0(list3)), list3.size() - 1, lE0));
        long jB = fit.b(str);
        List list4 = y9a.b;
        hz0Var.b(new kjt(list4, null, list4, null, gr0.Unknown, null, Boolean.valueOf(z2), null, Long.valueOf(size2), null, qr0Var, Long.valueOf((long) fFloatValue), list4, null, Long.valueOf(jB), null, lE0, str3, 90794));
        if (requireActivity().isFinishing() || requireActivity().isDestroyed()) {
            y.h("RecordingSaveFlowFragment", "Activity is already destroyed, skipping save");
        } else {
            q activity = getActivity();
            RecordingDetailActivity recordingDetailActivity = activity instanceof RecordingDetailActivity ? (RecordingDetailActivity) activity : null;
            if (recordingDetailActivity != null) {
                ut3.l0(ln1.D0(ln1.R(recordingDetailActivity.N().s(new wco(new e9s(recordingDetailActivity, (byte) 10), (byte) 26), Integer.MAX_VALUE).s(new wco(new e9s(recordingDetailActivity, (byte) 11), (byte) 27), Integer.MAX_VALUE).s(new wco(new e9s(recordingDetailActivity, (byte) 12), (byte) 28), Integer.MAX_VALUE).n(new i8c((byte) 3))), "RecordingDetailActivity", null, null, new e9s(recordingDetailActivity, HttpConstants.CR), 6), recordingDetailActivity);
                List list5 = (List) c0().g.d();
                if (list5 != null) {
                    list4 = list5;
                }
                recordingDetailActivity.V(list4);
                if (iIntValue != 0 || fFloatValue >= 1.0f) {
                    if (!recordingDetailActivity.getSupportFragmentManager().T()) {
                        new RecordingSaveConfirmationDialogFragment().b0(recordingDetailActivity.getSupportFragmentManager(), "RecordingSaveConfirmationDialogFragment");
                    }
                } else if (!recordingDetailActivity.getSupportFragmentManager().T()) {
                    new RecordingSaveDismissalDialogFragment().b0(recordingDetailActivity.getSupportFragmentManager(), "RecordingSaveDismissalDialogFragment");
                }
                ln1.f0(vbh.B(recordingDetailActivity.getLifecycle()), null, null, new i9s(recordingDetailActivity, continuation, b), 3);
                recordingDetailActivity.O().F.k("");
                y.a("RecordingSaveFlowFragment", "fragment save flow complete");
            }
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        wvh wvhVar = this.E;
        if (wvhVar != null) {
            ((fhf) wvhVar.get()).b(i, strArr, iArr);
        } else {
            Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ut3.m0(ln1.D0(((kgt) this.z.getValue()).l, "RecordingSaveFlowFragment", null, null, new jhs(this, (byte) 1), 6), this);
    }
}
