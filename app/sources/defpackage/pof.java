package defpackage;

import android.app.Application;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pof extends lwx implements d4e {
    public /* synthetic */ cof h;
    public /* synthetic */ bof i;
    public /* synthetic */ lxm j;
    public /* synthetic */ ify k;
    public final /* synthetic */ vof l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pof(vof vofVar, Continuation continuation) {
        super(6, continuation);
        this.l = vofVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        cof cofVar = this.h;
        bof bofVar = this.i;
        lxm lxmVar = this.j;
        ify ifyVar = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        boolean zC = lxmVar.c();
        if (cofVar.b == 0 || cofVar.c <= 0 || (bofVar instanceof ynf)) {
            return new apf(zC);
        }
        if (!(bofVar instanceof aof)) {
            return cpf.a;
        }
        epf epfVar = new epf(cofVar.a);
        List list = ((aof) bofVar).a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            vof vofVar = this.l;
            if (!zHasNext) {
                return new gpf(cofVar.d, epfVar, isg.c0(arrayList), vofVar.h.a().b(), zC, ifyVar == ify.CONTROL, ifyVar == ify.REMOVE_SWIPING_ROTATE, 32);
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            Application application = vofVar.c;
            long j = ((dof) next).a;
            ydg ydgVar = obq.a;
            zdg zdgVar = zdg.c;
            ri1.a.getClass();
            arrayList.add(new zof(i, obq.b(j, zdgVar, ri1.a(application), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")), null));
            i = i2;
        }
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ((Boolean) obj3).getClass();
        pof pofVar = new pof(this.l, (Continuation) obj6);
        pofVar.h = (cof) obj;
        pofVar.i = (bof) obj2;
        pofVar.j = (lxm) obj4;
        pofVar.k = (ify) obj5;
        return pofVar.invokeSuspend(Unit.a);
    }
}
