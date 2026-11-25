package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p9l extends yk6 {
    public ArrayList h;
    public /* synthetic */ Object i;
    public final /* synthetic */ s9l j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9l(s9l s9lVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = s9lVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.M6(null, this);
    }
}
