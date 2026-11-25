package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t1s extends yk6 {
    public u1s h;
    public g63 i;
    public rcg j;
    public lxa k;
    public Bitmap l;
    public /* synthetic */ Object m;
    public final /* synthetic */ u1s n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1s(u1s u1sVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = u1sVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.c(null, 0, this);
    }
}
