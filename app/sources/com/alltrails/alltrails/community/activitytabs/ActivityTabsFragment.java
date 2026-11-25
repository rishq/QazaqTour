package com.alltrails.alltrails.community.activitytabs;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.dl;
import defpackage.eh4;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gl;
import defpackage.hl;
import defpackage.i75;
import defpackage.il;
import defpackage.jm;
import defpackage.k7i;
import defpackage.l0;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nhf;
import defpackage.p45;
import defpackage.r0;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.uos;
import defpackage.v9n;
import defpackage.vbh;
import defpackage.vlf;
import defpackage.vo6;
import defpackage.wvh;
import defpackage.xb;
import defpackage.xvh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/community/activitytabs/ActivityTabsFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "Lv9n;", "<init>", "()V", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ActivityTabsFragment extends BaseFragment implements v9n {
    public dl f;
    public final g7 g;
    public final g7 h;
    public final xvh i;

    public ActivityTabsFragment() {
        uos uosVar = tos.a;
        final byte b = 0;
        final byte b2 = 1;
        this.g = p45.z(this, uosVar.b(jm.class), new il(this, (byte) 0), new il(this, (byte) 1));
        this.h = new g7(uosVar.b(i75.class), new hl(this, (byte) 0), new Function0(this) { // from class: el
            public final /* synthetic */ ActivityTabsFragment c;

            {
                this.c = this;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 java.lang.Object, still in use, count: 2, list:
                  (r3v6 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v6 java.lang.Object) binds: [B:12:0x0037, B:26:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v6 java.lang.Object) from 0x002a: CHECK_CAST (al) (r3v6 java.lang.Object)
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
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    r5 = this;
                    byte r0 = r2
                    com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment r5 = r5.c
                    switch(r0) {
                        case 0: goto L59;
                        default: goto L7;
                    }
                L7:
                    android.os.Bundle r5 = r5.requireArguments()
                    r5.getClass()
                    java.lang.String r0 = "activity_tabs_initial_tab_id"
                    java.lang.String r0 = r5.getString(r0)
                    r1 = 0
                    if (r0 == 0) goto L3b
                    wra r2 = defpackage.al.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L1f:
                    boolean r3 = r2.hasNext()
                    if (r3 == 0) goto L37
                    java.lang.Object r3 = r2.next()
                    r4 = r3
                    al r4 = (defpackage.al) r4
                    java.lang.String r4 = r4.name()
                    boolean r4 = kotlin.jvm.internal.Intrinsics.f(r4, r0)
                    if (r4 == 0) goto L1f
                    goto L38
                L37:
                    r3 = r1
                L38:
                    al r3 = (defpackage.al) r3
                    goto L3c
                L3b:
                    r3 = r1
                L3c:
                    if (r3 == 0) goto L51
                    java.lang.String r0 = "activity_tabs_initial_tab_arguments"
                    android.os.Bundle r5 = r5.getBundle(r0)
                    if (r5 != 0) goto L48
                    android.os.Bundle r5 = android.os.Bundle.EMPTY
                L48:
                    kotlin.Pair r0 = new kotlin.Pair
                    r0.<init>(r3, r5)
                    java.util.Map r1 = defpackage.rjk.b(r0)
                L51:
                    if (r1 != 0) goto L58
                    aaa r1 = defpackage.aaa.b
                    r1.getClass()
                L58:
                    return r1
                L59:
                    dl r5 = r5.a0()
                    java.lang.Object r5 = r5.c
                    el20 r5 = (defpackage.el20) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.el.invoke():java.lang.Object");
            }
        }, new hl(this, (byte) 1));
        this.i = myh.a(f2i.NONE, new Function0(this) { // from class: el
            public final /* synthetic */ ActivityTabsFragment c;

            {
                this.c = this;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v6 java.lang.Object, still in use, count: 2, list:
                  (r3v6 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v6 java.lang.Object) binds: [B:12:0x0037, B:26:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v6 java.lang.Object) from 0x002a: CHECK_CAST (al) (r3v6 java.lang.Object)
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
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    r5 = this;
                    byte r0 = r2
                    com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment r5 = r5.c
                    switch(r0) {
                        case 0: goto L59;
                        default: goto L7;
                    }
                L7:
                    android.os.Bundle r5 = r5.requireArguments()
                    r5.getClass()
                    java.lang.String r0 = "activity_tabs_initial_tab_id"
                    java.lang.String r0 = r5.getString(r0)
                    r1 = 0
                    if (r0 == 0) goto L3b
                    wra r2 = defpackage.al.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L1f:
                    boolean r3 = r2.hasNext()
                    if (r3 == 0) goto L37
                    java.lang.Object r3 = r2.next()
                    r4 = r3
                    al r4 = (defpackage.al) r4
                    java.lang.String r4 = r4.name()
                    boolean r4 = kotlin.jvm.internal.Intrinsics.f(r4, r0)
                    if (r4 == 0) goto L1f
                    goto L38
                L37:
                    r3 = r1
                L38:
                    al r3 = (defpackage.al) r3
                    goto L3c
                L3b:
                    r3 = r1
                L3c:
                    if (r3 == 0) goto L51
                    java.lang.String r0 = "activity_tabs_initial_tab_arguments"
                    android.os.Bundle r5 = r5.getBundle(r0)
                    if (r5 != 0) goto L48
                    android.os.Bundle r5 = android.os.Bundle.EMPTY
                L48:
                    kotlin.Pair r0 = new kotlin.Pair
                    r0.<init>(r3, r5)
                    java.util.Map r1 = defpackage.rjk.b(r0)
                L51:
                    if (r1 != 0) goto L58
                    aaa r1 = defpackage.aaa.b
                    r1.getClass()
                L58:
                    return r1
                L59:
                    dl r5 = r5.a0()
                    java.lang.Object r5 = r5.c
                    el20 r5 = (defpackage.el20) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.el.invoke():java.lang.Object");
            }
        });
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final dl a0() {
        dl dlVar = this.f;
        if (dlVar != null) {
            return dlVar;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context context = layoutInflater.getContext();
        context.getClass();
        ComposeView composeView = new ComposeView(context, null, 6);
        composeView.setId(R.id.activity_tabs_compose_view);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -470293097, new r0(this, (byte) 2)));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        nhf nhfVar = (nhf) ((wvh) a0().k).get();
        nhfVar.getClass();
        nhfVar.a.h(strArr, iArr);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(false);
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((i75) this.h.getValue()).m;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7i.STARTED, eh4Var, (Continuation) null, this, (byte) 0), 3);
    }

    @Override // defpackage.v9n
    public final Object t(l0 l0Var) {
        Object objA = ((nhf) ((wvh) a0().k).get()).a(l0Var);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
