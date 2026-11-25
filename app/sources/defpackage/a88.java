package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a88 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 2;
    public byte i;
    public Object j;
    public Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(String str, c cVar, Filter filter, String str2, lcw lcwVar, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.j = cVar;
        this.l = filter;
        this.m = str2;
        this.n = lcwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                a88 a88Var = new a88((List) obj3, (ArrayList) obj2, continuation);
                a88Var.l = obj;
                return a88Var;
            case 1:
                a88 a88Var2 = new a88((yza) this.l, (Function1) obj3, (Function2) obj2, continuation);
                a88Var2.j = obj;
                return a88Var2;
            case 2:
                return new a88((String) this.k, (c) this.j, (Filter) this.l, (String) obj3, (lcw) obj2, continuation);
            default:
                a88 a88Var3 = new a88((ozq) obj3, (lzq) obj2, this.l, continuation);
                a88Var3.j = obj;
                return a88Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((a88) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((a88) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((a88) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((a88) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x022d, code lost:
    
        if (r0 == r1) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (defpackage.hzg.f(r8, r2, r18) == r9) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dc, code lost:
    
        if (r0 == r11) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b9, code lost:
    
        if (r0 == r11) goto L95;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a88.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(ozq ozqVar, lzq lzqVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.m = ozqVar;
        this.n = lzqVar;
        this.l = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(yza yzaVar, Function1 function1, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.l = yzaVar;
        this.m = function1;
        this.n = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.m = list;
        this.n = arrayList;
    }
}
