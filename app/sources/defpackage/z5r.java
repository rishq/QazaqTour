package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z5r extends yk6 {
    public PrivacyPreferenceType h;
    public a i;
    public a j;
    public long k;
    public /* synthetic */ Object l;
    public final /* synthetic */ a6r m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5r(a6r a6rVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = a6rVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.d(null, null, null, 0L, this);
    }
}
