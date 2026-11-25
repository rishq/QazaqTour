package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zzo extends wci {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mpw r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzo(mpw mpwVar, Context context, byte b) {
        super(context);
        this.q = b;
        this.r = mpwVar;
    }

    @Override // defpackage.wci
    public final float b(DisplayMetrics displayMetrics) {
        int i;
        switch (this.q) {
            case 0:
                i = displayMetrics.densityDpi;
                break;
            default:
                i = displayMetrics.densityDpi;
                break;
        }
        return 100.0f / i;
    }

    @Override // defpackage.wci
    public int c(int i) {
        switch (this.q) {
            case 0:
                return Math.min(100, super.c(i));
            default:
                return super.c(i);
        }
    }

    @Override // defpackage.wci
    public final void l(View view, dks dksVar) {
        byte b = this.q;
        DecelerateInterpolator decelerateInterpolator = this.j;
        mpw mpwVar = this.r;
        switch (b) {
            case 0:
                a0p a0pVar = (a0p) mpwVar;
                int[] iArrB = a0pVar.b(a0pVar.a.getLayoutManager(), view);
                int i = iArrB[0];
                int i2 = iArrB[1];
                int iCeil = (int) Math.ceil(((double) c(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
                if (iCeil > 0) {
                    dksVar.a = i;
                    dksVar.b = i2;
                    dksVar.c = iCeil;
                    dksVar.e = decelerateInterpolator;
                    dksVar.f = true;
                }
                break;
            default:
                RecyclerView recyclerView = mpwVar.a;
                if (recyclerView != null) {
                    int[] iArrB2 = mpwVar.b(recyclerView.getLayoutManager(), view);
                    int i3 = iArrB2[0];
                    int i4 = iArrB2[1];
                    int iCeil2 = (int) Math.ceil(((double) c(Math.max(Math.abs(i3), Math.abs(i4)))) / 0.3356d);
                    if (iCeil2 > 0) {
                        dksVar.a = i3;
                        dksVar.b = i4;
                        dksVar.c = iCeil2;
                        dksVar.e = decelerateInterpolator;
                        dksVar.f = true;
                    }
                    break;
                }
                break;
        }
    }
}
