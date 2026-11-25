package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uoe extends lwx implements a4e {
    public voe h;
    public Map i;
    public Iterator j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public Map n;
    public Object o;
    public float p;
    public boolean q;
    public /* synthetic */ Map r;
    public /* synthetic */ Map s;
    public final /* synthetic */ Set t;
    public final /* synthetic */ voe u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uoe(Set set, voe voeVar, Continuation continuation) {
        super(4, continuation);
        this.t = set;
        this.u = voeVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        uoe uoeVar = new uoe(this.t, this.u, (Continuation) obj4);
        uoeVar.r = (Map) obj;
        uoeVar.s = (Map) obj2;
        return uoeVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0274  */
    /* JADX WARN: Code duplicated, block: B:101:0x0277  */
    /* JADX WARN: Code duplicated, block: B:103:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01df A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01c1 A[EDGE_INSN: B:122:0x01c1->B:71:0x01c1 BREAK  A[LOOP:5: B:64:0x018d->B:69:0x01b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:49:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b A[LOOP:3: B:57:0x0145->B:59:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0193  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b4 A[LOOP:5: B:64:0x018d->B:69:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fb A[LOOP:6: B:80:0x01f5->B:82:0x01fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0244 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0245  */
    /* JADX WARN: Code duplicated, block: B:90:0x0254  */
    /* JADX WARN: Code duplicated, block: B:92:0x025a  */
    /* JADX WARN: Code duplicated, block: B:97:0x026b  */
    /* JADX WARN: Code duplicated, block: B:98:0x026e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0245 -> B:87:0x0249). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:92:0x025a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
