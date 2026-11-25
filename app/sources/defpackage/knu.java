package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class knu extends lwx implements c4e {
    public Object h;
    public boolean i;
    public boolean j;
    public /* synthetic */ List k;
    public /* synthetic */ String l;
    public /* synthetic */ ymu m;
    public /* synthetic */ boolean n;
    public final /* synthetic */ mnu o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public knu(mnu mnuVar, Continuation continuation) {
        super(5, continuation);
        this.o = mnuVar;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        knu knuVar = new knu(this.o, (Continuation) obj5);
        knuVar.k = (List) obj;
        knuVar.l = (String) obj2;
        knuVar.m = (ymu) obj3;
        knuVar.n = zBooleanValue;
        return knuVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List, ymu] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ?? r9;
        List listC0;
        Object objA;
        List list;
        List listB0;
        List listC1 = this.k;
        String str = this.l;
        ymu ymuVar = this.m;
        boolean z = this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.j;
        mnu mnuVar = this.o;
        if (!z2) {
            hzg.W(obj);
            if (z) {
                if (str.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listC1) {
                        e60 e60Var = (e60) obj2;
                        String str2 = e60Var.a.b;
                        Locale locale = Locale.ROOT;
                        String lowerCase = str2.toLowerCase(locale);
                        lowerCase.getClass();
                        String lowerCase2 = e60Var.a.d.toLowerCase(locale);
                        lowerCase2.getClass();
                        String strConcat = lowerCase.concat(lowerCase2);
                        String lowerCase3 = str.toLowerCase(locale);
                        lowerCase3.getClass();
                        if (StringsKt.L(strConcat, lowerCase3, false)) {
                            arrayList.add(obj2);
                        }
                    }
                    listC1 = isg.c0(arrayList);
                }
                int i = fnu.a[ymuVar.ordinal()];
                if (i == 1) {
                    listB0 = CollectionsKt.B0(listC1, new y0o((byte) 22));
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    listB0 = CollectionsKt.B0(listC1, new y0o((byte) 21));
                }
                List list2 = listB0;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    e60 e60Var2 = (e60) it.next();
                    long j = e60Var2.a.a;
                    String strB = mnuVar.k.b(j);
                    d00 d00Var = e60Var2.a;
                    String str3 = d00Var.b;
                    int i2 = d00Var.c;
                    String str4 = d00Var.d;
                    i9p i9pVar = e60Var2.b;
                    Iterator it2 = it;
                    nn9 nn9Var = i9pVar.b;
                    arrayList2.add(new v6p(j, strB, str3, i2, null, null, str4, false, t6p.c, new zcp(new pm9(yg8.e0(nn9Var), yg8.e0(nn9Var))), i9pVar.c, true));
                    it = it2;
                }
                listC0 = isg.c0(arrayList2);
                r9 = 0;
            } else {
                r9 = 0;
                tfj.i(mnuVar.m, "SavedParksViewModel", "User is not plus, not showing saved parks", null, 12);
                listC0 = y9a.b;
            }
            l4i l4iVar = mnuVar.i;
            this.k = r9;
            this.l = str;
            this.m = r9;
            this.h = listC0;
            this.n = z;
            this.i = z;
            this.j = true;
            objA = l4iVar.a(this);
            if (objA == vo6Var) {
                return vo6Var;
            }
            list = listC0;
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.i;
            List list3 = (List) this.h;
            hzg.W(obj);
            list = list3;
            objA = obj;
        }
        mnuVar.c.I4(new m0c(mnuVar, list, new anu(z, (r4i) objA, 14), !((Collection) mnuVar.o.b.getValue()).isEmpty(), str, (byte) 4));
        return Unit.a;
    }
}
