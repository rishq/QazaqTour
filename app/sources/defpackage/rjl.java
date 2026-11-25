package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rjl extends bl20 {
    public final mr4 c = a930.G(this);
    public final oil d = uq50.f();
    public final v2y e;
    public final v2y f;

    public rjl() {
        final byte b = 0;
        this.e = myh.b(new Function0(this) { // from class: qjl
            public final /* synthetic */ rjl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                rjl rjlVar = this.c;
                switch (b2) {
                    case 0:
                        return al6.O(rjlVar.D6());
                    default:
                        return oo3.s((vhl) rjlVar.e.getValue());
                }
            }
        });
        final byte b2 = 1;
        this.f = myh.b(new Function0(this) { // from class: qjl
            public final /* synthetic */ rjl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                rjl rjlVar = this.c;
                switch (b3) {
                    case 0:
                        return al6.O(rjlVar.D6());
                    default:
                        return oo3.s((vhl) rjlVar.e.getValue());
                }
            }
        });
    }

    public final void B6(v13 v13Var) {
        v13Var.getClass();
        ln1.f0(this.c, null, null, new kn6(this, v13Var, null), 3);
    }

    public final s63 C6() {
        return (s63) E6().getValue();
    }

    public abstract s63 D6();

    public final c6x E6() {
        return (c6x) this.f.getValue();
    }

    public abstract void F6(v13 v13Var);

    public abstract s63 G6(v13 v13Var, s63 s63Var);
}
