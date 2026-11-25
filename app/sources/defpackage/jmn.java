package defpackage;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jmn extends lwx implements Function2 {
    public jnn h;
    public Collection i;
    public Iterator j;
    public fln k;
    public Collection l;
    public Collection m;
    public Iterator n;
    public Collection o;
    public Collection p;
    public long q;
    public long r;
    public byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ jnn u;
    public final /* synthetic */ File v;
    public final /* synthetic */ nqa w;
    public final /* synthetic */ long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmn(jnn jnnVar, File file, nqa nqaVar, long j, Continuation continuation) {
        super(2, continuation);
        this.u = jnnVar;
        this.v = file;
        this.w = nqaVar;
        this.x = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        jmn jmnVar = new jmn(this.u, this.v, this.w, this.x, continuation);
        jmnVar.t = obj;
        return jmnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jmn) create((mln) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x028b  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:121:0x0300  */
    /* JADX WARN: Code duplicated, block: B:124:0x0306  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0266 -> B:105:0x0285). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0306 -> B:125:0x0310). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0333 -> B:128:0x0340). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jmn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
