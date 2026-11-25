package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zy3 implements Runnable {
    public final /* synthetic */ byte b;
    public boolean c;
    public final Object d;
    public final /* synthetic */ Object e;

    public zy3(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.b = (byte) 1;
        this.e = swipeDismissBehavior;
        this.d = view;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        owm owmVar;
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((dmv) obj).execute(new a7(this, (byte) 17));
                break;
            default:
                View view = (View) obj;
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.e;
                gk20 gk20Var = swipeDismissBehavior.a;
                if (gk20Var != null && gk20Var.g()) {
                    WeakHashMap weakHashMap = tj20.a;
                    view.postOnAnimation(this);
                    break;
                } else if (this.c && (owmVar = swipeDismissBehavior.b) != null) {
                    owmVar.i0(view);
                    break;
                }
                break;
        }
    }

    public zy3(az3 az3Var, dmv dmvVar) {
        this.b = (byte) 0;
        this.e = az3Var;
        this.c = false;
        this.d = dmvVar;
    }
}
