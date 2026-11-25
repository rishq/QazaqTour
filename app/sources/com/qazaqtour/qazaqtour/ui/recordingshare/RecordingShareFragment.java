package com.qazaqtour.qazaqtour.ui.recordingshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
import com.google.android.flexbox.FlexboxLayoutManager;
import defpackage.ais;
import defpackage.awu;
import defpackage.b7s;
import defpackage.bwm;
import defpackage.cn1;
import defpackage.d5e;
import defpackage.din;
import defpackage.egd;
import defpackage.fz2;
import defpackage.g9s;
import defpackage.gif;
import defpackage.h5e;
import defpackage.his;
import defpackage.hm2;
import defpackage.hpr;
import defpackage.hz0;
import defpackage.ijc;
import defpackage.jyd;
import defpackage.k8r;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nhn;
import defpackage.njn;
import defpackage.p5w;
import defpackage.phn;
import defpackage.q0b;
import defpackage.qgn;
import defpackage.qhn;
import defpackage.qin;
import defpackage.sfk;
import defpackage.t2w;
import defpackage.t8k;
import defpackage.tvu;
import defpackage.ubx;
import defpackage.ucr;
import defpackage.un8;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vf3;
import defpackage.vj00;
import defpackage.vnh;
import defpackage.voi;
import defpackage.wb;
import defpackage.wek;
import defpackage.wwp;
import defpackage.x93;
import defpackage.xhs;
import defpackage.yyq;
import defpackage.z68;
import defpackage.zhd;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/recordingshare/RecordingShareFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "u2j", "fis", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RecordingShareFragment extends BaseFragment {
    public p5w f;
    public sfk g;
    public hm2 h;
    public t8k i;
    public k8r j;
    public hz0 k;
    public ijc l;
    public final v2y m;
    public final v2y n;
    public final v2y o;
    public final v2y p;
    public final v2y q;
    public final v2y r;
    public final v2y s;
    public final v2y t;
    public final v2y u;
    public final v2y v;
    public final v2y w;
    public final v2y z;
    public final hpr x = new hpr();
    public final hpr y = new hpr();
    public final hpr A = new hpr();

    public RecordingShareFragment() {
        final byte b = 0;
        this.m = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b2 = b;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b2) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b2 = 5;
        this.n = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b3 = b2;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b3) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b3 = 6;
        this.o = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b4 = b3;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b4) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b4 = 7;
        this.p = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b5 = b4;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b5) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b5 = 8;
        this.q = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b6 = b5;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b6) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b6 = 9;
        this.r = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b7 = b6;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b7) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b7 = 10;
        this.s = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b8 = b7;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b8) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b8 = 11;
        this.t = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b9 = b8;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b9) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b9 = 1;
        this.u = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b10 = b9;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b10) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b10 = 2;
        this.v = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b11 = b10;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b11) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b11 = 3;
        this.w = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b12 = b11;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b12) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
        final byte b12 = 4;
        this.z = myh.b(new Function0(this) { // from class: whs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                byte b13 = b12;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b13) {
                    case 0:
                        Bundle arguments = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments != null ? arguments.getLong("this is the remote id key", 0L) : 0L);
                    case 1:
                        sfk sfkVar = recordingShareFragment.g;
                        if (sfkVar == null) {
                            Intrinsics.l("mapWorker");
                            throw null;
                        }
                        ehn ehnVarR = ln1.R(sfkVar.f0(recordingShareFragment.a0()));
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(ehnVarR));
                    case 2:
                        qgn qgnVar = (qgn) recordingShareFragment.u.getValue();
                        g9s g9sVar = new g9s(new ais((byte) 0), (byte) 14);
                        qgnVar.getClass();
                        return new qin(qgnVar, g9sVar, (byte) 0);
                    case 3:
                        return Long.valueOf(recordingShareFragment.requireContext().getResources().getInteger(R.integer.homepage_transition_translation_duration));
                    case 4:
                        x93 x93Var = new x93();
                        if (hzg.J(Long.valueOf(((Number) recordingShareFragment.p.getValue()).longValue()))) {
                            qgn qgnVar2 = (qgn) recordingShareFragment.v.getValue();
                            qgnVar2.getClass();
                            ut3.l0(ln1.D0(qgnVar2, "RecordingShareFragment", null, null, new yyq(x93Var, recordingShareFragment, (byte) 22), 6), recordingShareFragment);
                        } else {
                            x93Var.g(ik00.a);
                        }
                        return x93Var;
                    case 5:
                        Bundle arguments2 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments2 != null ? arguments2.getLong("this is the local id key", 0L) : 0L);
                    case 6:
                        Bundle arguments3 = recordingShareFragment.getArguments();
                        return (arguments3 == null || (string = arguments3.getString("this is the share id key", "")) == null) ? "" : string;
                    case 7:
                        Bundle arguments4 = recordingShareFragment.getArguments();
                        return Long.valueOf(arguments4 != null ? arguments4.getLong("this is the preselected photo local id", 0L) : 0L);
                    case 8:
                        ll20 viewModelStore = recordingShareFragment.getViewModelStore();
                        il20 il20VarT = baj.T(recordingShareFragment);
                        hw6 hw6VarS = baj.S(recordingShareFragment);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (his) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(his.class));
                    case 9:
                        Context contextRequireContext = recordingShareFragment.requireContext();
                        contextRequireContext.getClass();
                        return new lie(contextRequireContext);
                    case 10:
                        p5w p5wVar = recordingShareFragment.f;
                        if (p5wVar == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarB = ln1.S(new bfw(p5wVar.Z(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue()), new g9s(new jtr((byte) 29), HttpConstants.CR), (byte) 1)).m().B(new nyi());
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarB));
                    default:
                        p5w p5wVar2 = recordingShareFragment.f;
                        if (p5wVar2 == null) {
                            Intrinsics.l("sharingWorker");
                            throw null;
                        }
                        qgn qgnVarM = ln1.S(p5wVar2.X(recordingShareFragment.a0(), (String) recordingShareFragment.o.getValue())).m();
                        cn1.u0(1, "bufferSize");
                        return new be5(gjn.J(qgnVarM));
                }
            }
        });
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final long a0() {
        return ((Number) this.m.getValue()).longValue();
    }

    public final x93 b0() {
        return (x93) this.z.getValue();
    }

    public final his c0() {
        return (his) this.q.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        sfk sfkVar = this.g;
        if (sfkVar != null) {
            ut3.l0(ln1.D0(ln1.R(new vf3(new wek(sfkVar, a0(), (byte) 1), (byte) 2)), "RecordingShareFragment", null, null, new xhs(this, (byte) 0), 6), this);
        } else {
            Intrinsics.l("mapWorker");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final byte b = 0;
        final jyd jydVar = (jyd) z68.c(getLayoutInflater(), R.layout.fragment_recording_share, viewGroup, false);
        final byte b2 = 1;
        ut3.l0(ln1.D0((qgn) this.u.getValue(), "RecordingShareFragment", null, null, new xhs(this, (byte) 1), 6), this);
        jydVar.s(this);
        jydVar.y = c0();
        synchronized (jydVar) {
            jydVar.z |= 4;
        }
        jydVar.m(56);
        jydVar.p();
        hm2 hm2Var = this.h;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        final byte b3 = 2;
        final byte b4 = 3;
        vj00 vj00Var = new vj00(new xhs(this, (byte) 2), hm2Var.k.p(), new xhs(this, (byte) 3));
        jydVar.v.setAdapter(vj00Var);
        jydVar.v.setLayoutManager(new GridLayoutManager(getContext(), 3));
        qgn qgnVar = (qgn) this.s.getValue();
        b7s b7sVar = new b7s(new xhs(this, (byte) 5), (byte) 7);
        qgnVar.getClass();
        qhn qhnVar = new qhn(qgnVar, b7sVar, (byte) 0);
        wb wbVar = new wb(this) { // from class: yhs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.wb
            public final void run() {
                byte b5 = b2;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b5) {
                    case 0:
                        recordingShareFragment.c0().d.k(Boolean.FALSE);
                        break;
                    default:
                        recordingShareFragment.c0().c.k(Boolean.FALSE);
                        break;
                }
            }
        };
        h5e h5eVar = cn1.f;
        phn phnVar = new phn(qhnVar, h5eVar, new d5e(wbVar), wbVar);
        qgn qgnVar2 = (qgn) this.v.getValue();
        qgnVar2.getClass();
        x93 x93VarB0 = b0();
        x93VarB0.getClass();
        byte b5 = 28;
        un8 un8Var = new un8(new bwm((byte) 28), (byte) 16);
        int i = egd.b;
        qgn qgnVarJ = qgn.j(new njn[]{phnVar, qgnVar2, x93VarB0}, un8Var, i);
        gif gifVar = tvu.e;
        ut3.l0(ln1.D0(qgnVarJ.w(gifVar), "RecordingShareFragment", null, null, new ucr(vj00Var, (byte) 9), 6), this);
        qgn qgnVar3 = (qgn) this.t.getValue();
        b7s b7sVar2 = new b7s(new xhs(this, (byte) 4), (byte) 6);
        qgnVar3.getClass();
        qhn qhnVar2 = new qhn(qgnVar3, b7sVar2, (byte) 0);
        wb wbVar2 = new wb(this) { // from class: yhs
            public final /* synthetic */ RecordingShareFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.wb
            public final void run() {
                byte b6 = b;
                RecordingShareFragment recordingShareFragment = this.c;
                switch (b6) {
                    case 0:
                        recordingShareFragment.c0().d.k(Boolean.FALSE);
                        break;
                    default:
                        recordingShareFragment.c0().c.k(Boolean.FALSE);
                        break;
                }
            }
        };
        ut3.l0(ln1.D0(new phn(qhnVar2, h5eVar, new d5e(wbVar2), wbVar2), "RecordingShareFragment", null, null, new Function1() { // from class: zhs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b;
                jyd jydVar2 = jydVar;
                switch (b6) {
                    case 0:
                        jydVar2.u.setImageBitmap((Bitmap) obj);
                        return Unit.a;
                    case 1:
                        ImageView imageView = jydVar2.t;
                        fis fisVar = (fis) obj;
                        if (fisVar != null) {
                            if (fisVar instanceof cis) {
                                imageView.setImageBitmap(((cis) fisVar).a);
                            } else if (fisVar instanceof dis) {
                                imageView.getClass();
                                oy2.R(imageView, new String[]{((dis) fisVar).a}, null, null, null, null, null, null, null, null, null, 4094);
                            } else if (fisVar instanceof eis) {
                                imageView.getClass();
                                oy2.P(imageView, new File(((eis) fisVar).a), null, null, null, 30);
                            }
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                    case 2:
                        jydVar2.w.p(0.0f);
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        y.a("RecordingShareFragment", "scrolling to " + num);
                        RecyclerView recyclerView = jydVar2.v;
                        num.getClass();
                        recyclerView.p0(num.intValue());
                        return Unit.a;
                }
            }
        }, 6), this);
        zhd zhdVar = new zhd(b0().H(fz2.LATEST).i(new g9s(new xhs(this, (byte) 10), (byte) 18), i, i), (byte) 1);
        q0b q0bVar = tvu.a;
        ut3.l0(ln1.E0(zhdVar.q(q0bVar).j(gifVar), "RecordingShareFragment", new Function1() { // from class: zhs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b2;
                jyd jydVar2 = jydVar;
                switch (b6) {
                    case 0:
                        jydVar2.u.setImageBitmap((Bitmap) obj);
                        return Unit.a;
                    case 1:
                        ImageView imageView = jydVar2.t;
                        fis fisVar = (fis) obj;
                        if (fisVar != null) {
                            if (fisVar instanceof cis) {
                                imageView.setImageBitmap(((cis) fisVar).a);
                            } else if (fisVar instanceof dis) {
                                imageView.getClass();
                                oy2.R(imageView, new String[]{((dis) fisVar).a}, null, null, null, null, null, null, null, null, null, 4094);
                            } else if (fisVar instanceof eis) {
                                imageView.getClass();
                                oy2.P(imageView, new File(((eis) fisVar).a), null, null, null, 30);
                            }
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                    case 2:
                        jydVar2.w.p(0.0f);
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        y.a("RecordingShareFragment", "scrolling to " + num);
                        RecyclerView recyclerView = jydVar2.v;
                        num.getClass();
                        recyclerView.p0(num.intValue());
                        return Unit.a;
                }
            }
        }, 6), this);
        x93 x93VarB1 = b0();
        x93VarB1.getClass();
        ut3.l0(ln1.D0(new nhn(x93VarB1, (byte) 0), "RecordingShareFragment", null, null, new Function1() { // from class: zhs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b3;
                jyd jydVar2 = jydVar;
                switch (b6) {
                    case 0:
                        jydVar2.u.setImageBitmap((Bitmap) obj);
                        return Unit.a;
                    case 1:
                        ImageView imageView = jydVar2.t;
                        fis fisVar = (fis) obj;
                        if (fisVar != null) {
                            if (fisVar instanceof cis) {
                                imageView.setImageBitmap(((cis) fisVar).a);
                            } else if (fisVar instanceof dis) {
                                imageView.getClass();
                                oy2.R(imageView, new String[]{((dis) fisVar).a}, null, null, null, null, null, null, null, null, null, 4094);
                            } else if (fisVar instanceof eis) {
                                imageView.getClass();
                                oy2.P(imageView, new File(((eis) fisVar).a), null, null, null, 30);
                            }
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                    case 2:
                        jydVar2.w.p(0.0f);
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        y.a("RecordingShareFragment", "scrolling to " + num);
                        RecyclerView recyclerView = jydVar2.v;
                        num.getClass();
                        recyclerView.p0(num.intValue());
                        return Unit.a;
                }
            }
        }, 6), this);
        hpr hprVar = this.A;
        hprVar.getClass();
        ut3.l0(ln1.D0(new phn(new nhn(hprVar, (byte) 0), new b7s(new ais((byte) 1), (byte) 8), h5eVar, cn1.e).w(awu.c).s(new g9s(new xhs(this, (byte) 11), (byte) 19), Integer.MAX_VALUE).w(gifVar), "RecordingShareFragment", null, null, new Function1() { // from class: zhs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b4;
                jyd jydVar2 = jydVar;
                switch (b6) {
                    case 0:
                        jydVar2.u.setImageBitmap((Bitmap) obj);
                        return Unit.a;
                    case 1:
                        ImageView imageView = jydVar2.t;
                        fis fisVar = (fis) obj;
                        if (fisVar != null) {
                            if (fisVar instanceof cis) {
                                imageView.setImageBitmap(((cis) fisVar).a);
                            } else if (fisVar instanceof dis) {
                                imageView.getClass();
                                oy2.R(imageView, new String[]{((dis) fisVar).a}, null, null, null, null, null, null, null, null, null, 4094);
                            } else if (fisVar instanceof eis) {
                                imageView.getClass();
                                oy2.P(imageView, new File(((eis) fisVar).a), null, null, null, 30);
                            }
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                    case 2:
                        jydVar2.w.p(0.0f);
                        return Unit.a;
                    default:
                        Integer num = (Integer) obj;
                        y.a("RecordingShareFragment", "scrolling to " + num);
                        RecyclerView recyclerView = jydVar2.v;
                        num.getClass();
                        recyclerView.p0(num.intValue());
                        return Unit.a;
                }
            }
        }, 6), this);
        RecyclerView recyclerView = jydVar.x;
        recyclerView.getClass();
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(requireContext());
        flexboxLayoutManager.c1(0);
        if (flexboxLayoutManager.s != 5) {
            flexboxLayoutManager.s = (byte) 5;
            flexboxLayoutManager.w0();
        }
        recyclerView.setLayoutManager(flexboxLayoutManager);
        t2w t2wVar = new t2w(true);
        recyclerView.setAdapter(t2wVar);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ubx ubxVar = new ubx(contextRequireContext);
        vnh vnhVarK0 = cn1.k0(new qin(new nhn(qgn.i(new g9s(new wwp(b5), (byte) 25), (qgn) this.s.getValue(), b0()).w(gifVar), (byte) 0), new g9s(new voi((Object) recyclerView, (Object) this, (Object) ubxVar, (byte) 29), (byte) 26), (byte) 0), new ais((byte) 4), null, new ucr(t2wVar, (byte) 11), 2);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.l0(vnhVarK0, viewLifecycleOwner);
        t2wVar.d = new yyq(this, ubxVar, (byte) 23);
        hpr hprVar2 = this.y;
        hprVar2.getClass();
        ut3.l0(ln1.D0(new din(hprVar2.w(q0bVar), new g9s(new xhs(this, (byte) 6), (byte) 15), (byte) 1).s(new g9s(new xhs(this, (byte) 7), (byte) 16), Integer.MAX_VALUE).s(new g9s(new xhs(this, (byte) 8), (byte) 17), Integer.MAX_VALUE).w(gifVar), "RecordingShareFragment", null, null, new xhs(this, (byte) 9), 6), this);
        View view = jydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (Intrinsics.f(c0().h.d(), Boolean.TRUE)) {
            ThanksForRecordingPopUpFragment thanksForRecordingPopUpFragment = new ThanksForRecordingPopUpFragment();
            thanksForRecordingPopUpFragment.b0(getChildFragmentManager(), thanksForRecordingPopUpFragment.s);
            c0().h.k(Boolean.FALSE);
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        getChildFragmentManager().k0(getViewLifecycleOwner(), new g9s(this, (byte) 12));
    }
}
