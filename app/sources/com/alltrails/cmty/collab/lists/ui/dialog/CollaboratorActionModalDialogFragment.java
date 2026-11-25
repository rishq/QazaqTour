package com.alltrails.cmty.collab.lists.ui.dialog;

import android.os.Bundle;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.cpy;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.isg;
import defpackage.iw4;
import defpackage.jw4;
import defpackage.myh;
import defpackage.or;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.r0;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.te4;
import defpackage.wce;
import defpackage.xvh;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogFragment;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "com/alltrails/cmty/collab/lists/ui/dialog/a", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CollaboratorActionModalDialogFragment extends ComposeHostDialogFragment {
    public static final a v = new a();
    public iw4 s;
    public final xvh t = myh.a(f2i.NONE, new jw4(this, (byte) 0));
    public Function0 u = new te4((byte) 10);

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1791236583);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new or(this, null, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            ss4 ss4Var = ss4.i;
            cpy title = g0().getTitle();
            bpy description = g0().getDescription();
            bpy bpyVarY0 = g0().y0();
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new jw4(this, (byte) 1);
                wceVar.R0(objO1);
            }
            tb60 tb60Var = new tb60(bpyVarY0, (Function0) objO1);
            bpy bpyVar = new bpy(R.string.cancel);
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new jw4(this, (byte) 2);
                wceVar.R0(objO2);
            }
            tb60 tb60Var2 = new tb60(bpyVar, (Function0) objO2);
            boolean zJ4 = wceVar.j(this);
            Object objO3 = wceVar.o0();
            if (zJ4 || objO3 == pk5Var) {
                objO3 = new jw4(this, (byte) 3);
                wceVar.R0(objO3);
            }
            ss4Var.a(title, tb60Var, tb60Var2, null, null, description, null, (Function0) objO3, null, null, wceVar, 0, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(this, i, (byte) 20);
        }
    }

    public final CollaboratorActionModalDialogConfig g0() {
        return (CollaboratorActionModalDialogConfig) this.t.getValue();
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }
}
