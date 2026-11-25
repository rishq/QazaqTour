package com.qazaqtour.infra.permissions.android;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.apy;
import defpackage.bpy;
import defpackage.cpy;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.kwp;
import defpackage.lwp;
import defpackage.myh;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.vpo;
import defpackage.vyr;
import defpackage.w5l;
import defpackage.wce;
import defpackage.xvh;
import defpackage.yjx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "lwp", "infra-permissions-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PermissionDialog extends ComposeHostDialogFragment {
    public static final lwp v = new lwp();
    public Function0 s = new vpo(26);
    public Function0 t = new vpo(27);
    public final xvh u = myh.a(f2i.NONE, new kwp(this, 0));

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-242139167);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            xvh xvhVar = this.u;
            String str = ((vyr) xvhVar.getValue()).a;
            apy apyVarG = yjx.g(str, str);
            String str2 = ((vyr) xvhVar.getValue()).b;
            apy apyVarG2 = yjx.g(str2, str2);
            String str3 = ((vyr) xvhVar.getValue()).c;
            cpy apyVar = str3 != null ? new apy(str3) : new bpy(R.string.explore_location_dialog_confirm_cta);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new kwp(this, b2);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(apyVar, (Function0) objO0);
            String str4 = ((vyr) xvhVar.getValue()).d;
            cpy apyVar2 = str4 != null ? new apy(str4) : new bpy(R.string.explore_location_dialog_deny_cta);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new kwp(this, b);
                wceVar.R0(objO1);
            }
            ss4Var.a(apyVarG, tb60Var, new tb60(apyVar2, (Function0) objO1), null, null, apyVarG2, null, null, null, null, wceVar, 0, 0, 984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(this, i, (byte) 27);
        }
    }
}
