package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbb extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public int j;
    public Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbb(nbb nbbVar, String str, cpy cpyVar, int i, Continuation continuation) {
        super(2, continuation);
        this.k = nbbVar;
        this.l = str;
        this.m = cpyVar;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new lbb((nbb) this.k, (String) this.l, (cpy) obj2, this.j, continuation);
            case 1:
                return new lbb(this.j, (iac) this.l, (fac) obj2, continuation);
            default:
                lbb lbbVar = new lbb((x8z) obj2, continuation);
                lbbVar.l = obj;
                return lbbVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lbb) create((tz00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x019b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ee -> B:36:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lbb.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbb(int i, iac iacVar, fac facVar, Continuation continuation) {
        super(2, continuation);
        this.j = i;
        this.l = iacVar;
        this.m = facVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbb(x8z x8zVar, Continuation continuation) {
        super(2, continuation);
        this.m = x8zVar;
    }
}
