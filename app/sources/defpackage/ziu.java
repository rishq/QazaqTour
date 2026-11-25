package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ziu extends yk6 {
    public Function2 h;
    public knh i;
    public e6x j;
    public Object k;
    public knh l;
    public /* synthetic */ Object m;
    public final /* synthetic */ bju n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ziu(bju bjuVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = bjuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.E6(null, this);
    }
}
