package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u6c extends lwx implements Function2 {
    public a4a h;
    public String i;
    public Function2 j;
    public Iterator k;
    public int l;
    public int m;
    public long n;
    public boolean o;
    public final /* synthetic */ List p;
    public final /* synthetic */ Function2 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6c(List list, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.p = list;
        this.q = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new u6c(this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((u6c) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        a4a a4aVar;
        String str;
        int i;
        int i2;
        long j;
        a4a a4aVar2;
        String str2;
        int i3;
        Function2 function2;
        int i4;
        Iterator it;
        long j2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.o;
        if (!z) {
            hzg.W(obj);
            a4aVar = a4a.a;
            str = "otel-external-export";
            List list = this.p;
            i = 0;
            i2 = (Build.VERSION.SDK_INT < 29 || !Trace.isEnabled()) ? 0 : 1;
            if (i2 != 0) {
                Trace.beginSection("emb-otel-external-export");
            }
            j = 0;
            try {
                Iterator it2 = list.iterator();
                a4aVar2 = a4aVar;
                str2 = "otel-external-export";
                i3 = i2;
                function2 = this.q;
                i4 = 0;
                it = it2;
                j2 = 0;
            } catch (Throwable th) {
                th = th;
                if (i != 0) {
                    a4aVar.getClass();
                    h18.p(j, a4a.b, str);
                }
                if (i2 != 0) {
                    Trace.endSection();
                }
                throw th;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.n;
            i3 = this.m;
            i4 = this.l;
            it = this.k;
            function2 = this.j;
            str2 = this.i;
            a4aVar2 = this.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            try {
                Object next = it.next();
                this.h = a4aVar2;
                this.i = str2;
                this.j = function2;
                this.k = it;
                this.l = i4;
                this.m = i3;
                this.n = j2;
                this.o = true;
                if (function2.invoke(next, this) == vo6Var) {
                    return vo6Var;
                }
            } catch (Throwable th2) {
                th = th2;
                i2 = i3;
                str = str2;
                j = j2;
                i = i4;
                a4aVar = a4aVar2;
                if (i != 0) {
                    a4aVar.getClass();
                    h18.p(j, a4a.b, str);
                }
                if (i2 != 0) {
                    Trace.endSection();
                }
                throw th;
            }
        }
        Unit unit = Unit.a;
        if (i4 != 0) {
            a4aVar2.getClass();
            h18.p(j2, a4a.b, str2);
        }
        if (i3 != 0) {
            Trace.endSection();
        }
        return Unit.a;
    }
}
