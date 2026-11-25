package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xle extends lwx implements Function2 {
    public List h;
    public lvw i;
    public List j;
    public zt9 k;
    public lvw l;
    public kpc m;
    public oxe n;
    public Iterator o;
    public ec00 p;
    public long q;
    public byte r;
    public /* synthetic */ Object s;
    public final /* synthetic */ lvw t;
    public final /* synthetic */ List u;
    public final /* synthetic */ zt9 v;
    public final /* synthetic */ lvw w;
    public final /* synthetic */ kpc x;
    public final /* synthetic */ oxe y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xle(lvw lvwVar, List list, zt9 zt9Var, lvw lvwVar2, kpc kpcVar, oxe oxeVar, Continuation continuation) {
        super(2, continuation);
        this.t = lvwVar;
        this.u = list;
        this.v = zt9Var;
        this.w = lvwVar2;
        this.x = kpcVar;
        this.y = oxeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        xle xleVar = new xle(this.t, this.u, this.v, this.w, this.x, this.y, continuation);
        xleVar.s = obj;
        return xleVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xle) create((dc00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:25:0x00b5, B:28:0x00c5, B:35:0x00d9, B:37:0x00dd, B:40:0x00ef), top: B:89:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #1 {all -> 0x00d2, blocks: (B:25:0x00b5, B:28:0x00c5, B:35:0x00d9, B:37:0x00dd, B:40:0x00ef), top: B:89:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #10 {all -> 0x016f, blocks: (B:56:0x0162, B:58:0x0166), top: B:107:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x015d -> B:107:0x0162). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01c4 -> B:81:0x01cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xle.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
