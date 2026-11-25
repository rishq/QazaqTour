package defpackage;

import android.view.animation.AnimationUtils;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.snackbar.SnackbarView;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cpw {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        vu9 vu9Var = wu9.c;
        a = bb20.G0(2500, cv9.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(SnackbarView snackbarView, long j, yk6 yk6Var) {
        bpw bpwVar;
        if (yk6Var instanceof bpw) {
            bpwVar = (bpw) yk6Var;
            int i = bpwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bpwVar.j = i - Level.ALL_INT;
            } else {
                bpwVar = new bpw(yk6Var);
            }
        } else {
            bpwVar = new bpw(yk6Var);
        }
        Object obj = bpwVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bpwVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            snackbarView.startAnimation(AnimationUtils.loadAnimation(snackbarView.getContext(), R.anim.slide_up_fade_in));
            snackbarView.setVisibility(0);
            bpwVar.h = snackbarView;
            bpwVar.j = 1;
            if (cn1.J(j, bpwVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            snackbarView = bpwVar.h;
            hzg.W(obj);
        }
        snackbarView.startAnimation(AnimationUtils.loadAnimation(snackbarView.getContext(), R.anim.slide_down_fade_out_quick));
        snackbarView.setVisibility(4);
        return Unit.a;
    }
}
