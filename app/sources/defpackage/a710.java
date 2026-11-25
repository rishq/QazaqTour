package defpackage;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a710 {
    public final View a;
    public final /* synthetic */ byte b;
    public final dj20 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public a710(hi hiVar) {
        this.b = (byte) 0;
        ConstraintLayout constraintLayout = (ConstraintLayout) hiVar.b;
        constraintLayout.getClass();
        this(constraintLayout);
        this.c = hiVar;
    }

    public final ProgressBar a() {
        byte b = this.b;
        dj20 dj20Var = this.c;
        switch (b) {
            case 0:
                return (ProgressBar) ((hi) dj20Var).d;
            default:
                return (ProgressBar) ((p03) dj20Var).f;
        }
    }

    public final RecyclerView b() {
        byte b = this.b;
        dj20 dj20Var = this.c;
        switch (b) {
            case 0:
                return (RecyclerView) ((hi) dj20Var).e;
            default:
                return (RecyclerView) ((p03) dj20Var).g;
        }
    }

    public final AppCompatSpinner c() {
        byte b = this.b;
        dj20 dj20Var = this.c;
        switch (b) {
            case 0:
                return (AppCompatSpinner) ((hi) dj20Var).f;
            default:
                return (AppCompatSpinner) ((p03) dj20Var).c;
        }
    }

    public final DenaliButtonDefaultMedium d() {
        byte b = this.b;
        dj20 dj20Var = this.c;
        switch (b) {
            case 0:
                return (DenaliButtonDefaultMedium) ((hi) dj20Var).c;
            default:
                return (DenaliButtonDefaultMedium) ((p03) dj20Var).e;
        }
    }

    public a710(View view) {
        view.getClass();
        this.a = view;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a710(p03 p03Var) {
        this.b = (byte) 1;
        ConstraintLayout constraintLayout = (ConstraintLayout) p03Var.b;
        constraintLayout.getClass();
        this(constraintLayout);
        this.c = p03Var;
    }
}
