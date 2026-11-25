package com.alltrails.cmty.collab.lists.ui.decisiondrawer;

import android.os.Bundle;
import android.view.View;
import com.alltrails.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import com.alltrails.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment;
import defpackage.bw4;
import defpackage.dfh;
import defpackage.e1s;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.gl;
import defpackage.hu4;
import defpackage.jg2;
import defpackage.k7i;
import defpackage.kf60;
import defpackage.ku4;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.r0;
import defpackage.rk5;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.wce;
import defpackage.xvh;
import defpackage.ycd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/decisiondrawer/CollabListDecisionDrawerFragment;", "Lcom/alltrails/infra/ui/compose/material/bottomsheet/legacy/ComposeBottomSheetFragment;", "<init>", "()V", "Lku4;", "viewState", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CollabListDecisionDrawerFragment extends ComposeBottomSheetFragment {
    public static final /* synthetic */ int w = 0;
    public final g7 u;
    public final xvh v;

    public CollabListDecisionDrawerFragment() {
        final byte b = 0;
        final byte b2 = 1;
        this.u = new g7(tos.a.b(bw4.class), new hu4(this, b), new Function0(this) { // from class: gu4
            public final /* synthetic */ CollabListDecisionDrawerFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                CollabListDecisionDrawerFragment collabListDecisionDrawerFragment = this.c;
                switch (b3) {
                    case 0:
                        int i = CollabListDecisionDrawerFragment.w;
                        el20 el20Var = collabListDecisionDrawerFragment.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = CollabListDecisionDrawerFragment.w;
                        Bundle arguments = collabListDecisionDrawerFragment.getArguments();
                        if (arguments != null) {
                            return Boolean.valueOf(arguments.getBoolean("CollabListDecisionDrawerFragment.ArgKeys.IsUserCollaborator"));
                        }
                        k530.f("Cannot show decision drawer without mode specified!");
                        return null;
                }
            }
        }, new hu4(this, b2));
        this.v = myh.a(f2i.NONE, new Function0(this) { // from class: gu4
            public final /* synthetic */ CollabListDecisionDrawerFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                CollabListDecisionDrawerFragment collabListDecisionDrawerFragment = this.c;
                switch (b3) {
                    case 0:
                        int i = CollabListDecisionDrawerFragment.w;
                        el20 el20Var = collabListDecisionDrawerFragment.r;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = CollabListDecisionDrawerFragment.w;
                        Bundle arguments = collabListDecisionDrawerFragment.getArguments();
                        if (arguments != null) {
                            return Boolean.valueOf(arguments.getBoolean("CollabListDecisionDrawerFragment.ArgKeys.IsUserCollaborator"));
                        }
                        k530.f("Cannot show decision drawer without mode specified!");
                        return null;
                }
            }
        });
    }

    @Override // com.alltrails.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1472125730);
        int i2 = (wceVar.h(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            g7 g7Var = this.u;
            ku4 ku4Var = (ku4) ut3.d0(((bw4) g7Var.getValue()).v, wceVar, 0).getValue();
            boolean zBooleanValue = ((Boolean) this.v.getValue()).booleanValue();
            bw4 bw4Var = (bw4) g7Var.getValue();
            boolean zJ = wceVar.j(bw4Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new jg2(0, bw4Var, bw4.class, "onAddCollaboratorsClicked", "onAddCollaboratorsClicked()V", 0, (byte) 9);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            bw4 bw4Var2 = (bw4) g7Var.getValue();
            boolean zJ2 = wceVar.j(bw4Var2);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new jg2(0, bw4Var2, bw4.class, "shareList", "shareList()V", 0, (byte) 10);
                wceVar.R0(objO1);
            }
            kf60.p(ku4Var, zBooleanValue, function0, (Function0) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 19);
        }
    }

    @Override // com.alltrails.infra.ui.compose.material.bottomsheet.legacy.ComposeBottomSheetFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        e1s e1sVar = ((bw4) this.u.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8VarC, k7i.RESUMED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 12), 3);
    }
}
