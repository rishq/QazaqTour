package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class buz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ TrailDetailsFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public buz(TrailDetailsFragment trailDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = trailDetailsFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        TrailDetailsFragment trailDetailsFragment = this.j;
        switch (b) {
            case 0:
                buz buzVar = new buz(trailDetailsFragment, continuation);
                buzVar.i = obj;
                return buzVar;
            case 1:
                buz buzVar2 = new buz((byte) 1, trailDetailsFragment, continuation);
                buzVar2.i = obj;
                return buzVar2;
            case 2:
                buz buzVar3 = new buz((byte) 2, trailDetailsFragment, continuation);
                buzVar3.i = obj;
                return buzVar3;
            case 3:
                buz buzVar4 = new buz((byte) 3, trailDetailsFragment, continuation);
                buzVar4.i = obj;
                return buzVar4;
            default:
                buz buzVar5 = new buz((byte) 4, trailDetailsFragment, continuation);
                buzVar5.i = obj;
                return buzVar5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((buz) create((fb00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((buz) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((buz) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((buz) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((buz) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x02b7, code lost:
    
        if ((r9 instanceof defpackage.db00) != false) goto L111;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.buz.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ buz(byte b, TrailDetailsFragment trailDetailsFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = trailDetailsFragment;
    }
}
