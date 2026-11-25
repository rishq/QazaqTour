package defpackage;

import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.mapbox.maps.MapView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zc6 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 4;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, xme xmeVar, pw9 pw9Var, w7i w7iVar, l8i l8iVar) {
        super(2, continuation);
        this.k = un8Var;
        this.l = k7iVar;
        this.j = ycdVar;
        this.m = xmeVar;
        this.n = pw9Var;
        this.o = w7iVar;
        this.p = l8iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                return new zc6((ycd) this.j, continuation, (ContentListFragment) this.k, (els) this.l, (els) this.m, (b8v) obj3, (els) this.n, (b8v) obj2);
            case 1:
                return new zc6((x46) this.n, (ArrayList) obj3, (List) obj2, continuation);
            case 2:
                return new zc6((Set) obj3, (j6b) obj2, continuation);
            case 3:
                zc6 zc6Var = new zc6((qlo) this.l, (zgo) this.m, (f7k) this.n, (Function1) obj3, (v6k) obj2, continuation);
                zc6Var.k = obj;
                return zc6Var;
            case 4:
                return new zc6((MapView) this.k, (wl5) this.l, (uhl) this.m, (uhl) this.n, (uhl) obj3, (uhl) obj2, continuation);
            case 5:
                return new zc6((un8) this.k, (k7i) this.l, (ycd) this.j, continuation, (xme) this.m, (pw9) this.n, (w7i) obj3, (l8i) obj2);
            default:
                return new zc6((mxt) this.j, (e3w) this.k, (mk1) this.l, (djv) this.m, (esu) this.n, (djv) obj3, (djv) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((zc6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028e  */
    /* JADX WARN: Code duplicated, block: B:102:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x02ac -> B:104:0x02ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(x46 x46Var, ArrayList arrayList, List list, Continuation continuation) {
        super(2, continuation);
        this.n = x46Var;
        this.o = arrayList;
        this.p = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(ycd ycdVar, Continuation continuation, ContentListFragment contentListFragment, els elsVar, els elsVar2, b8v b8vVar, els elsVar3, b8v b8vVar2) {
        super(2, continuation);
        this.j = ycdVar;
        this.k = contentListFragment;
        this.l = elsVar;
        this.m = elsVar2;
        this.o = b8vVar;
        this.n = elsVar3;
        this.p = b8vVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(qlo qloVar, zgo zgoVar, f7k f7kVar, Function1 function1, v6k v6kVar, Continuation continuation) {
        super(2, continuation);
        this.l = qloVar;
        this.m = zgoVar;
        this.n = f7kVar;
        this.o = function1;
        this.p = v6kVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(mxt mxtVar, e3w e3wVar, mk1 mk1Var, djv djvVar, esu esuVar, djv djvVar2, djv djvVar3, Continuation continuation) {
        super(2, continuation);
        this.j = mxtVar;
        this.k = e3wVar;
        this.l = mk1Var;
        this.m = djvVar;
        this.n = esuVar;
        this.o = djvVar2;
        this.p = djvVar3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(MapView mapView, wl5 wl5Var, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4, Continuation continuation) {
        super(2, continuation);
        this.k = mapView;
        this.l = wl5Var;
        this.m = uhlVar;
        this.n = uhlVar2;
        this.o = uhlVar3;
        this.p = uhlVar4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(Set set, j6b j6bVar, Continuation continuation) {
        super(2, continuation);
        this.o = set;
        this.p = j6bVar;
    }
}
