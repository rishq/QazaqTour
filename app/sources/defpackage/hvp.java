package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hvp {
    public final /* synthetic */ s5d a;
    public final gvp b;
    public final lgj c;

    public hvp(String str, String str2) {
        str.getClass();
        this.a = new s5d((byte) 2);
        gvp gvpVar = new gvp(str, str2);
        this.b = gvpVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        this.c = lgjVar;
        lgjVar.f(gvpVar);
    }

    public final void a() {
        b("");
    }

    public final void b(String str) {
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                e(str);
            }
        }
        this.c.c(this.b);
    }

    public final void c(String str, Throwable th) {
        e(str + (th != null ? th.getMessage() : null));
        this.c.e(this.b);
    }

    public final void e(String str) {
        vfy vfyVarO = this.c.o();
        gvp gvpVar = this.b;
        ((ykg) vfyVarO).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
    }
}
