package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wr10 {
    public final tr10 a;
    public final p56 b;
    public final s9 c;
    public final to6 d;
    public final io6 e;
    public final ofy f;
    public final e6x g;
    public final g1s h;

    public wr10(tr10 tr10Var, p56 p56Var, s9 s9Var, to6 to6Var, io6 io6Var, ofy ofyVar) {
        this.a = tr10Var;
        this.b = p56Var;
        this.c = s9Var;
        this.d = to6Var;
        this.e = io6Var;
        this.f = ofyVar;
        e6x e6xVarO = al6.O(y9a.b);
        this.g = e6xVarO;
        nfd nfdVar = new nfd(new atu(tr10Var.d, HttpConstants.CR), e6xVarO, new ead(3, null, (byte) 1));
        t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.h = oo3.U(nfdVar, to6Var, t4xVar, aaaVar);
    }

    public final void a(long j, boolean z) {
        e6x e6xVar;
        Object value;
        ArrayList arrayListO0;
        do {
            e6xVar = this.g;
            value = e6xVar.getValue();
            List list = (List) value;
            if (z) {
                arrayListO0 = CollectionsKt.t0(list, Long.valueOf(j));
            } else {
                arrayListO0 = CollectionsKt.o0(Long.valueOf(j), list);
            }
        } while (!e6xVar.k(value, arrayListO0));
    }
}
