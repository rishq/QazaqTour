package defpackage;

import android.util.DisplayMetrics;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pi5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ DisplayMetrics c;
    public final /* synthetic */ oeg d;

    public /* synthetic */ pi5(oeg oegVar, DisplayMetrics displayMetrics, byte b) {
        this.b = b;
        this.d = oegVar;
        this.c = displayMetrics;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        DisplayMetrics displayMetrics = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mri.o(this.d, pw5.j(eeg.c, displayMetrics.widthPixels, 4), "Sized Image", null, null, null, wceVar, 384, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    adg adgVarJ = pw5.j(eeg.c, displayMetrics.widthPixels / 3, 4);
                    y.a("SizedImageScreen", "1/3 screen size: " + adgVarJ);
                    mri.o(this.d, adgVarJ, "Sized Image", null, ddg.RealSize, new o1r((byte) 18), wceVar2, 24960, 40);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    adg adgVarJ2 = pw5.j(eeg.c, displayMetrics.widthPixels / 3, 4);
                    y.a("SizedImageScreen", "1/3 screen size: " + adgVarJ2);
                    mri.o(this.d, adgVarJ2, "Sized Image", null, ddg.BucketedSize, new o1r((byte) 18), wceVar3, 24960, 40);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    mri.p(this.d, pw5.j(feg.c, displayMetrics.widthPixels / 3, 4), null, null, new o1r((byte) 18), wceVar4, 28032);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pi5(DisplayMetrics displayMetrics, oeg oegVar, byte b) {
        this.b = b;
        this.c = displayMetrics;
        this.d = oegVar;
    }
}
