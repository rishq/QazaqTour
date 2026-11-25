package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.rpc.response.UserListItemCollectionResponse;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h0j extends yk6 {
    public long h;
    public long i;
    public fy10 j;
    public UserListItemCollectionResponse k;
    public ArrayList l;
    public /* synthetic */ Object m;
    public final /* synthetic */ o0j n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0j(o0j o0jVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = o0jVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.d(0L, 0L, null, this);
    }
}
