package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jhk implements paj {
    public final m930 a;
    public final faj b;
    public final io6 c;
    public final ArrayList d;
    public final e6x e;
    public final g1s f;
    public double g;
    public boolean h;

    public jhk(m930 m930Var, faj fajVar, io6 io6Var) {
        m930Var.getClass();
        fajVar.getClass();
        io6Var.getClass();
        this.a = m930Var;
        this.b = fajVar;
        this.c = io6Var;
        this.d = new ArrayList();
        e6x e6xVarO = al6.O(new qvj(lcw.Companion.getEMPTY(), 0.0d));
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    @Override // defpackage.paj
    public final void a(b9j b9jVar) {
        y.a(MapDisplayFragment.TAG, "unRegisterLocationConsumer: " + b9jVar);
        this.d.remove(b9jVar);
    }

    @Override // defpackage.paj
    public final void b(b9j b9jVar) {
        y.a(MapDisplayFragment.TAG, "registerLocationConsumer: " + b9jVar);
        ArrayList arrayList = this.d;
        if (arrayList.contains(b9jVar)) {
            return;
        }
        arrayList.add(b9jVar);
    }
}
