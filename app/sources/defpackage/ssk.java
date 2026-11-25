package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ssk extends yk6 {
    public Uri h;
    public String i;
    public File j;
    public /* synthetic */ Object k;
    public final /* synthetic */ tsk l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssk(tsk tskVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = tskVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.F6(null, null, null, this);
    }
}
