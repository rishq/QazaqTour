package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t0h implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ InviteInformationModalDialog c;

    public /* synthetic */ t0h(InviteInformationModalDialog inviteInformationModalDialog) {
        this.c = inviteInformationModalDialog;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.cancel);
                    InviteInformationModalDialog inviteInformationModalDialog = this.c;
                    boolean zJ = wceVar.j(inviteInformationModalDialog);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        sog sogVar = new sog(0, inviteInformationModalDialog, InviteInformationModalDialog.class, "dismiss", "dismiss()V", 0, (byte) 16);
                        wceVar.R0(sogVar);
                        objO0 = sogVar;
                    }
                    jy9Var.B(bpyVar, null, (Function0) ((dfh) objO0), phw.e(l7l.b, 1.0f), null, false, false, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                this.c.d0((rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ t0h(InviteInformationModalDialog inviteInformationModalDialog, int i) {
        this.c = inviteInformationModalDialog;
    }
}
