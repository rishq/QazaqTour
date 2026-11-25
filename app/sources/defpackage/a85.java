package defpackage;

import com.alltrails.alltrails.community.service.feed.models.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a85 extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a85(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = 5;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                a85 a85Var = new a85(i, (Continuation) obj5, (byte) 0);
                a85Var.j = (i2j) obj;
                a85Var.k = (vlc) obj2;
                a85Var.l = (Map) obj3;
                a85Var.i = zBooleanValue;
                return a85Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                a85 a85Var2 = new a85(i, (Continuation) obj5, (byte) 1);
                a85Var2.i = zBooleanValue2;
                a85Var2.j = (List) obj2;
                a85Var2.k = (List) obj3;
                a85Var2.l = (u4q) obj4;
                return a85Var2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                a85 a85Var3 = new a85(i, (Continuation) obj5, (byte) 2);
                a85Var3.j = (Pair) obj;
                a85Var3.k = (g210) obj2;
                a85Var3.l = (d110) obj3;
                a85Var3.i = zBooleanValue3;
                return a85Var3.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
                a85 a85Var4 = new a85(i, (Continuation) obj5, (byte) 3);
                a85Var4.j = (xer) obj;
                a85Var4.k = (p0u) obj2;
                a85Var4.l = (ei9) obj3;
                a85Var4.i = zBooleanValue4;
                return a85Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                i2j i2jVar = (i2j) this.j;
                vlc vlcVar = (vlc) this.k;
                Map map = (Map) this.l;
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (i2jVar.c) {
                    return lkc.a;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    oz4.w(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
                }
                boolean z2 = false;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((a) it2.next()) instanceof a.C0030a) {
                            z2 = true;
                        }
                    }
                }
                return new kkc(vlcVar, z, !z2);
            case 1:
                boolean z3 = this.i;
                List list = (List) this.j;
                List list2 = (List) this.k;
                u4q u4qVar = (u4q) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(new Long(((o4q) it3.next()).a));
                }
                return new h5q(z3, list, linkedHashSet, u4qVar);
            case 2:
                Pair pair = (Pair) this.j;
                g210 g210Var = (g210) this.k;
                d110 d110Var = (d110) this.l;
                boolean z4 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = (Boolean) pair.b;
                bool.getClass();
                boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
                g210Var.getClass();
                d110Var.getClass();
                f210 f210Var = g210Var.a;
                Object l8sVar = null;
                cpyVar = null;
                cpyVar = null;
                cpy cpyVar = null;
                l8sVar = null;
                l8sVar = null;
                if (g210Var.c && !(f210Var instanceof x110)) {
                    f210Var = null;
                }
                if (d110Var.a && !d110Var.b && zBooleanValue && z4) {
                    l8sVar = k8s.a;
                } else if (f210Var instanceof x110) {
                    l8sVar = new j8s(((x110) f210Var).b);
                } else if (f210Var instanceof z110) {
                    z110 z110Var = (z110) f210Var;
                    if (z110Var.e() && (z110Var.getKey() instanceof k03)) {
                        cpy cpyVarB = z110Var.b();
                        if (cpyVarB != null) {
                            m17 m17VarD = z110Var.d();
                            if (m17VarD != null) {
                                if (!(m17VarD instanceof l17)) {
                                    if (m17VarD instanceof i17) {
                                        switch (c9s.a[((i17) m17VarD).a.ordinal()]) {
                                            case 5:
                                            case 6:
                                            case 7:
                                            case 8:
                                            case 9:
                                            case 10:
                                            case 11:
                                            case 12:
                                            case 13:
                                            case 14:
                                            case 15:
                                            case 16:
                                            case 17:
                                                cpyVar = cpyVarB;
                                            case 1:
                                            case 2:
                                            case 3:
                                            case 4:
                                                n03 key = z110Var.getKey();
                                                key.getClass();
                                                l8sVar = new l8s((k03) key, cpyVar);
                                                break;
                                            default:
                                                k530.a();
                                                return null;
                                        }
                                    }
                                }
                            }
                            k530.a();
                            return null;
                        }
                        n03 key2 = z110Var.getKey();
                        key2.getClass();
                        l8sVar = new l8s((k03) key2, cpyVar);
                    }
                }
                return new Pair(bool, l8sVar);
            default:
                xer xerVar = (xer) this.j;
                p0u p0uVar = (p0u) this.k;
                ei9 ei9Var = (ei9) this.l;
                boolean z5 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new i110(p0uVar, xerVar, ei9Var, z5);
        }
    }
}
