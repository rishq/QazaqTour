package defpackage;

import com.alltrails.alltrails.ui.homepage.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nyf extends lwx implements d4e {
    public c h;
    public String i;
    public byte j;
    public /* synthetic */ String k;
    public /* synthetic */ qyi l;
    public /* synthetic */ qpx m;
    public /* synthetic */ int n;
    public final /* synthetic */ c o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nyf(c cVar, Continuation continuation) {
        super(6, continuation);
        this.o = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001a, B:35:0x00aa, B:14:0x002d, B:28:0x0079, B:30:0x007d, B:32:0x0083, B:24:0x005f), top: B:39:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r14 == r10) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (r14 == r10) goto L34;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nyf.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ((Boolean) obj3).getClass();
        int iIntValue = ((Number) obj5).intValue();
        nyf nyfVar = new nyf(this.o, (Continuation) obj6);
        nyfVar.k = (String) obj;
        nyfVar.l = (qyi) obj2;
        nyfVar.m = (qpx) obj4;
        nyfVar.n = iIntValue;
        return nyfVar.invokeSuspend(Unit.a);
    }
}
