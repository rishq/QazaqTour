package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ixs implements eeb {
    public final hhb a;
    public final sfs b;
    public final wrr c;
    public final ucr d;
    public final wbl e;
    public final Function1 f;
    public final zyp g;
    public final w8r h;
    public final ngr i;

    public ixs(c cVar, Function1 function1, q3c q3cVar, Function0 function0, aq4 aq4Var, Function0 function2, h4o h4oVar) {
        this.a = new hhb(q3cVar, (byte) 5);
        this.b = new sfs(1, cVar, c.class, "updateSearchText", "updateSearchText(Ljava/lang/String;)V", 0, (byte) 9);
        this.c = new wrr(q3cVar, function0, cVar, (byte) 4);
        this.d = new ucr(cVar, (byte) 17);
        this.e = new wbl(aq4Var, cVar, function0, q3cVar, (byte) 11);
        this.f = function1;
        this.g = new zyp(function2, (byte) 18);
        this.h = new w8r(h4oVar, (byte) 12);
        this.i = new ngr(cVar, q3cVar, (byte) 8);
    }

    @Override // defpackage.eeb
    public final Function1 a() {
        return this.e;
    }

    @Override // defpackage.eeb
    public final Function0 b() {
        return this.h;
    }

    @Override // defpackage.eeb
    public final Function1 c() {
        return this.d;
    }

    @Override // defpackage.eeb
    public final Function1 d() {
        return this.f;
    }

    @Override // defpackage.eeb
    public final Function0 e() {
        return this.i;
    }

    @Override // defpackage.eeb
    public final Function1 f() {
        return this.b;
    }

    @Override // defpackage.eeb
    public final Function0 g() {
        return this.a;
    }

    @Override // defpackage.eeb
    public final Function0 h() {
        return this.c;
    }

    @Override // defpackage.eeb
    public final Function0 i() {
        return this.g;
    }
}
