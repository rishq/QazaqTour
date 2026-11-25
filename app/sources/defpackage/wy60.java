package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wy60 {
    public Object a;
    public e270 b;
    public f470 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        e270 e270Var = this.b;
        if (e270Var == null || !e270Var.a(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        f470 f470Var;
        e270 e270Var = this.b;
        if (e270Var != null && !e270Var.isDone()) {
            e270Var.b(new c070("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a))));
        }
        if (this.d || (f470Var = this.c) == null) {
            return;
        }
        f470Var.g(null);
    }
}
