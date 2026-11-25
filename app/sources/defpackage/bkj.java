package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bkj implements nok {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ ckj f;

    public bkj(int i, int i2, Map map, Function1 function1, Function1 function2, ckj ckjVar) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = function1;
        this.e = function2;
        this.f = ckjVar;
    }

    @Override // defpackage.nok
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.nok
    public final void b() {
        this.e.invoke(this.f.m);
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
