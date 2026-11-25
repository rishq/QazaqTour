package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tah extends yk6 {
    public zj8 h;
    public uah i;
    public LinkedHashMap j;
    public String k;
    public /* synthetic */ Object l;
    public final /* synthetic */ uah m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tah(uah uahVar, x23 x23Var) {
        super(x23Var);
        this.m = uahVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.c(null, this);
    }
}
