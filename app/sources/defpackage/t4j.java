package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4j implements i2v {
    public static final p2v i;
    public final hz0 b;
    public final yle c;
    public final e6x d;
    public final g1s e;
    public boolean f;
    public boolean g;
    public final v2y h;

    static {
        bpy bpyVar = new bpy(R.string.local_feed_search_hint);
        bpy bpyVar2 = new bpy(R.string.local_feed_search_hint);
        bpy bpyVar3 = new bpy(R.string.local_feed_search_hint);
        zfx.b.getClass();
        String str = "";
        i = new p2v(bpyVar, str, bpyVar2, bpyVar3, ut3.J0(l7l.b, y29.G, 0.0f, 0.0f, 0.0f, 14), 96);
    }

    public t4j(hz0 hz0Var, yle yleVar) {
        hz0Var.getClass();
        yleVar.getClass();
        this.b = hz0Var;
        this.c = yleVar;
        e6x e6xVarO = al6.O(i);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        this.h = myh.b(new rog(this, (byte) 25));
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        wd0 wd0Var;
        if (!z || this.g || (wd0Var = (wd0) this.h.getValue()) == null) {
            return;
        }
        this.b.b(new t6v(yt0.Local, wd0Var));
        this.g = true;
    }

    @Override // defpackage.i2v
    public final void z0() {
        Object value;
        e6x e6xVar = this.d;
        String str = ((p2v) e6xVar.getValue()).b;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, p2v.a((p2v) value, "")));
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        Object value;
        wd0 wd0Var;
        e6x e6xVar = this.d;
        String str2 = ((p2v) e6xVar.getValue()).b;
        str2.getClass();
        if (!this.f && !str2.equals(str) && (wd0Var = (wd0) this.h.getValue()) != null) {
            this.b.b(new k5v(yt0.Local, wd0Var));
            this.f = true;
        }
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, p2v.a((p2v) value, str)));
    }

    @Override // defpackage.i2v
    public final void C5() {
    }

    @Override // defpackage.i2v
    public final void M1() {
    }
}
