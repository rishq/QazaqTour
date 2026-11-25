package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o9l extends yk6 {
    public cn10 h;
    public List i;
    public y20 j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ s9l m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9l(s9l s9lVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = s9lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.L6(null, null, this);
    }
}
