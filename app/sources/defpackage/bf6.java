package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bf6 implements i2v {
    public final hz0 b;
    public final qzi c;
    public final yle d;
    public final e6x e;
    public final g1s f;
    public String g;
    public boolean h;
    public boolean i;
    public final v2y j;

    public bf6(hz0 hz0Var, qzi qziVar, yle yleVar) {
        hz0Var.getClass();
        yleVar.getClass();
        this.b = hz0Var;
        this.c = qziVar;
        this.d = yleVar;
        e6x e6xVarO = al6.O(new cf6(new bpy(qziVar instanceof yyi ? R.string.saved_filter_hint_activities : qziVar instanceof czi ? R.string.saved_filter_hint_completed : qziVar instanceof pzi ? R.string.saved_filter_hint_downloads : R.string.saved_filter_hint_list), ""));
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        this.g = "";
        this.j = myh.b(new in3(this, (byte) 25));
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        if (!z || this.i) {
            return;
        }
        wd0 wd0Var = (wd0) this.j.getValue();
        yt0 yt0VarB = b();
        if (wd0Var == null || yt0VarB == null) {
            return;
        }
        this.b.b(new t6v(yt0VarB, wd0Var));
        this.i = true;
    }

    public final yt0 b() {
        qzi qziVar = this.c;
        if (qziVar instanceof yyi) {
            return yt0.You;
        }
        if (qziVar instanceof czi) {
            return yt0.Completed;
        }
        if ((qziVar instanceof fzi) || (qziVar instanceof gzi) || (qziVar instanceof hzi) || (qziVar instanceof kzi) || (qziVar instanceof nzi) || (qziVar instanceof ozi) || (qziVar instanceof pzi)) {
            return null;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.i2v
    public final void z0() {
        Object value;
        e6x e6xVar = this.e;
        this.g = ((cf6) e6xVar.getValue()).b;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cf6.a((cf6) value, "")));
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        Object value;
        e6x e6xVar = this.e;
        this.g = ((cf6) e6xVar.getValue()).b;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cf6.a((cf6) value, str)));
    }

    @Override // defpackage.i2v
    public final void C5() {
    }

    @Override // defpackage.i2v
    public final void M1() {
    }
}
