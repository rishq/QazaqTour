package defpackage;

import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p3s implements skt {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p3s(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.skt
    public final void E4(long j) {
        switch (this.b) {
            case 0:
                break;
            default:
                ((Function1) this.c).invoke(new klt(j));
                break;
        }
    }

    @Override // defpackage.skt
    public final void d0(long j) {
        switch (this.b) {
            case 0:
                return;
            default:
                throw new v6n("An operation is not implemented: Not yet implemented");
        }
    }

    @Override // defpackage.skt
    public final void g3(long j, long j2, cr0 cr0Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cr0Var.getClass();
                RecentReviewsDialogFragment recentReviewsDialogFragment = (RecentReviewsDialogFragment) obj;
                x3s x3sVar = (x3s) recentReviewsDialogFragment.u.getValue();
                boolean zA = x3sVar.i.a(j2);
                if (zA) {
                    i3t i3tVar = x3sVar.j;
                    i3tVar.getClass();
                    i3tVar.a.b(new xh6(String.valueOf(j), ar0.Review, String.valueOf(j2), cr0Var));
                }
                if (zA) {
                    new ReportAndBlockPostConfirmationDialogFragment().b0(recentReviewsDialogFragment.getChildFragmentManager(), "ReportAndBlockPostConfirmationDialogFragment");
                }
                break;
            default:
                cr0Var.getClass();
                ((Function1) obj).invoke(new dlt(j, j2, cr0Var));
                break;
        }
    }

    @Override // defpackage.skt
    public final void w2(long j) {
        switch (this.b) {
            case 0:
                return;
            default:
                throw new v6n("An operation is not implemented: Not yet implemented");
        }
    }

    private final void a(long j) {
    }

    private final void b(long j) {
    }

    private final void c(long j) {
    }
}
