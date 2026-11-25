package com.alltrails.navigator.liveshare.ui;

import android.os.Bundle;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import com.alltrails.navigator.liveshare.ui.LiveShareExtendEndTimeDialog;
import defpackage.apy;
import defpackage.bpy;
import defpackage.f6s;
import defpackage.nei;
import defpackage.p510;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.uoy;
import defpackage.wce;
import defpackage.zxu;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/navigator/liveshare/ui/LiveShareExtendEndTimeDialog;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "navigator-liveshare-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareExtendEndTimeDialog extends ComposeHostDialogFragment {
    public final zxu s = zxu.SCRIM_LIGHT;
    public Function0 t = new nei((byte) 15);

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        String string;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1615305070);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.live_share_dialog_end_time_update_title);
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("endTimeString")) == null) {
                string = "";
            }
            uoy uoyVar = new uoy(R.string.live_share_dialog_end_time_update_content, new apy(string));
            bpy bpyVar2 = new bpy(R.string.live_share_dialog_end_time_update_positive_button);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: lsi
                    public final /* synthetic */ LiveShareExtendEndTimeDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b;
                        LiveShareExtendEndTimeDialog liveShareExtendEndTimeDialog = this.c;
                        switch (b3) {
                            case 0:
                                liveShareExtendEndTimeDialog.t.invoke();
                                liveShareExtendEndTimeDialog.V(false, false);
                                break;
                            default:
                                liveShareExtendEndTimeDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar2, (Function0) objO0);
            bpy bpyVar3 = new bpy(R.string.cancel);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: lsi
                    public final /* synthetic */ LiveShareExtendEndTimeDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        LiveShareExtendEndTimeDialog liveShareExtendEndTimeDialog = this.c;
                        switch (b3) {
                            case 0:
                                liveShareExtendEndTimeDialog.t.invoke();
                                liveShareExtendEndTimeDialog.V(false, false);
                                break;
                            default:
                                liveShareExtendEndTimeDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            ss4Var.a(bpyVar, tb60Var, new tb60(bpyVar3, (Function0) objO1), null, null, uoyVar, p510.b, null, null, null, wceVar, 1572864, 0, 920);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 19);
        }
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final zxu getS() {
        return this.s;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.t = new nei((byte) 14);
    }
}
