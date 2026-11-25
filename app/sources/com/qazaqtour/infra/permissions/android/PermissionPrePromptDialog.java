package com.qazaqtour.infra.permissions.android;

import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.c4p;
import defpackage.f6s;
import defpackage.myh;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.szr;
import defpackage.tb60;
import defpackage.uwp;
import defpackage.uyr;
import defpackage.v2y;
import defpackage.vwp;
import defpackage.wce;
import defpackage.xwp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/infra/permissions/android/PermissionPrePromptDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "xwp", "infra-permissions-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PermissionPrePromptDialog extends ComposeHostDialogFragment {
    public static final xwp u = new xwp();
    public Function1 s = new c4p(26);
    public final v2y t = myh.b(new uwp(this, 2));

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-343016345);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b = 0;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            v2y v2yVar = this.t;
            bpy bpyVar = new bpy(((uyr) v2yVar.getValue()).a);
            bpy bpyVar2 = new bpy(((uyr) v2yVar.getValue()).b);
            bpy bpyVar3 = new bpy(((uyr) v2yVar.getValue()).d);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new uwp(this, b);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            bpy bpyVar4 = new bpy(((uyr) v2yVar.getValue()).e);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new uwp(this, b2);
                wceVar.R0(objO1);
            }
            ss4Var.a(bpyVar, tb60Var, new tb60(bpyVar4, (Function0) objO1), null, null, bpyVar2, szr.K(230883218, wceVar, new vwp(this)), null, null, null, wceVar, 1572864, 0, 920);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vwp(this, i);
        }
    }
}
