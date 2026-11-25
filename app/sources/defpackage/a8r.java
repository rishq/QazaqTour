package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a8r extends yk6 {
    public Map h;
    public Map i;
    public PrivacyPreferenceType j;
    public /* synthetic */ Object k;
    public final /* synthetic */ k8r l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8r(k8r k8rVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = k8rVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.b(this);
    }
}
