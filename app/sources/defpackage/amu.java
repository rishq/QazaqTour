package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class amu extends lwx implements a4e {
    public Map h;
    public Map i;
    public fmu j;
    public Collection k;
    public Iterator l;
    public fmu m;
    public boolean n;
    public /* synthetic */ Map o;
    public /* synthetic */ List p;
    public /* synthetic */ List q;
    public final /* synthetic */ fmu r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amu(fmu fmuVar, Continuation continuation) {
        super(4, continuation);
        this.r = fmuVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        amu amuVar = new amu(this.r, (Continuation) obj4);
        amuVar.o = (Map) obj;
        amuVar.p = (List) obj2;
        amuVar.q = (List) obj3;
        return amuVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef A[DONT_INVERT, PHI: r0 r1 r2 r4 r7 r8 r13
  0x00ef: PHI (r0v7 fmu) = (r0v5 fmu), (r0v8 fmu) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r1v10 java.util.Iterator) = (r1v7 java.util.Iterator), (r1v11 java.util.Iterator) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r2v17 java.util.Collection) = (r2v7 java.util.Collection), (r2v18 java.util.Collection) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r4v22 fmu) = (r4v12 fmu), (r4v23 fmu) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r7v6 java.util.Map) = (r7v4 java.util.Map), (r7v7 java.util.Map) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r8v3 java.util.Map) = (r8v1 java.util.Map), (r8v4 java.util.Map) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]
  0x00ef: PHI (r13v24 klu) = (r13v16 klu), (r13v26 klu) binds: [B:27:0x00c7, B:31:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c7 -> B:32:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ea -> B:31:0x00ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.amu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
