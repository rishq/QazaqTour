package defpackage;

import android.net.Uri;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wog implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pog c;

    public /* synthetic */ wog(pog pogVar, byte b) {
        this.b = b;
        this.c = pogVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                Uri uri = (Uri) obj;
                uri.getClass();
                ((String) obj2).getClass();
                uqg uqgVar = (uqg) this.c;
                uqgVar.getClass();
                dpg dpgVar = uqgVar.h;
                String string = uri.toString();
                string.getClass();
                dpgVar.getClass();
                l3j.M(dpgVar.a, Uri.parse(string), 60);
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.challenges_leave_dialog_secondary_cta);
                    pog pogVar = this.c;
                    boolean zJ = wceVar.j(pogVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        sog sogVar = new sog(0, pogVar, pog.class, "onLeaveChallengeCancel", "onLeaveChallengeCancel()V", 0, (byte) 7);
                        wceVar.R0(sogVar);
                        objO0 = sogVar;
                    }
                    jy9Var.B(bpyVar, null, (Function0) ((dfh) objO0), phw.e(l7l.b, 1.0f), null, false, false, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }
}
