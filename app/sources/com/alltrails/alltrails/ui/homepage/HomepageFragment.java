package com.alltrails.alltrails.ui.homepage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import defpackage.a01;
import defpackage.al5;
import defpackage.aqu;
import defpackage.ayf;
import defpackage.bi6;
import defpackage.bpg;
import defpackage.byf;
import defpackage.c0g;
import defpackage.c56;
import defpackage.c6j;
import defpackage.cn1;
import defpackage.dgh;
import defpackage.dne;
import defpackage.e1s;
import defpackage.e78;
import defpackage.el20;
import defpackage.f000;
import defpackage.f2i;
import defpackage.fx7;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gvb;
import defpackage.gzf;
import defpackage.h7z;
import defpackage.hvb;
import defpackage.hxf;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.ip8;
import defpackage.isg;
import defpackage.j740;
import defpackage.jp8;
import defpackage.jz;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.kxf;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mxf;
import defpackage.myh;
import defpackage.nfd;
import defpackage.nhn;
import defpackage.nn1;
import defpackage.ntd;
import defpackage.ob3;
import defpackage.ofy;
import defpackage.ozq;
import defpackage.p23;
import defpackage.p45;
import defpackage.q3c;
import defpackage.q5z;
import defpackage.qgn;
import defpackage.rbc;
import defpackage.rr4;
import defpackage.rxf;
import defpackage.tbb;
import defpackage.tos;
import defpackage.tvu;
import defpackage.u;
import defpackage.um2;
import defpackage.un8;
import defpackage.unf;
import defpackage.uos;
import defpackage.uq50;
import defpackage.us5;
import defpackage.v93;
import defpackage.vbh;
import defpackage.vnh;
import defpackage.vo6;
import defpackage.vxf;
import defpackage.vzf;
import defpackage.wvh;
import defpackage.x93;
import defpackage.xvh;
import defpackage.xxf;
import defpackage.ycd;
import defpackage.yk6;
import defpackage.yxf;
import defpackage.yzf;
import defpackage.zn2;
import defpackage.zxf;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/alltrails/alltrails/ui/homepage/HomepageFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lkxf;", "Lgzf;", "<init>", "()V", "c56", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HomepageFragment extends BaseFragment implements kxf, gzf {
    public final g7 A;
    public final g7 B;
    public final xvh C;
    public final zn2 D;
    public final c56 E;
    public int F;
    public tbb f;
    public hz0 g;
    public el20 h;
    public aqu i;
    public c6j j;
    public wvh k;
    public final xvh l;
    public jp8 m;
    public ntd n;
    public dne o;
    public ofy p;
    public fx7 q;
    public f000 r;
    public final g7 s;
    public final x93 t;
    public final x93 u;
    public final al5 v;
    public final al5 w;
    public final g7 x;
    public final g7 y;
    public final g7 z;
    public static final /* synthetic */ dgh[] H = {new khl(HomepageFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/HomepageFrameBinding;", 0)};
    public static final c56 G = new c56((byte) 10);

    public HomepageFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: oxf
            public final /* synthetic */ HomepageFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                HomepageFragment homepageFragment = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = homepageFragment.k;
                        if (wvhVar != null) {
                            return (ob3) wvhVar.get();
                        }
                        Intrinsics.l("bindFloatingMapButtonProvider");
                        throw null;
                    case 1:
                        c56 c56Var = HomepageFragment.G;
                        el20 el20Var = homepageFragment.h;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        c56 c56Var2 = HomepageFragment.G;
                        el20 el20Var2 = homepageFragment.h;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 3:
                        c56 c56Var3 = HomepageFragment.G;
                        el20 el20Var3 = homepageFragment.h;
                        if (el20Var3 != null) {
                            return el20Var3;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        c56 c56Var4 = HomepageFragment.G;
                        return cn1.j(homepageFragment.b0().I6(), h.b).w(tvu.e);
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.l = myh.a(f2iVar, function0);
        final byte b2 = 1;
        Function0 function1 = new Function0(this) { // from class: oxf
            public final /* synthetic */ HomepageFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                HomepageFragment homepageFragment = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = homepageFragment.k;
                        if (wvhVar != null) {
                            return (ob3) wvhVar.get();
                        }
                        Intrinsics.l("bindFloatingMapButtonProvider");
                        throw null;
                    case 1:
                        c56 c56Var = HomepageFragment.G;
                        el20 el20Var = homepageFragment.h;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        c56 c56Var2 = HomepageFragment.G;
                        el20 el20Var2 = homepageFragment.h;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 3:
                        c56 c56Var3 = HomepageFragment.G;
                        el20 el20Var3 = homepageFragment.h;
                        if (el20Var3 != null) {
                            return el20Var3;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        c56 c56Var4 = HomepageFragment.G;
                        return cn1.j(homepageFragment.b0().I6(), h.b).w(tvu.e);
                }
            }
        };
        uos uosVar = tos.a;
        this.s = new g7(uosVar.b(hxf.class), new zxf(this, b), function1, new zxf(this, b2));
        this.t = x93.J(Boolean.FALSE);
        v93.r(0);
        this.u = new x93();
        this.v = new al5();
        this.w = new al5();
        final byte b3 = 2;
        this.x = p45.z(this, uosVar.b(c.class), new vxf(this, b2), new vxf(this, b3));
        final byte b4 = 3;
        this.y = new g7(uosVar.b(vzf.class), new zxf(this, b3), new Function0(this) { // from class: oxf
            public final /* synthetic */ HomepageFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b3;
                HomepageFragment homepageFragment = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = homepageFragment.k;
                        if (wvhVar != null) {
                            return (ob3) wvhVar.get();
                        }
                        Intrinsics.l("bindFloatingMapButtonProvider");
                        throw null;
                    case 1:
                        c56 c56Var = HomepageFragment.G;
                        el20 el20Var = homepageFragment.h;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        c56 c56Var2 = HomepageFragment.G;
                        el20 el20Var2 = homepageFragment.h;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 3:
                        c56 c56Var3 = HomepageFragment.G;
                        el20 el20Var3 = homepageFragment.h;
                        if (el20Var3 != null) {
                            return el20Var3;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        c56 c56Var4 = HomepageFragment.G;
                        return cn1.j(homepageFragment.b0().I6(), h.b).w(tvu.e);
                }
            }
        }, new zxf(this, b4));
        final byte b5 = 4;
        byte b6 = 5;
        this.z = new g7(uosVar.b(q3c.class), new zxf(this, b5), new Function0(this) { // from class: oxf
            public final /* synthetic */ HomepageFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b4;
                HomepageFragment homepageFragment = this.c;
                switch (b7) {
                    case 0:
                        wvh wvhVar = homepageFragment.k;
                        if (wvhVar != null) {
                            return (ob3) wvhVar.get();
                        }
                        Intrinsics.l("bindFloatingMapButtonProvider");
                        throw null;
                    case 1:
                        c56 c56Var = HomepageFragment.G;
                        el20 el20Var = homepageFragment.h;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        c56 c56Var2 = HomepageFragment.G;
                        el20 el20Var2 = homepageFragment.h;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 3:
                        c56 c56Var3 = HomepageFragment.G;
                        el20 el20Var3 = homepageFragment.h;
                        if (el20Var3 != null) {
                            return el20Var3;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        c56 c56Var4 = HomepageFragment.G;
                        return cn1.j(homepageFragment.b0().I6(), h.b).w(tvu.e);
                }
            }
        }, new zxf(this, b6));
        this.A = p45.z(this, uosVar.b(hvb.class), new vxf(this, b4), new vxf(this, b5));
        this.B = new g7(uosVar.b(q5z.class), new ayf(this, b), new vxf(this, b6), new ayf(this, b2));
        this.C = myh.a(f2iVar, new Function0(this) { // from class: oxf
            public final /* synthetic */ HomepageFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b5;
                HomepageFragment homepageFragment = this.c;
                switch (b7) {
                    case 0:
                        wvh wvhVar = homepageFragment.k;
                        if (wvhVar != null) {
                            return (ob3) wvhVar.get();
                        }
                        Intrinsics.l("bindFloatingMapButtonProvider");
                        throw null;
                    case 1:
                        c56 c56Var = HomepageFragment.G;
                        el20 el20Var = homepageFragment.h;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        c56 c56Var2 = HomepageFragment.G;
                        el20 el20Var2 = homepageFragment.h;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 3:
                        c56 c56Var3 = HomepageFragment.G;
                        el20 el20Var3 = homepageFragment.h;
                        if (el20Var3 != null) {
                            return el20Var3;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        c56 c56Var4 = HomepageFragment.G;
                        return cn1.j(homepageFragment.b0().I6(), h.b).w(tvu.e);
                }
            }
        });
        this.D = e78.h(this);
        this.E = new c56((byte) 20);
        this.F = 1;
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final byf a0() {
        return (byf) this.D.getValue(this, H[0]);
    }

    public final q3c b0() {
        return (q3c) this.z.getValue();
    }

    public final HomepageActivity c0() {
        q activity = getActivity();
        HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
        if (homepageActivity != null) {
            return homepageActivity;
        }
        throw new HomepageActivityDependencyListenerNotAvailableException();
    }

    public final c d0() {
        return (c) this.x.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(String str, yk6 yk6Var) {
        yxf yxfVar;
        if (yk6Var instanceof yxf) {
            yxfVar = (yxf) yk6Var;
            int i = yxfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yxfVar.k = i - Level.ALL_INT;
            } else {
                yxfVar = new yxf(this, yk6Var);
            }
        } else {
            yxfVar = new yxf(this, yk6Var);
        }
        Object objA = yxfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yxfVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            ntd ntdVar = this.n;
            if (ntdVar == null) {
                Intrinsics.l("forYouTabEnabled");
                throw null;
            }
            yxfVar.h = str;
            yxfVar.k = 1;
            objA = ntdVar.a(yxfVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = yxfVar.h;
            hzg.W(objA);
        }
        Pair pair = ((Boolean) objA).booleanValue() ? new Pair(bi6.ListsUi, rr4.l("partner_collections/", str)) : new Pair(bi6.Partner, str);
        bi6 bi6Var = (bi6) pair.b;
        String str2 = (String) pair.c;
        int i3 = InspirationalContentActivity.f;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        startActivity(us5.b(contextRequireContext, bi6Var, str2, bpg.SearchResults, false, 48));
        return Unit.a;
    }

    public final ofy getTelemetry() {
        ofy ofyVar = this.p;
        if (ofyVar != null) {
            return ofyVar;
        }
        Intrinsics.l("telemetry");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        yzf.HomepageOnCreate.startWith(getTelemetry(), new um2(this, bundle, (byte) 7));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final byte b = 0;
        View viewInflate = layoutInflater.inflate(R.layout.homepage_frame, viewGroup, false);
        int i = R.id.compose_toast;
        Continuation continuation = null;
        if (((ComposeView) h7z.a(viewInflate, R.id.compose_toast)) != null) {
            i = R.id.explore_list_tooltip_layer;
            ComposeView composeView = (ComposeView) h7z.a(viewInflate, R.id.explore_list_tooltip_layer);
            if (composeView != null) {
                i = R.id.homepageContentPlaceholder;
                FragmentContainerView fragmentContainerView = (FragmentContainerView) h7z.a(viewInflate, R.id.homepageContentPlaceholder);
                if (fragmentContainerView != null) {
                    i = R.id.homepageHeader;
                    if (((ComposeView) h7z.a(viewInflate, R.id.homepageHeader)) != null) {
                        i = R.id.mapCtaTooltipAnchor;
                        ComposeView composeView2 = (ComposeView) h7z.a(viewInflate, R.id.mapCtaTooltipAnchor);
                        if (composeView2 != null) {
                            i = R.id.mapFloatingActionButton;
                            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) h7z.a(viewInflate, R.id.mapFloatingActionButton);
                            if (extendedFloatingActionButton != null) {
                                i = R.id.skeleton_loader;
                                ComposeView composeView3 = (ComposeView) h7z.a(viewInflate, R.id.skeleton_loader);
                                if (composeView3 != null) {
                                    i = R.id.v11MigrationDialogHost;
                                    ComposeView composeView4 = (ComposeView) h7z.a(viewInflate, R.id.v11MigrationDialogHost);
                                    if (composeView4 != null) {
                                        byf byfVar = new byf((FrameLayout) viewInflate, composeView, fragmentContainerView, composeView2, extendedFloatingActionButton, composeView3, composeView4);
                                        dgh dghVar = H[0];
                                        zn2 zn2Var = this.D;
                                        zn2Var.getClass();
                                        dghVar.getClass();
                                        zn2Var.d = byfVar;
                                        ln1.f0(nn1.H(this), null, null, new xxf(b, this, continuation), 3);
                                        l8i viewLifecycleOwner = getViewLifecycleOwner();
                                        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
                                        ycd ycdVarV = j740.v(new gvb(d0().d.d, (byte) 28));
                                        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new rxf(un8VarC, k7i.RESUMED, ycdVarV, null, this, (byte) 1), 3);
                                        ob3 ob3Var = (ob3) this.l.getValue();
                                        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
                                        viewLifecycleOwner2.getClass();
                                        g1s g1sVar = d0().J;
                                        ExtendedFloatingActionButton extendedFloatingActionButton2 = a0().e;
                                        ob3Var.getClass();
                                        g1sVar.getClass();
                                        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new a01(new un8(viewLifecycleOwner2), k7i.STARTED, (ycd) g1sVar, (Continuation) null, (Object) extendedFloatingActionButton2, (Object) ob3Var, (byte) 4), 3);
                                        qgn qgnVar = (qgn) this.C.getValue();
                                        qgnVar.getClass();
                                        HomepageState.Default r1 = HomepageState.Default.c;
                                        vnh vnhVarD0 = ln1.D0(new nhn(ln1.I(qgnVar.z(new Pair(r1, r1), new rbc((byte) 26)), this.t), (byte) 0).w(tvu.e), "HomepageFragment", null, null, new Function1(this) { // from class: nxf
                                            public final /* synthetic */ HomepageFragment c;

                                            {
                                                this.c = this;
                                            }

                                            /* JADX WARN: Code duplicated, block: B:125:0x0352  */
                                            /* JADX WARN: Code duplicated, block: B:130:0x0360  */
                                            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                                                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v4 java.lang.Object, still in use, count: 2, list:
                                                  (r4v4 java.lang.Object) from 0x034e: PHI (r4 I:??) = (r4v2 java.lang.Object), (r4v4 java.lang.Object) binds: [B:122:0x034d, B:149:0x034e] A[DONT_GENERATE, DONT_INLINE]
                                                  (r4v4 java.lang.Object) from 0x0344: CHECK_CAST (androidx.fragment.app.Fragment) (r4v4 java.lang.Object)
                                                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                                                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                                                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                                                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                                                	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                                                */
                                            @Override // kotlin.jvm.functions.Function1
                                            public final java.lang.Object invoke(java.lang.Object r25) {
                                                /*
                                                    Method dump skipped, instruction units count: 896
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: defpackage.nxf.invoke(java.lang.Object):java.lang.Object");
                                            }
                                        }, 6);
                                        al5 al5Var = this.w;
                                        al5Var.getClass();
                                        al5Var.a(vnhVarD0);
                                        a0().e.setExtendMotionSpecResource(R.animator.homepage_map_fab_expand);
                                        a0().e.setShrinkMotionSpecResource(R.animator.homepage_map_fab_shrink);
                                        final byte b2 = 1;
                                        ln1.f0(nn1.H(this), null, null, new xxf(b2, this, continuation), 3);
                                        al5Var.a(ln1.D0(this.u, "HomepageFragment", null, null, new Function1(this) { // from class: nxf
                                            public final /* synthetic */ HomepageFragment c;

                                            {
                                                this.c = this;
                                            }

                                            /* JADX WARN: Code duplicated, block: B:125:0x0352  */
                                            /* JADX WARN: Code duplicated, block: B:130:0x0360  */
                                            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                                                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v4 java.lang.Object, still in use, count: 2, list:
                                                  (r4v4 java.lang.Object) from 0x034e: PHI (r4 I:??) = (r4v2 java.lang.Object), (r4v4 java.lang.Object) binds: [B:122:0x034d, B:149:0x034e] A[DONT_GENERATE, DONT_INLINE]
                                                  (r4v4 java.lang.Object) from 0x0344: CHECK_CAST (androidx.fragment.app.Fragment) (r4v4 java.lang.Object)
                                                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                                                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                                                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                                                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                                                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                                                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                                                */
                                            @Override // kotlin.jvm.functions.Function1
                                            public final java.lang.Object invoke(java.lang.Object r25) {
                                                /*
                                                    Method dump skipped, instruction units count: 896
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: defpackage.nxf.invoke(java.lang.Object):java.lang.Object");
                                            }
                                        }, 6));
                                        FrameLayout frameLayout = a0().a;
                                        frameLayout.getClass();
                                        return frameLayout;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.v.d();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.w.d();
        super.onDestroyView();
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.t.g(Boolean.FALSE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.g;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        hz0Var.b(new c0g());
        this.t.g(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("saved_state", (Parcelable) b0().I6().b.getValue());
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        e1s e1sVar = ((vzf) this.y.getValue()).c.e;
        k7i k7iVar = k7i.STARTED;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new p23(un8VarC, k7iVar, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 4), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        un8 un8VarC2 = u.c(viewLifecycleOwner2, viewLifecycleOwner2);
        e1s e1sVar2 = d0().c.e;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new rxf(un8VarC2, k7i.RESUMED, e1sVar2, null, this, (byte) 0), 3);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        un8 un8VarC3 = u.c(viewLifecycleOwner3, viewLifecycleOwner3);
        jp8 jp8Var = this.m;
        if (jp8Var == null) {
            Intrinsics.l("defaultMapTypePreference");
            throw null;
        }
        ozq ozqVar = jp8Var.a;
        Boolean bool = (Boolean) jp8Var.d.getValue(jp8Var, jp8.e[1]);
        bool.getClass();
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new rxf(un8VarC3, k7iVar, ozqVar.b(ip8.b, bool), continuation, this, (byte) 2), 3);
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        un8 un8VarC4 = u.c(viewLifecycleOwner4, viewLifecycleOwner4);
        x93 x93Var = c0().C1;
        x93Var.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner4.getLifecycle()), null, null, new unf(un8VarC4, k7iVar, (ycd) cn1.i(new nhn(x93Var, (byte) 1)), continuation, (Object) this, (byte) 1), 3);
        ComposeView composeView = a0().d;
        ComposeView composeView2 = a0().b;
        composeView.setContent(new gh5(true, 188355869, new mxf(this, (byte) 0)));
        uq50.O(new nfd(((hvb) this.A.getValue()).D6(), d0().J, new jz(this, composeView2, null)), nn1.H(this));
    }
}
