package com.qazaqtour.qazaqtour.ui.record.dialog;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.record.dialog.EnableNotificationsDialog;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.f6s;
import defpackage.ga9;
import defpackage.gn1;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.r07;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.tb60;
import defpackage.wce;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/record/dialog/EnableNotificationsDialog;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EnableNotificationsDialog extends ComposeHostDialogFragment {
    public Function0 s = new ga9((byte) 28);

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1190561347);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.live_share_turn_on_push_notifications);
            bpy bpyVar2 = new bpy(R.string.live_share_turn_on_push_notifications_message);
            bpy bpyVar3 = new bpy(R.string.live_share_go_to_system_settings);
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new Function0(this) { // from class: maa
                    public final /* synthetic */ EnableNotificationsDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b;
                        EnableNotificationsDialog enableNotificationsDialog = this.c;
                        switch (b3) {
                            case 0:
                                enableNotificationsDialog.s.invoke();
                                enableNotificationsDialog.V(false, false);
                                break;
                            default:
                                enableNotificationsDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar3, (Function0) objO0);
            bpy bpyVar4 = new bpy(R.string.live_share_close);
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new Function0(this) { // from class: maa
                    public final /* synthetic */ EnableNotificationsDialog c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        EnableNotificationsDialog enableNotificationsDialog = this.c;
                        switch (b3) {
                            case 0:
                                enableNotificationsDialog.s.invoke();
                                enableNotificationsDialog.V(false, false);
                                break;
                            default:
                                enableNotificationsDialog.V(false, false);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            ss4Var.a(bpyVar, tb60Var, new tb60(bpyVar4, (Function0) objO1), null, null, bpyVar2, gn1.b, null, null, null, wceVar, 1572864, 0, 920);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(this, i, (byte) 10);
        }
    }
}
