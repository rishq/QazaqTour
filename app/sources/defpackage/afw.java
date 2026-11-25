package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class afw extends lwx implements Function1 {
    public coc h;
    public String i;
    public String j;
    public byte k;
    public final /* synthetic */ tnt l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afw(tnt tntVar, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.l = tntVar;
        this.m = str;
        this.n = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new afw(this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((afw) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        coc cocVar;
        String str;
        String str2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.k;
        if (b == 0) {
            hzg.W(obj);
            tnt tntVar = this.l;
            cocVar = (coc) tntVar.b;
            this.h = cocVar;
            String str3 = this.m;
            this.i = str3;
            String str4 = this.n;
            this.j = str4;
            this.k = (byte) 1;
            obj = ((rlc) tntVar.d).getAllFeedItemVersionsQueryParams(this);
            if (obj != vo6Var) {
                str = str3;
                str2 = str4;
            }
        }
        if (b != 1) {
            if (b == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = this.j;
        str = this.i;
        cocVar = this.h;
        hzg.W(obj);
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = (byte) 2;
        Object singlePostById = cocVar.getSinglePostById(str, str2, (Map) obj, this);
        return singlePostById == vo6Var ? vo6Var : singlePostById;
    }
}
