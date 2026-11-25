package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ivh implements nok {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ jvh e;
    public final /* synthetic */ pvh f;
    public final /* synthetic */ Function1 g;

    public ivh(int i, int i2, Map map, Function1 function1, jvh jvhVar, pvh pvhVar, Function1 function2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = function1;
        this.e = jvhVar;
        this.f = pvhVar;
        this.g = function2;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.nok
    public final void b() {
        rmg rmgVar;
        bvh bvhVar = this.f.b;
        boolean zH = this.e.H();
        Function1 function1 = this.g;
        if (!zH || (rmgVar = ((smg) bvhVar.G.d).U) == null) {
            function1.invoke(((smg) bvhVar.G.d).m);
        } else {
            function1.invoke(rmgVar.m);
        }
    }

    @Override // defpackage.nok
    public final Function1 c() {
        return this.d;
    }

    @Override // defpackage.nok
    public final int d() {
        return this.b;
    }

    @Override // defpackage.nok
    public final int getWidth() {
        return this.a;
    }
}
