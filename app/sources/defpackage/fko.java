package defpackage;

import java.time.ZoneId;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fko implements cko {
    public final e6x a;
    public final g1s b;
    public final e6x c;
    public final g1s d;
    public final e6x e;
    public final g1s f;
    public final oh4 g;

    public fko() {
        e6x e6xVarO = al6.O(null);
        this.a = e6xVarO;
        this.b = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.c = e6xVarO2;
        this.d = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(ZoneId.systemDefault());
        this.e = e6xVarO3;
        g1s g1sVarS = oo3.s(e6xVarO3);
        this.f = g1sVarS;
        this.g = ued.c(g1sVarS, new k1g((Continuation) null, (Object) this, (byte) 16));
    }

    public final g1s a() {
        return this.d;
    }

    public final ycd b() {
        return this.f;
    }
}
