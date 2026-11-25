package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iiu extends yk6 {
    public SaveToListItem h;
    public to6 i;
    public j220 j;
    public Set k;
    public diu l;
    public long m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ jiu p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iiu(jiu jiuVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = jiuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.c(null, null, this);
    }
}
