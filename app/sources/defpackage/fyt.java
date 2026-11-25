package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fyt extends yk6 {
    public ArrayList h;
    public /* synthetic */ Object i;
    public final /* synthetic */ zxm j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyt(zxm zxmVar, yk6 yk6Var) {
        super(yk6Var);
        this.j = zxmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.g(null, null, null, this);
    }
}
