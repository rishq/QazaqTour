package com.qazaqtour.qazaqtour.ui.trail.recordings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.qazaqtour.qazaqtour.ui.util.NonscrollingVerticalLinearLayoutManager;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;
import defpackage.a4y;
import defpackage.a64;
import defpackage.a710;
import defpackage.al5;
import defpackage.al6;
import defpackage.atu;
import defpackage.ay5;
import defpackage.c6x;
import defpackage.chd;
import defpackage.cid;
import defpackage.cn1;
import defpackage.cv5;
import defpackage.dbu;
import defpackage.dgh;
import defpackage.din;
import defpackage.djq;
import defpackage.dt8;
import defpackage.e6x;
import defpackage.e78;
import defpackage.egc;
import defpackage.egd;
import defpackage.ehn;
import defpackage.ene;
import defpackage.eu;
import defpackage.eyv;
import defpackage.fz2;
import defpackage.g0r;
import defpackage.g5e;
import defpackage.gif;
import defpackage.gl00;
import defpackage.h5e;
import defpackage.h7z;
import defpackage.hi;
import defpackage.hm2;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.i5e;
import defpackage.iid;
import defpackage.io6;
import defpackage.ipr;
import defpackage.isg;
import defpackage.iz4;
import defpackage.izz;
import defpackage.jb6;
import defpackage.jjn;
import defpackage.jz4;
import defpackage.jzz;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l710;
import defpackage.l8i;
import defpackage.lgd;
import defpackage.ll00;
import defpackage.lmz;
import defpackage.ln1;
import defpackage.lqw;
import defpackage.m710;
import defpackage.m7i;
import defpackage.myh;
import defpackage.n710;
import defpackage.nfd;
import defpackage.nhn;
import defpackage.nn1;
import defpackage.o710;
import defpackage.ofz;
import defpackage.ozz;
import defpackage.p03;
import defpackage.phn;
import defpackage.prj;
import defpackage.px;
import defpackage.q0b;
import defpackage.q710;
import defpackage.qbz;
import defpackage.qhn;
import defpackage.qin;
import defpackage.r710;
import defpackage.s710;
import defpackage.sju;
import defpackage.t60;
import defpackage.t710;
import defpackage.tc00;
import defpackage.ti00;
import defpackage.tvu;
import defpackage.u;
import defpackage.u710;
import defpackage.ue5;
import defpackage.uid;
import defpackage.un8;
import defpackage.v2y;
import defpackage.v30;
import defpackage.v710;
import defpackage.v93;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vhd;
import defpackage.vo6;
import defpackage.vt9;
import defpackage.w710;
import defpackage.w7f;
import defpackage.wku;
import defpackage.wxo;
import defpackage.x710;
import defpackage.y710;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.yk6;
import defpackage.zd00;
import defpackage.zgd;
import defpackage.zn2;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/recordings/TrailDetailsRecordingListFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "dbu", "ezz", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailDetailsRecordingListFragment extends BaseFragment {
    public final v2y A;
    public final v2y B;
    public final v2y G;
    public ll00 f;
    public ti00 g;
    public io6 h;
    public hm2 i;
    public x710 j;
    public hz0 k;
    public lmz l;
    public a4y n;
    public eyv o;
    public final v2y p;
    public g0r q;
    public jb6 r;
    public prj s;
    public sju t;
    public wku u;
    public a64 v;
    public ene w;
    public final v2y x;
    public final v2y y;
    public final v2y z;
    public static final /* synthetic */ dgh[] I = {new khl(TrailDetailsRecordingListFragment.class, "ugcView", "getUgcView()Lcom/qazaqtour/qazaqtour/ui/trail/ugc/UgcView;", 0)};
    public static final dbu H = new dbu((byte) 6);
    public final al5 m = new al5();
    public final List C = iz4.j(q710.d, t710.d, u710.d, r710.d, s710.d);
    public final e6x D = al6.O(y9a.b);
    public final e6x E = al6.O(Boolean.FALSE);
    public final zn2 F = e78.h(this);

    public TrailDetailsRecordingListFragment() {
        final byte b = 0;
        this.p = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b2) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b2 = 1;
        this.x = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b3) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b3 = 2;
        this.y = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b4) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b4 = 3;
        this.z = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b5) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b5 = 4;
        this.A = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b6) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b6 = 5;
        this.B = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b7) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
        final byte b7 = 6;
        this.G = myh.b(new Function0(this) { // from class: czz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                char c = 1;
                Continuation continuation = null;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b8) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        a4y a4yVar = trailDetailsRecordingListFragment.n;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return oo3.U(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), nn1.H(trailDetailsRecordingListFragment), new t4x(0L, Long.MAX_VALUE), c4y.a);
                    case 1:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments = trailDetailsRecordingListFragment.getArguments();
                        return new v30(arguments != null ? arguments.getLong("KEY_TRAIL_REMOTE_ID", 0L) : 0L);
                    case 2:
                        dbu dbuVar3 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments2 = trailDetailsRecordingListFragment.getArguments();
                        return Integer.valueOf(arguments2 != null ? arguments2.getInt("MAX_RECORDINGS_KEY", Integer.MAX_VALUE) : Integer.MAX_VALUE);
                    case 3:
                        dbu dbuVar4 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments3 = trailDetailsRecordingListFragment.getArguments();
                        if (arguments3 != null) {
                            ezz ezzVar = ezz.values()[arguments3.getInt("NAVIGATION_SOURCE_KEY", ezz.values()[0].ordinal())];
                            if (ezzVar != null) {
                                return ezzVar;
                            }
                        }
                        k530.f("navigationSource is a required arg");
                        return null;
                    case 4:
                        dbu dbuVar5 = TrailDetailsRecordingListFragment.H;
                        return Boolean.valueOf(((Number) trailDetailsRecordingListFragment.y.getValue()).intValue() != Integer.MAX_VALUE);
                    case 5:
                        dbu dbuVar6 = TrailDetailsRecordingListFragment.H;
                        l8i viewLifecycleOwner = trailDetailsRecordingListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
                        io6 io6Var = trailDetailsRecordingListFragment.h;
                        if (io6Var != null) {
                            return ln1.i(w7iVarB, io6Var, new izz(trailDetailsRecordingListFragment, continuation, c == true ? 1 : 0), 2);
                        }
                        Intrinsics.l("ioDispatcher");
                        throw null;
                    default:
                        dbu dbuVar7 = TrailDetailsRecordingListFragment.H;
                        Bundle arguments4 = trailDetailsRecordingListFragment.getArguments();
                        return Boolean.valueOf(arguments4 != null ? arguments4.getBoolean("UGC_EXPERIMENT_ENABLED_KEY", false) : false);
                }
            }
        });
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final long a0() {
        return ((v30) this.x.getValue()).a;
    }

    public final boolean b0() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c0(yk6 yk6Var) {
        jzz jzzVar;
        Toolbar toolbarY;
        if (yk6Var instanceof jzz) {
            jzzVar = (jzz) yk6Var;
            int i = jzzVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jzzVar.j = i - Level.ALL_INT;
            } else {
                jzzVar = new jzz(this, yk6Var);
            }
        } else {
            jzzVar = new jzz(this, yk6Var);
        }
        Object objG = jzzVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jzzVar.j;
        if (i2 == 0) {
            hzg.W(objG);
            dt8 dt8Var = (dt8) this.B.getValue();
            jzzVar.j = 1;
            objG = dt8Var.g(jzzVar);
            if (objG == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objG);
        }
        t60 t60Var = (t60) objG;
        if (t60Var != null && (toolbarY = Y()) != null) {
            toolbarY.setTitle(t60Var.c.c);
        }
        return Unit.a;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        m7i lifecycle = getLifecycle();
        a4y a4yVar = this.n;
        if (a4yVar != null) {
            lifecycle.a(a4yVar);
        } else {
            Intrinsics.l("systemListMonitor");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        a710 a710Var;
        layoutInflater.getClass();
        if (!b0()) {
            View viewInflate = layoutInflater.inflate(R.layout.ugc_extended_view, viewGroup, false);
            int i = R.id.spinnerContainer;
            if (((LinearLayout) h7z.a(viewInflate, R.id.spinnerContainer)) != null) {
                i = R.id.spinnerTitle;
                if (((AppCompatTextView) h7z.a(viewInflate, R.id.spinnerTitle)) != null) {
                    i = R.id.ugcExtendedButtonSeeAll;
                    DenaliButtonDefaultMedium denaliButtonDefaultMedium = (DenaliButtonDefaultMedium) h7z.a(viewInflate, R.id.ugcExtendedButtonSeeAll);
                    if (denaliButtonDefaultMedium != null) {
                        i = R.id.ugcExtendedProgressIndicator;
                        ProgressBar progressBar = (ProgressBar) h7z.a(viewInflate, R.id.ugcExtendedProgressIndicator);
                        if (progressBar != null) {
                            i = R.id.ugcExtendedSortTypeContentRecycler;
                            RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.ugcExtendedSortTypeContentRecycler);
                            if (recyclerView != null) {
                                i = R.id.ugcExtendedSortTypeSpinner;
                                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) h7z.a(viewInflate, R.id.ugcExtendedSortTypeSpinner);
                                if (appCompatSpinner != null) {
                                    a710Var = new a710(new hi((ConstraintLayout) viewInflate, denaliButtonDefaultMedium, progressBar, recyclerView, appCompatSpinner, (byte) 4));
                                }
                            }
                        }
                    }
                }
            }
            k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
            return null;
        }
        View viewInflate2 = layoutInflater.inflate(R.layout.ugc_limited_view, viewGroup, false);
        int i2 = R.id.spinnerDivider;
        View viewA = h7z.a(viewInflate2, R.id.spinnerDivider);
        if (viewA != null) {
            i2 = R.id.spinnerLabel;
            AppCompatTextView appCompatTextView = (AppCompatTextView) h7z.a(viewInflate2, R.id.spinnerLabel);
            if (appCompatTextView != null) {
                i2 = R.id.ugcButtonSeeAll;
                DenaliButtonDefaultMedium denaliButtonDefaultMedium2 = (DenaliButtonDefaultMedium) h7z.a(viewInflate2, R.id.ugcButtonSeeAll);
                if (denaliButtonDefaultMedium2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2;
                    i2 = R.id.ugcProgressIndicator;
                    ProgressBar progressBar2 = (ProgressBar) h7z.a(viewInflate2, R.id.ugcProgressIndicator);
                    if (progressBar2 != null) {
                        i2 = R.id.ugcSortTypeContentRecycler;
                        RecyclerView recyclerView2 = (RecyclerView) h7z.a(viewInflate2, R.id.ugcSortTypeContentRecycler);
                        if (recyclerView2 != null) {
                            i2 = R.id.ugcSortTypeSpinner;
                            AppCompatSpinner appCompatSpinner2 = (AppCompatSpinner) h7z.a(viewInflate2, R.id.ugcSortTypeSpinner);
                            if (appCompatSpinner2 != null) {
                                p03 p03Var = new p03(constraintLayout, viewA, appCompatTextView, denaliButtonDefaultMedium2, progressBar2, recyclerView2, appCompatSpinner2);
                                if (((Boolean) this.G.getValue()).booleanValue()) {
                                    appCompatSpinner2.setVisibility(8);
                                    appCompatTextView.setVisibility(8);
                                }
                                a710Var = new a710(p03Var);
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i2)));
        return null;
        dgh[] dghVarArr = I;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.F;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = a710Var;
        return ((a710) zn2Var.getValue(this, dghVarArr[0])).a;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.m.d();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            view.requestLayout();
        }
        hz0 hz0Var = this.k;
        if (hz0Var != null) {
            hz0Var.b(new ofz(v30.d(a0())));
        } else {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [dzz] */
    /* JADX WARN: Type inference failed for: r4v2, types: [dzz] */
    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Exception {
        view.getClass();
        super.onViewCreated(view, bundle);
        final byte b = 1;
        final byte b2 = 0;
        LinearLayoutManager nonscrollingVerticalLinearLayoutManager = b0() ? new NonscrollingVerticalLinearLayoutManager(getContext()) : new LinearLayoutManager(getContext(), 1, false);
        w7f w7fVar = new w7f();
        v93 v93Var = new v93();
        ln1.f0(nn1.H(this), null, null, new izz(this, null, b2), 3);
        dgh[] dghVarArr = I;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.F;
        a710 a710Var = (a710) zn2Var.getValue(this, dghVar);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        a710Var.b().setLayoutManager(nonscrollingVerticalLinearLayoutManager);
        a710Var.b().setAdapter(w7fVar);
        if (b0()) {
            a710Var.b().setNestedScrollingEnabled(false);
            DenaliButtonDefaultMedium denaliButtonDefaultMediumD = a710Var.d();
            if (denaliButtonDefaultMediumD != null) {
                denaliButtonDefaultMediumD.setOnClickListener(new eu(this, contextRequireContext, (byte) 18));
            }
            DenaliButtonDefaultMedium denaliButtonDefaultMediumD2 = a710Var.d();
            if (denaliButtonDefaultMediumD2 != null) {
                denaliButtonDefaultMediumD2.setText(getString(R.string.see_all_recordings));
            }
        } else {
            DenaliButtonDefaultMedium denaliButtonDefaultMediumD3 = a710Var.d();
            if (denaliButtonDefaultMediumD3 != null) {
                denaliButtonDefaultMediumD3.setVisibility(8);
            }
        }
        AppCompatSpinner appCompatSpinnerC = a710Var.c();
        List list = this.C;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(getString(((v710) it.next()).c));
        }
        appCompatSpinnerC.setAdapter((SpinnerAdapter) new px(contextRequireContext, R.layout.sort_type_spinner_item, R.id.sortTypeSpinnerItem, arrayList));
        final a710 a710Var2 = (a710) zn2Var.getValue(this, dghVarArr[0]);
        ?? r3 = new Function0(this) { // from class: dzz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                a710 a710Var3 = a710Var2;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b3) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        if (trailDetailsRecordingListFragment.b0()) {
                            a710Var3.b().setVisibility(8);
                            a710Var3.a().setVisibility(0);
                        } else {
                            e6x e6xVar = trailDetailsRecordingListFragment.E;
                            Boolean bool = Boolean.TRUE;
                            e6xVar.getClass();
                            e6xVar.m(null, bool);
                        }
                        break;
                    default:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        if (trailDetailsRecordingListFragment.b0()) {
                            a710Var3.b().setVisibility(0);
                            a710Var3.a().setVisibility(8);
                        } else {
                            e6x e6xVar2 = trailDetailsRecordingListFragment.E;
                            Boolean bool2 = Boolean.FALSE;
                            e6xVar2.getClass();
                            e6xVar2.m(null, bool2);
                        }
                        break;
                }
                return Unit.a;
            }
        };
        ?? r4 = new Function0(this) { // from class: dzz
            public final /* synthetic */ TrailDetailsRecordingListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                a710 a710Var3 = a710Var2;
                TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = this.c;
                switch (b3) {
                    case 0:
                        dbu dbuVar = TrailDetailsRecordingListFragment.H;
                        if (trailDetailsRecordingListFragment.b0()) {
                            a710Var3.b().setVisibility(8);
                            a710Var3.a().setVisibility(0);
                        } else {
                            e6x e6xVar = trailDetailsRecordingListFragment.E;
                            Boolean bool = Boolean.TRUE;
                            e6xVar.getClass();
                            e6xVar.m(null, bool);
                        }
                        break;
                    default:
                        dbu dbuVar2 = TrailDetailsRecordingListFragment.H;
                        if (trailDetailsRecordingListFragment.b0()) {
                            a710Var3.b().setVisibility(0);
                            a710Var3.a().setVisibility(8);
                        } else {
                            e6x e6xVar2 = trailDetailsRecordingListFragment.E;
                            Boolean bool2 = Boolean.FALSE;
                            e6xVar2.getClass();
                            e6xVar2.m(null, bool2);
                        }
                        break;
                }
                return Unit.a;
            }
        };
        x710 x710Var = this.j;
        if (x710Var == null) {
            Intrinsics.l("ugcStickySortTypeManager");
            throw null;
        }
        y710 y710Var = y710.e;
        Object obj = x710Var.a.get(y710Var);
        obj.getClass();
        v710 v710Var = (v710) new nhn(((w710) obj).b, (byte) 3).f();
        a710Var2.c().setSelection(list.indexOf(v710Var));
        x710 x710Var2 = this.j;
        if (x710Var2 == null) {
            Intrinsics.l("ugcStickySortTypeManager");
            throw null;
        }
        Object obj2 = x710Var2.a.get(y710Var);
        obj2.getClass();
        nhn nhnVar = ((w710) obj2).b;
        ll00 ll00Var = this.f;
        if (ll00Var == null) {
            Intrinsics.l("recordingWorker");
            throw null;
        }
        int iIntValue = ((Number) this.y.getValue()).intValue();
        long jA0 = a0();
        lqw lqwVar = new lqw(this, (byte) 26);
        List list3 = this.C;
        n710 n710Var = new n710(v93Var, nhnVar, ll00Var, lqwVar, nonscrollingVerticalLinearLayoutManager, list3, iIntValue, jA0, v710Var, r3, r4);
        n710.a("binding Paginator starting with " + v710Var);
        al5 al5Var = new al5();
        nhn nhnVar2 = new nhn(nhnVar, (byte) 1);
        v93 v93Var2 = new v93();
        al5Var.a(ln1.D0(new nhn(nhnVar2, (byte) 0).E(tvu.e), o710.a, null, null, new zd00(n710Var, v93Var2, (byte) 17), 6));
        HashMap map = new HashMap();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            map.put((v710) it2.next(), new ue5());
        }
        ozz ozzVar = new ozz(new gl00(n710Var, (byte) 27), (byte) 12);
        int i = egd.b;
        zgd zgdVarH = n710Var.a.i(ozzVar, i, i).h(new ozz(new l710(n710Var, (byte) 4), (byte) 14));
        egd egdVarH = nhnVar.H(fz2.LATEST);
        cid cidVar = cid.b;
        un8 un8Var = new un8(new cv5(), (byte) 15);
        cn1.u0(i, "bufferSize");
        egd egdVarI = new vhd(new ipr[]{new lgd(new ipr[]{zgdVarH, egdVarH}, un8Var, i), v93Var2}, b2).i(cn1.c, 2, i);
        i5e i5eVar = i5e.INSTANCE;
        cn1.d0(i5eVar, "collectionSupplier is null");
        iid iidVarK = new zgd(egdVarI, i5eVar, b2).k(i, true);
        qbz qbzVar = new qbz(new m710(n710Var, b2), (byte) 12);
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        chd chdVar = new chd(iidVarK, qbzVar, h5eVar, g5eVar);
        gif gifVar = tvu.e;
        uid uidVarQ = chdVar.q(gifVar);
        q0b q0bVar = tvu.a;
        ehn ehnVarW = new phn(new phn(new din(new vf3(uidVarQ.j(q0bVar), (byte) 5), new ozz(new l710(n710Var, (byte) 5), (byte) 15), (byte) 1), new qbz(new tc00(map, (byte) 8), (byte) 11), h5eVar, g5eVar).q(new ozz(new m710((byte) 1), (byte) 16)).s(new ozz(new l710(n710Var, (byte) 6), (byte) 17), Integer.MAX_VALUE), new qbz(new m710(n710Var, (byte) 3), (byte) 14), h5eVar, g5eVar).w(gifVar);
        String str = o710.a;
        al5Var.a(ln1.D0(ehnVarW, str, null, null, new l710(n710Var, (byte) 7), 6));
        byte b3 = 9;
        byte b4 = 10;
        qhn qhnVarE = new phn(new phn(new nhn(nhnVar2, (byte) 0).w(q0bVar), new qbz(new m710(n710Var, (byte) 4), b3), h5eVar, g5eVar).s(new ozz(new zd00(map, n710Var, (byte) 18), b3), Integer.MAX_VALUE).s(new ozz(new l710(n710Var, (byte) 0), b4), Integer.MAX_VALUE), new qbz(new gl00(n710Var, (byte) 28), b4), h5eVar, g5eVar).w(gifVar).E(gifVar);
        H.getClass();
        al5Var.a(ln1.D0(qhnVarE, "TrailDetailsRecordingListFragment", null, null, new l710(n710Var, (byte) 1), 6));
        al5Var.a(ln1.D0(new qin(new jjn(egc.s, n710Var.i, nhnVar2), new ozz(new gl00((byte) 29), (byte) 11), (byte) 0).E(gifVar).w(q0bVar).s(new ozz(new l710(n710Var, (byte) 2), HttpConstants.CR), Integer.MAX_VALUE).w(gifVar), str, null, null, new l710(n710Var, (byte) 3), 6));
        this.m.a(al5Var);
        a710Var2.c().setOnItemSelectedListener(new vt9(this, (byte) 3));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var2 = new un8(viewLifecycleOwner);
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new wxo(un8Var2, k7iVar, (ycd) this.E, (Continuation) null, (Object) w7fVar, (Object) this, (byte) 15), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new djq(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7iVar, (ycd) new nfd(this.D, new atu((c6x) this.p.getValue(), (byte) 7), new ay5((Object) this, (Object) v93Var, (Continuation) null, (byte) 5)), (Continuation) null, (Object) w7fVar, (byte) 28), 3);
    }
}
