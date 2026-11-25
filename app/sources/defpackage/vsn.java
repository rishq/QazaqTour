package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vsn extends yk6 {
    public long h;
    public File i;
    public ResultEntryPoint j;
    public String k;
    public Object l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ htn o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsn(htn htnVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = htnVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.C6(0L, null, null, null, false, this);
    }
}
