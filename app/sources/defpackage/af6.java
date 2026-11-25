package defpackage;

import android.view.MenuItem;
import androidx.fragment.app.q;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class af6 {
    public final qzi a;
    public MenuItem b;
    public MenuItem c;
    public MenuItem d;

    public af6(q qVar, re6 re6Var, l8i l8iVar, qzi qziVar, tu4 tu4Var) {
        qVar.getClass();
        re6Var.getClass();
        l8iVar.getClass();
        qziVar.getClass();
        this.a = qziVar;
        qVar.addMenuProvider(new ze6(this, tu4Var, qVar, re6Var), l8iVar, k7i.RESUMED);
    }
}
