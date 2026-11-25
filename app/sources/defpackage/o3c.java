package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o3c extends yk6 {
    public List h;
    public pw5 i;
    public ArrayList j;
    public ArrayList k;
    public double l;
    public double m;
    public /* synthetic */ Object n;
    public final /* synthetic */ q3c o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3c(q3c q3cVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = q3cVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.g7(null, null, null, null, this);
    }
}
