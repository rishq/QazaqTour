package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ool {
    public final mol a;
    public boolean b;
    public boolean c;
    public int d;
    public String e;
    public boolean f;
    public boolean g;
    public ceh h;
    public Object i;

    public ool() {
        mol molVar = new mol();
        molVar.c = -1;
        molVar.i = -1;
        molVar.j = -1;
        molVar.k = -1;
        molVar.l = -1;
        this.a = molVar;
        this.d = -1;
    }

    public final void a(int i) {
        this.d = i;
        this.f = false;
    }

    public final void b(String str) {
        if (StringsKt.T(str)) {
            k530.l("Cannot pop up to an empty route");
        } else {
            this.e = str;
            this.f = false;
        }
    }
}
