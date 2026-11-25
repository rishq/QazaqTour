package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.hybrid.ExploreOfflineDialog;
import com.alltrails.alltrails.ui.record.dialog.EnableNotificationsDialog;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l07 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ l07(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = false;
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                uwm.h((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                p510.l((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                bg7 bg7Var = (bg7) obj;
                bg7 bg7Var2 = (bg7) obj2;
                bg7Var.getClass();
                bg7Var2.getClass();
                if (Intrinsics.f(bg7Var.a, bg7Var2.a) && qt8.b(bg7Var.b, bg7Var2.b)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                ((Integer) obj2).getClass();
                cm60.i((rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                j1l j1lVar = (j1l) obj;
                Throwable cancellationException = (Throwable) obj2;
                j1lVar.getClass();
                ge5 ge5Var = j1lVar.b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ge5Var.f0(cancellationException);
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                uf30.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                kf60.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                yp8 yp8Var = (yp8) obj2;
                return iz4.j(Integer.valueOf(yp8Var.d.c()), Float.valueOf(ixr.c(yp8Var.d.d(), -0.5f, 0.5f)), Integer.valueOf(yp8Var.m()));
            case 8:
                ((Integer) obj2).getClass();
                uwm.k((rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                return (di9) ((nqw) ((ci9) obj2).c).getValue();
            case 10:
                ((Integer) obj2).getClass();
                wq60.g((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                EnableNotificationsDialog enableNotificationsDialog = (EnableNotificationsDialog) obj;
                y yVar = (y) obj2;
                enableNotificationsDialog.getClass();
                yVar.getClass();
                enableNotificationsDialog.b0(yVar, "EnableNotificationsDialog");
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                oy2.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                p510.A((rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                tb20.a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((Integer) obj).intValue();
                t5b t5bVar = (t5b) obj2;
                t5bVar.getClass();
                return t5bVar.a.b;
            case 16:
                ExploreOfflineDialog exploreOfflineDialog = (ExploreOfflineDialog) obj;
                y yVar2 = (y) obj2;
                exploreOfflineDialog.getClass();
                yVar2.getClass();
                exploreOfflineDialog.b0(yVar2, "ExploreOfflineDialog");
                return Unit.a;
            case 17:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(l7l.b, py8.d.d(wceVar), bb20.k);
                    j42 j42Var = new j42(yg8.w(wceVar, R.dimen.space_300), true, new b31((byte) 25));
                    zfx.b.getClass();
                    byte b = 5;
                    cso csoVarN = ut3.N(0.0f, 60.0f, 0.0f, y29.G, 5);
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new rjb(b);
                        wceVar.R0(objO0);
                    }
                    p45.d(o7lVarN, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar, 805306368, 490);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                uf30.i((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                aa3 aa3Var = (aa3) obj2;
                ((ca3) obj).getClass();
                aa3Var.getClass();
                return ca3.c(aa3Var, false);
            case 20:
                aa3 aa3Var2 = (aa3) obj2;
                ((ca3) obj).getClass();
                aa3Var2.getClass();
                return ca3.c(aa3Var2, true);
            case 21:
                aa3 aa3Var3 = (aa3) obj2;
                ((ca3) obj).getClass();
                aa3Var3.getClass();
                return ca3.c(aa3Var3, false);
            case 22:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, true);
            case 23:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, false);
            case 24:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, true);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, false);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, true);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, true);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((ca3) obj).getClass();
                return ca3.c((aa3) obj2, false);
            default:
                ((Integer) obj2).getClass();
                u84.m((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ l07(int i, byte b) {
        this.b = b;
    }
}
