package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class al4 extends a3j {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ al4(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.a3j
    public final void D(int i) {
        switch (this.b) {
            case 0:
                break;
            default:
                cky ckyVar = (cky) this.c;
                ckyVar.d = true;
                bky bkyVar = (bky) ckyVar.e.get();
                if (bkyVar != null) {
                    bkyVar.a();
                }
                break;
        }
    }

    @Override // defpackage.a3j
    public final void E(Typeface typeface, boolean z) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Chip chip = (Chip) obj;
                cl4 cl4Var = chip.f;
                chip.setText(cl4Var.a2 ? cl4Var.F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    cky ckyVar = (cky) obj;
                    ckyVar.d = true;
                    bky bkyVar = (bky) ckyVar.e.get();
                    if (bkyVar != null) {
                        bkyVar.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void O(int i) {
    }
}
