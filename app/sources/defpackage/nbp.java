package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nbp extends lwx implements a4e {
    public Map h;
    public ybp i;
    public Collection j;
    public Iterator k;
    public Collection l;
    public boolean m;
    public /* synthetic */ Map n;
    public /* synthetic */ List o;
    public /* synthetic */ boolean p;
    public final /* synthetic */ ybp q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbp(ybp ybpVar, Continuation continuation) {
        super(4, continuation);
        this.q = ybpVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        nbp nbpVar = new nbp(this.q, (Continuation) obj4);
        nbpVar.n = (Map) obj;
        nbpVar.o = (List) obj2;
        nbpVar.p = zBooleanValue;
        return nbpVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x011c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x011c -> B:30:0x011f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbp.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
