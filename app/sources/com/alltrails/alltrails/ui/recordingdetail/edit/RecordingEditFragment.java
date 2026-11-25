package com.alltrails.alltrails.ui.recordingdetail.edit;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.dgs;
import defpackage.djq;
import defpackage.eh4;
import defpackage.el20;
import defpackage.eyd;
import defpackage.f8q;
import defpackage.f9s;
import defpackage.fhf;
import defpackage.fin;
import defpackage.g0r;
import defpackage.g7;
import defpackage.g9s;
import defpackage.hvo;
import defpackage.isg;
import defpackage.ixd;
import defpackage.jfs;
import defpackage.jt;
import defpackage.k530;
import defpackage.k7i;
import defpackage.k8c;
import defpackage.kfs;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.lt;
import defpackage.mgs;
import defpackage.mt;
import defpackage.mth;
import defpackage.nhn;
import defpackage.nn1;
import defpackage.no6;
import defpackage.nt;
import defpackage.ot;
import defpackage.p9q;
import defpackage.pcz;
import defpackage.pfs;
import defpackage.pt;
import defpackage.qfs;
import defpackage.qin;
import defpackage.qt;
import defpackage.rfs;
import defpackage.sfs;
import defpackage.sno;
import defpackage.t8k;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wvh;
import defpackage.x93;
import defpackage.xfs;
import defpackage.y;
import defpackage.ycd;
import defpackage.ycn;
import defpackage.yyq;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/recordingdetail/edit/RecordingEditFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Llt;", "<init>", "()V", "r2j", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingEditFragment extends BaseFragment implements lt {
    public pcz f;
    public g0r g;
    public el20 h;
    public t8k i;
    public RecordingEditActivity j;
    public RecordingEditActivity k;
    public wvh l;
    public final g7 m;

    public RecordingEditFragment() {
        byte b = 0;
        this.m = new g7(tos.a.b(mgs.class), new xfs(this, b), new rfs(this, b), new xfs(this, (byte) 1));
    }

    @Override // defpackage.lt
    public final void I() {
        ln1.f0(nn1.H(this), null, null, new sno(this, null, (byte) 12), 3);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final RecordingEditActivity a0() {
        RecordingEditActivity recordingEditActivity = this.j;
        if (recordingEditActivity != null) {
            return recordingEditActivity;
        }
        Intrinsics.l("recordingEditControlListener");
        throw null;
    }

    public final mgs b0() {
        return (mgs) this.m.getValue();
    }

    @Override // defpackage.lt
    public final void c(qt qtVar) {
        y.a("RecordingEditFragment", "Setting photo as highlight: " + qtVar);
        RecordingEditActivity recordingEditActivity = this.k;
        if (recordingEditActivity == null) {
            Intrinsics.l("mapProvider");
            throw null;
        }
        x93 x93Var = recordingEditActivity.w;
        x93Var.getClass();
        ut3.m0(ln1.D0(new nhn(new nhn(x93Var, (byte) 1), (byte) 3), "RecordingEditFragment", null, null, new yyq(qtVar, this, (byte) 20), 6), this);
    }

    @Override // defpackage.lt
    public final void n(qt qtVar) {
        byte b = 1;
        byte b2 = 2;
        if (qtVar instanceof nt) {
            Long l = ((nt) qtVar).c;
            if (l == null) {
                y.c("RecordingEditFragment", "photo to remove has no local id", true);
                return;
            }
            RecordingEditActivity recordingEditActivityA0 = a0();
            long jLongValue = l.longValue();
            t8k t8kVar = recordingEditActivityA0.s;
            if (t8kVar == null) {
                Intrinsics.l("mapPhotoWorker");
                throw null;
            }
            ut3.l0(ln1.C0(ln1.Q(t8kVar.a0(jLongValue)), "RecordingEditActivity", new kfs(recordingEditActivityA0, b), 2), recordingEditActivityA0);
        } else if (qtVar instanceof ot) {
            RecordingEditActivity recordingEditActivityA1 = a0();
            long j = ((ot) qtVar).c;
            x93 x93Var = recordingEditActivityA1.w;
            x93Var.getClass();
            ut3.l0(ln1.C0(ln1.Q(new fin(new qin(new nhn(new nhn(x93Var, (byte) 1), (byte) 3), new g9s(new f9s(j, b2), (byte) 5), (byte) 0), new g9s(new jfs(recordingEditActivityA1, (byte) 3), (byte) 6))), "RecordingEditActivity", new kfs(recordingEditActivityA1, (byte) 0), 2), recordingEditActivityA1);
        } else if (!qtVar.equals(mt.c) && !qtVar.equals(pt.c)) {
            k530.a();
            return;
        }
        a0().y.g(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        p9q.G(this, i, i2, intent, new sfs(1, this, RecordingEditFragment.class, "handlePhotoUris", "handlePhotoUris(Ljava/util/List;)V", 0, (byte) 0));
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        getParentFragmentManager().k0(this, new k8c(new f8q(this, (byte) 20), (byte) 15));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        eyd eydVar = (eyd) z68.c(getLayoutInflater(), R.layout.fragment_recording_edit, viewGroup, false);
        no6 no6Var = b0().m;
        mgs mgsVarB0 = b0();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        eydVar.C = new pfs(no6Var, mgsVarB0, viewLifecycleOwner, contextRequireContext);
        synchronized (eydVar) {
            eydVar.M |= 512;
        }
        eydVar.m(21);
        eydVar.p();
        eydVar.s(getViewLifecycleOwner());
        jt jtVar = new jt(this);
        eydVar.B.setAdapter(jtVar);
        b0().r.e(getViewLifecycleOwner(), new ixd(new qfs(jtVar, (byte) 0), (byte) 4));
        mgs mgsVarB1 = b0();
        RecordingEditActivity recordingEditActivity = this.k;
        if (recordingEditActivity == null) {
            Intrinsics.l("mapProvider");
            throw null;
        }
        x93 x93Var = recordingEditActivity.w;
        x93Var.getClass();
        nhn nhnVar = new nhn(x93Var, (byte) 1);
        mgsVarB1.s = nhnVar;
        mgsVarB1.t.a(ln1.D0(nhnVar, "RecordingEditFragment", null, null, new dgs(mgsVarB1, (byte) 2), 6));
        RecyclerView recyclerView = eydVar.t;
        recyclerView.getClass();
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        Class<mgs> cls = mgs.class;
        hvo.J(recyclerView, viewLifecycleOwner2, new ycn(b0().n, (byte) 23), false, new mth(2, b0(), cls, "updateActivityTag", "updateActivityTag(Lcom/alltrails/alltrails/ui/recordingdetail/horizontaltags/HorizontalTagItem;Z)V", 0, (byte) 20));
        RecyclerView recyclerView2 = eydVar.u;
        recyclerView2.getClass();
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        hvo.J(recyclerView2, viewLifecycleOwner3, new ycn(b0().n, (byte) 24), true, new mth(2, b0(), cls, "updateConditionTag", "updateConditionTag(Lcom/alltrails/alltrails/ui/recordingdetail/horizontaltags/HorizontalTagItem;Z)V", 0, (byte) 21));
        View view = eydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        wvh wvhVar = this.l;
        if (wvhVar != null) {
            ((fhf) wvhVar.get()).b(i, strArr, iArr);
        } else {
            Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
            throw null;
        }
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = b0().p;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 4), 3);
    }
}
