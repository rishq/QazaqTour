package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class obu implements pbu {
    public final e6x b;
    public final g1s c;
    public final e6x d;
    public final g1s e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public final g1s k;

    public obu() {
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO = al6.O(bool);
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
        kbu kbuVar = kbu.d;
        e6x e6xVarO2 = al6.O(kbuVar);
        this.d = e6xVarO2;
        this.e = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(kbuVar);
        this.f = e6xVarO3;
        this.g = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(bool);
        this.h = e6xVarO4;
        this.i = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(gbu.d);
        this.j = e6xVarO5;
        this.k = oo3.s(e6xVarO5);
    }

    @Override // defpackage.pbu
    public final c6x C2() {
        return this.e;
    }

    @Override // defpackage.pbu
    public final nbu N5() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        kbu kbuVar = (kbu) this.f.getValue();
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, kbuVar));
        do {
            e6xVar2 = this.b;
            value2 = e6xVar2.getValue();
            ((Boolean) value2).getClass();
        } while (!e6xVar2.k(value2, Boolean.FALSE));
        return ((Boolean) this.h.getValue()).booleanValue() ? new mbu(kbuVar) : new lbu(kbuVar);
    }

    @Override // defpackage.pbu
    public final void T2() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        do {
            e6xVar = this.b;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.FALSE));
        do {
            e6xVar2 = this.f;
            value2 = e6xVar2.getValue();
        } while (!e6xVar2.k(value2, (kbu) this.d.getValue()));
    }

    @Override // defpackage.pbu
    public final void U0() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.h;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, Boolean.valueOf(!((Boolean) value).booleanValue())));
    }

    @Override // defpackage.pbu
    public final void e0() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        e6x e6xVar3;
        Object value3;
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, (kbu) this.d.getValue()));
        do {
            e6xVar2 = this.h;
            value2 = e6xVar2.getValue();
            ((Boolean) value2).getClass();
        } while (!e6xVar2.k(value2, Boolean.FALSE));
        do {
            e6xVar3 = this.b;
            value3 = e6xVar3.getValue();
            ((Boolean) value3).getClass();
        } while (!e6xVar3.k(value3, Boolean.TRUE));
    }

    @Override // defpackage.pbu
    public final void f(rau rauVar) {
        e6x e6xVar;
        Object value;
        kbu kbuVarA;
        do {
            e6xVar = this.f;
            value = e6xVar.getValue();
            kbu kbuVar = (kbu) value;
            if (rauVar instanceof vao) {
                kbuVarA = kbu.a(kbuVar, ((vao) rauVar).getPreference(), null, null, 6);
            } else if (rauVar instanceof j0a) {
                kbuVarA = kbu.a(kbuVar, null, ((j0a) rauVar).getPreference(), null, 5);
            } else {
                if (!(rauVar instanceof fux)) {
                    k530.a();
                    return;
                }
                jbu preference = ((fux) rauVar).getPreference();
                kbuVar.getClass();
                preference.getClass();
                Set set = kbuVar.c;
                kbuVarA = kbu.a(kbuVar, null, null, set.contains(preference) ? nuv.e(preference, set) : nuv.g(preference, set), 3);
            }
        } while (!e6xVar.k(value, kbuVarA));
    }

    @Override // defpackage.pbu
    public final c6x g0() {
        return this.g;
    }

    @Override // defpackage.pbu
    public final c6x h5() {
        return this.c;
    }

    @Override // defpackage.pbu
    public final c6x l3() {
        return this.k;
    }

    @Override // defpackage.pbu
    public final void v4(gbu gbuVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.j;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, gbuVar));
    }

    @Override // defpackage.pbu
    public final c6x x4() {
        return this.i;
    }
}
