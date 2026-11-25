package defpackage;

import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tu4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ContentListFragment c;

    public /* synthetic */ tu4(ContentListFragment contentListFragment, byte b) {
        this.b = b;
        this.c = contentListFragment;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0405  */
    /* JADX WARN: Code duplicated, block: B:106:0x0440  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b;
        re6 re6VarG0;
        String string;
        byte b2 = this.b;
        byte b3 = 5;
        Continuation continuation = null;
        ContentListFragment contentListFragment = this.c;
        switch (b2) {
            case 0:
                re6 re6VarG1 = contentListFragment.g0();
                ln1.f0(a930.G(re6VarG1), null, null, new xd6(re6VarG1, continuation, (byte) 4), 3);
                return Unit.a;
            case 1:
                wvh wvhVar = contentListFragment.n;
                if (wvhVar != null) {
                    return (vyx) wvhVar.get();
                }
                Intrinsics.l("lazySyncOrchestrationService");
                throw null;
            case 2:
                wvh wvhVar2 = contentListFragment.w;
                if (wvhVar2 != null) {
                    return (cd6) wvhVar2.get();
                }
                Intrinsics.l("contentListFragmentAnalyticsLoggerProvider");
                throw null;
            case 3:
                pw5 pw5Var = ContentListFragment.i1;
                el20 el20Var = contentListFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 4:
                pw5 pw5Var2 = ContentListFragment.i1;
                el20 el20Var2 = contentListFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 5:
                pw5 pw5Var3 = ContentListFragment.i1;
                el20 el20Var3 = contentListFragment.f;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 6:
                pw5 pw5Var4 = ContentListFragment.i1;
                el20 el20Var4 = contentListFragment.f;
                if (el20Var4 != null) {
                    return el20Var4;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 7:
                pw5 pw5Var5 = ContentListFragment.i1;
                i5z i5zVar = (i5z) contentListFragment.f0().p.b.getValue();
                if (i5zVar != null) {
                    Tooltip tooltip = i5zVar.a;
                    Tooltip.RouteUpload routeUpload = Tooltip.RouteUpload.INSTANCE;
                    if (Intrinsics.f(tooltip, routeUpload)) {
                        contentListFragment.f0().l4(routeUpload);
                    }
                }
                return Unit.a;
            case 8:
                final ContentListFragment contentListFragment2 = this.c;
                zn2 zn2Var = contentListFragment2.M;
                pw5 pw5Var6 = ContentListFragment.i1;
                byte b4 = 1;
                vnh vnhVarD0 = ln1.D0(ln1.n0(contentListFragment2.g0().X), "ContentListFragment", null, null, new rc6(contentListFragment2, b4), 6);
                l8i viewLifecycleOwner = contentListFragment2.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ut3.l0(vnhVarD0, viewLifecycleOwner);
                qzi qziVarE0 = contentListFragment2.e0();
                byte b5 = 0;
                if (qziVarE0 != null) {
                    if (!(qziVarE0 instanceof yyi) && !(qziVarE0 instanceof czi)) {
                        b = 4;
                        if (qziVarE0 instanceof kzi) {
                            contentListFragment2.j0();
                        }
                    } else if (contentListFragment2.e0().b) {
                        b = 4;
                        contentListFragment2.j0();
                    } else {
                        w7f w7fVar = new w7f();
                        w7fVar.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
                        dgh[] dghVarArr = ContentListFragment.y1;
                        dgh dghVar = dghVarArr[1];
                        zn2Var.getClass();
                        dghVar.getClass();
                        zn2Var.d = w7fVar;
                        contentListFragment2.d0().setAdapter((w7f) zn2Var.getValue(contentListFragment2, dghVarArr[1]));
                        contentListFragment2.b0().A.setRefreshing(false);
                        contentListFragment2.b0().A.setEnabled(false);
                        contentListFragment2.b0().B.setRefreshing(false);
                        contentListFragment2.b0().B.setEnabled(false);
                        wvh wvhVar3 = contentListFragment2.l;
                        if (wvhVar3 == null) {
                            Intrinsics.l("contentPagingGroupFactory");
                            throw null;
                        }
                        lh6 lh6Var = (lh6) wvhVar3.get();
                        Context contextRequireContext = contentListFragment2.requireContext();
                        contextRequireContext.getClass();
                        xe6 xe6Var = (xe6) contentListFragment2.Z.getValue();
                        re6 re6VarG2 = contentListFragment2.g0();
                        qzi qziVarE1 = contentListFragment2.e0();
                        lh6Var.getClass();
                        l8i l8iVar = lh6Var.a;
                        xe6Var.getClass();
                        qziVarE1.getClass();
                        m7i lifecycle = l8iVar.getLifecycle();
                        lng lngVar = new lng(xe6Var, lh6Var.d, (byte) 18);
                        qi5 qi5Var = new qi5((byte) 26);
                        l75 l75Var = lh6Var.c;
                        b = 4;
                        lyo lyoVar = new lyo(lifecycle, lh6.e, lngVar, qi5Var, contextRequireContext, new skd(vbh.B(l8iVar.getLifecycle()), l75Var.a, l75Var.b, "ContentListFragment"), null, null, 448);
                        oyo oyoVar = new oyo(l8iVar, lyoVar, new cn40(5, new r36((byte) 14)), new ai((Object) lh6Var, (Object) contextRequireContext, (Object) re6VarG2, (Object) qziVarE1, (byte) 7), null);
                        zn2 zn2Var2 = contentListFragment2.U;
                        dgh dghVar2 = dghVarArr[3];
                        zn2Var2.getClass();
                        dghVar2.getClass();
                        zn2Var2.d = lyoVar;
                        contentListFragment2.L = oyoVar;
                        w7f w7fVar2 = (w7f) zn2Var.getValue(contentListFragment2, dghVarArr[1]);
                        oyo oyoVar2 = contentListFragment2.L;
                        if (oyoVar2 == null) {
                            Intrinsics.l("pagedGroupManager");
                            throw null;
                        }
                        w7fVar2.a(oyoVar2);
                        l8i viewLifecycleOwner2 = contentListFragment2.getViewLifecycleOwner();
                        viewLifecycleOwner2.getClass();
                        un8 un8Var = new un8(viewLifecycleOwner2);
                        re6 re6VarG3 = contentListFragment2.g0();
                        qgn qgnVar = (qgn) contentListFragment2.N.getValue();
                        xyb xybVar = contentListFragment2.i;
                        if (xybVar == null) {
                            Intrinsics.l("exploreTileDownloadResourceManager");
                            throw null;
                        }
                        qin qinVarA = xybVar.a().a();
                        Context contextRequireContext2 = contentListFragment2.requireContext();
                        contextRequireContext2.getClass();
                        qgnVar.getClass();
                        x93 x93Var = re6VarG3.Z;
                        x93Var.getClass();
                        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new s36(un8Var, k7i.STARTED, (ycd) new nfd(nw4.r(re6VarG3.g.c(), a930.G(re6VarG3)), new vz2((ycd[]) CollectionsKt.M0(iz4.j(cn1.i(new nhn(x93Var, (byte) 0)), o41.t(new k0(re6VarG3.I.f, (byte) 18), 200L), cn1.i(re6VarG3.y1), cn1.i(qgnVar), cn1.i(qinVarA), re6VarG3.f.b(0L), re6VarG3.I1)).toArray(new ycd[0]), (byte) 2), new ay5(re6VarG3, contextRequireContext2, continuation, b4)), (Continuation) null, (Object) contentListFragment2, (byte) 4), 3);
                    }
                    re6VarG0 = contentListFragment2.g0();
                    if (!re6VarG0.C1.get()) {
                        re6VarG0.Y.g(Unit.a);
                    }
                    contentListFragment2.d0().requestLayout();
                    l8i viewLifecycleOwner3 = contentListFragment2.getViewLifecycleOwner();
                    viewLifecycleOwner3.getClass();
                    Continuation continuation2 = null;
                    ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new wc6(contentListFragment2, continuation2, b5), 3);
                    ln1.f0(nn1.H(contentListFragment2), null, null, new wc6(contentListFragment2, continuation2, (byte) 1), 3);
                    if (contentListFragment2.l0()) {
                        contentListFragment2.d0().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: tc6
                            @Override // android.view.View.OnScrollChangeListener
                            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                                pw5 pw5Var7 = ContentListFragment.i1;
                                view.getClass();
                                contentListFragment2.i0(view);
                            }
                        });
                        contentListFragment2.d0().post(new ig5(contentListFragment2, b));
                    }
                    contentListFragment2.b0().G.setContent(new gh5(true, -1731230812, new sc6(contentListFragment2, (byte) 1)));
                    contentListFragment2.b0().F.setContent(new gh5(true, -163392683, new sc6(contentListFragment2, b5)));
                    return Unit.a;
                }
                b = 4;
                contentListFragment2.j0();
                re6VarG0 = contentListFragment2.g0();
                if (!re6VarG0.C1.get()) {
                    re6VarG0.Y.g(Unit.a);
                }
                contentListFragment2.d0().requestLayout();
                l8i viewLifecycleOwner4 = contentListFragment2.getViewLifecycleOwner();
                viewLifecycleOwner4.getClass();
                Continuation continuation3 = null;
                ln1.f0(vbh.B(viewLifecycleOwner4.getLifecycle()), null, null, new wc6(contentListFragment2, continuation3, b5), 3);
                ln1.f0(nn1.H(contentListFragment2), null, null, new wc6(contentListFragment2, continuation3, (byte) 1), 3);
                if (contentListFragment2.l0()) {
                    contentListFragment2.d0().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: tc6
                        @Override // android.view.View.OnScrollChangeListener
                        public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                            pw5 pw5Var7 = ContentListFragment.i1;
                            view.getClass();
                            contentListFragment2.i0(view);
                        }
                    });
                    contentListFragment2.d0().post(new ig5(contentListFragment2, b));
                }
                contentListFragment2.b0().G.setContent(new gh5(true, -1731230812, new sc6(contentListFragment2, (byte) 1)));
                contentListFragment2.b0().F.setContent(new gh5(true, -163392683, new sc6(contentListFragment2, b5)));
                return Unit.a;
            case 9:
                pw5 pw5Var7 = ContentListFragment.i1;
                contentListFragment.f0().v2(Tooltip.RouteUpload.INSTANCE);
                return Unit.a;
            case 10:
                pw5 pw5Var8 = ContentListFragment.i1;
                a4y a4yVar = contentListFragment.h;
                if (a4yVar == null) {
                    Intrinsics.l("systemListMonitor");
                    throw null;
                }
                v93 v93Var = a4yVar.h;
                v93Var.getClass();
                return xc5.b(new vf3(v93Var, b3));
            case 11:
                pw5 pw5Var9 = ContentListFragment.i1;
                contentListFragment.f0().E6(a.c(Tooltip.RouteUpload.INSTANCE));
                return Unit.a;
            case 12:
                pw5 pw5Var10 = ContentListFragment.i1;
                Bundle arguments = contentListFragment.getArguments();
                if (arguments != null && (string = arguments.getString("arg:config")) != null) {
                    t8h t8hVar = u8h.d;
                    t8hVar.getClass();
                    qzi qziVar = (qzi) t8hVar.b(qzi.Companion.serializer(), string);
                    if (qziVar != null) {
                        return qziVar;
                    }
                }
                k530.f("arg:config is required");
                return null;
            case 13:
                pw5 pw5Var11 = ContentListFragment.i1;
                Resources resources = contentListFragment.getResources();
                resources.getClass();
                re6 re6VarG4 = contentListFragment.g0();
                Context contextRequireContext3 = contentListFragment.requireContext();
                contextRequireContext3.getClass();
                un8 un8Var2 = new un8((Object) contentListFragment, (byte) 29);
                hm2 hm2Var = contentListFragment.g;
                if (hm2Var == null) {
                    Intrinsics.l("authenticationManager");
                    throw null;
                }
                long jP = hm2Var.k.p();
                jb6 jb6Var = contentListFragment.j;
                if (jb6Var == null) {
                    Intrinsics.l("contentDownloadStatusResourceProvider");
                    throw null;
                }
                if (jb6Var == null) {
                    Intrinsics.l("contentDownloadStatusResourceProvider");
                    throw null;
                }
                WeakReference weakReference = new WeakReference(contentListFragment.T);
                n640 n640Var = contentListFragment.k;
                if (n640Var == null) {
                    Intrinsics.l("cardActionListenersProvider");
                    throw null;
                }
                Resources resources2 = contentListFragment.getResources();
                resources2.getClass();
                df6 df6Var = new df6(resources2.getDimensionPixelOffset(R.dimen.space_16));
                gv10 gv10Var = contentListFragment.m;
                if (gv10Var == null) {
                    Intrinsics.l("nullStateAnalyticsLogger");
                    throw null;
                }
                owm owmVar = new owm(contentListFragment.c0());
                bw4 bw4VarC0 = contentListFragment.c0();
                Object value = contentListFragment.u.getValue();
                value.getClass();
                Object value2 = contentListFragment.x.getValue();
                value2.getClass();
                cd6 cd6Var = (cd6) value2;
                eyv eyvVar = contentListFragment.z;
                if (eyvVar == null) {
                    Intrinsics.l("shareAnimationShownUsecase");
                    throw null;
                }
                mlw mlwVar = contentListFragment.B;
                if (mlwVar != null) {
                    return new xe6(resources, re6VarG4, contextRequireContext3, un8Var2, jP, jb6Var, jb6Var, weakReference, n640Var, df6Var, gv10Var, owmVar, bw4VarC0, cd6Var, eyvVar, mlwVar, (g1s) contentListFragment.g0().Q.g, (e6x) contentListFragment.g0().R.e, (e6x) contentListFragment.g0().S.g);
                }
                Intrinsics.l("smartDownloadDelegate");
                throw null;
            case 14:
                wvh wvhVar4 = contentListFragment.p;
                if (wvhVar4 != null) {
                    return (qvv) wvhVar4.get();
                }
                Intrinsics.l("lazySetupCollabListsUseCase");
                throw null;
            case 15:
                wvh wvhVar5 = contentListFragment.r;
                if (wvhVar5 != null) {
                    return (uvv) wvhVar5.get();
                }
                Intrinsics.l("lazySetupMapButtonUseCase");
                throw null;
            case 16:
                wvh wvhVar6 = contentListFragment.t;
                if (wvhVar6 != null) {
                    return (yle) wvhVar6.get();
                }
                Intrinsics.l("appNavAnalyticsProvider");
                throw null;
            default:
                Context contextRequireContext4 = contentListFragment.requireContext();
                contextRequireContext4.getClass();
                TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(contextRequireContext4);
                int i = HomepageActivity.O1;
                ezf ezfVar = ezf.Default;
                ezfVar.getClass();
                Intent intent = new Intent(contextRequireContext4, (Class<?>) HomepageActivity.class);
                intent.putExtra("HomepageLauncherOriginKey", ezfVar.ordinal());
                taskStackBuilderCreate.addNextIntent(intent);
                taskStackBuilderCreate.startActivities();
                return Unit.a;
        }
    }
}
