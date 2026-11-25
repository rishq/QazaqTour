package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lvh implements nok {
    public final /* synthetic */ nok a;
    public final /* synthetic */ pvh b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nok d;

    public lvh(nok nokVar, pvh pvhVar, int i, nok nokVar2) {
        this.b = pvhVar;
        this.c = i;
        this.d = nokVar2;
        this.a = nokVar;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.nok
    public final void b() {
        int i = this.c;
        pvh pvhVar = this.b;
        pvhVar.e = i;
        this.d.b();
        if (pvhVar.b.i == null) {
            pvhVar.g(pvhVar.e);
        }
    }

    @Override // defpackage.nok
    public final Function1 c() {
        return this.a.c();
    }

    @Override // defpackage.nok
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.nok
    public final int getWidth() {
        return this.a.getWidth();
    }
}
