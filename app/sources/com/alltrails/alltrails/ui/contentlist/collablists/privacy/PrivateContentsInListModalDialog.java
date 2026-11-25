package com.alltrails.alltrails.ui.contentlist.collablists.privacy;

import android.os.Bundle;
import androidx.compose.runtime.b;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.bw4;
import defpackage.el20;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.f8q;
import defpackage.g7;
import defpackage.gh5;
import defpackage.isg;
import defpackage.lu4;
import defpackage.myh;
import defpackage.nu4;
import defpackage.pk5;
import defpackage.q1r;
import defpackage.q9r;
import defpackage.qk5;
import defpackage.rb2;
import defpackage.rk5;
import defpackage.ryp;
import defpackage.s9r;
import defpackage.sno;
import defpackage.ss4;
import defpackage.szr;
import defpackage.tos;
import defpackage.u9r;
import defpackage.uf30;
import defpackage.uhl;
import defpackage.ut3;
import defpackage.vlf;
import defpackage.wce;
import defpackage.xcj;
import defpackage.xvh;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/collablists/privacy/PrivateContentsInListModalDialog;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "s9r", "t9r", "Lnu4;", "state", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PrivateContentsInListModalDialog extends ComposeHostDialogFragment {
    public static final s9r x = new s9r();
    public el20 s;
    public xcj t;
    public final g7 u;
    public final xvh v;
    public Function0 w = new ryp((byte) 20);

    public PrivateContentsInListModalDialog() {
        byte b = 0;
        byte b2 = 1;
        this.u = new g7(tos.a.b(bw4.class), new u9r(this, b), new q9r(this, b), new u9r(this, b2));
        this.v = myh.a(f2i.NONE, new q9r(this, b2));
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(74312259);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            boolean z = ((nu4) ut3.d0(((bw4) this.u.getValue()).D, wceVar, 0).getValue()) instanceof lu4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean zI = wceVar.i(z) | wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = new rb2((Object) uhlVar, z, (Object) this, (byte) 9);
                wceVar.R0(objO1);
            }
            wceVar.l0((Function0) objO1);
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new sno(this, null, (byte) 8);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit, (Function2) objO2);
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.collab_list_private_content_dialog_title);
            bpy bpyVar2 = new bpy(R.string.collab_list_private_content_dialog_description);
            gh5 gh5Var = uf30.c;
            gh5 gh5VarK = szr.K(929928193, wceVar, new q1r(this, z, uhlVar));
            boolean zJ2 = wceVar.j(this);
            Object objO3 = wceVar.o0();
            if (zJ2 || objO3 == pk5Var) {
                objO3 = new q9r(this, b);
                wceVar.R0(objO3);
            }
            ss4Var.e(bpyVar, null, bpyVar2, gh5Var, gh5VarK, null, null, (Function0) objO3, null, null, wceVar, 27648, 0, 866);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(this, i, HttpConstants.CR);
        }
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.w = new ryp((byte) 21);
    }
}
