package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xs00 extends yk6 {
    public long h;
    public Context i;
    public l8i j;
    public olw k;
    public MapIdentifier l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ys00 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs00(ys00 ys00Var, yk6 yk6Var) {
        super(yk6Var);
        this.o = ys00Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.b(0L, null, null, null, this);
    }
}
