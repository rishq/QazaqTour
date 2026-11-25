package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xv10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ jx10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xv10(byte b, jx10 jx10Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = jx10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        jx10 jx10Var = this.j;
        switch (b) {
            case 0:
                xv10 xv10Var = new xv10((byte) 0, jx10Var, continuation);
                xv10Var.i = obj;
                return xv10Var;
            case 1:
                xv10 xv10Var2 = new xv10((byte) 1, jx10Var, continuation);
                xv10Var2.i = obj;
                return xv10Var2;
            case 2:
                xv10 xv10Var3 = new xv10((byte) 2, jx10Var, continuation);
                xv10Var3.i = obj;
                return xv10Var3;
            case 3:
                xv10 xv10Var4 = new xv10((byte) 3, jx10Var, continuation);
                xv10Var4.i = obj;
                return xv10Var4;
            default:
                xv10 xv10Var5 = new xv10((byte) 4, jx10Var, continuation);
                xv10Var5.i = obj;
                return xv10Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((xv10) create((yt10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((xv10) create((d26) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((xv10) create((ev10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((xv10) create((yt10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((xv10) create((d720) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        cu10 cu10Var;
        boolean z2;
        byte b = this.h;
        jx10 jx10Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jx10Var.J6((yt10) obj2);
                break;
            case 1:
                d26 d26Var = (d26) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (d26Var != null) {
                    e6x e6xVar = jx10Var.K;
                    lx10 lx10Var = jx10Var.c;
                    kx10 kx10Var = (kx10) e6xVar.getValue();
                    lx10Var.getClass();
                    kx10Var.getClass();
                    Context context = lx10Var.a;
                    sdi actionLink = d26Var.getConnection().getActionLink();
                    if (actionLink == null) {
                        cu10Var = null;
                    } else {
                        uz5 connection = d26Var.getConnection();
                        List<sdi> links = d26Var.getConnection().getLinks();
                        if ((links instanceof Collection) && links.isEmpty()) {
                            z = false;
                        } else {
                            Iterator<T> it = links.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                } else if (((sdi) it.next()).getRel() == wdi.RequestFollowBack) {
                                    z = true;
                                }
                            }
                        }
                        cu10Var = new cu10(k4q.Y(connection, context, z, false), actionLink, d26Var.isLoading(), d26Var.getConnection().getDismissLink(), d26Var.getConnection().getBlockLink(), d26Var.getConnection().getRemoveFollowerLink());
                    }
                    boolean zContains = d26Var.getConnection().getConnectionStatuses().contains(u26.BlockedBy);
                    List<sdi> links2 = d26Var.getConnection().getLinks();
                    if ((links2 instanceof Collection) && links2.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator<T> it2 = links2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                            } else if (((sdi) it2.next()).getRel() == wdi.RemoveFollower) {
                                z2 = true;
                            }
                        }
                    }
                    kx10 kx10VarA = kx10.a(kx10Var, 0L, false, false, null, null, null, null, null, null, null, null, null, null, cu10Var, null, false, null, false, zContains, z2, d26Var.getConnection().getSuggestionContext(), null, null, null, 0, 0, false, null, false, null, 1071898623);
                    e6xVar.getClass();
                    e6xVar.m(null, kx10VarA);
                }
                break;
            case 2:
                ev10 ev10Var = (ev10) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = jx10Var.K;
                lx10 lx10Var2 = jx10Var.c;
                kx10 kx10Var2 = (kx10) e6xVar2.getValue();
                lx10Var2.getClass();
                kx10Var2.getClass();
                ev10Var.getClass();
                kx10 kx10VarA2 = kx10.a(kx10Var2, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, ev10Var, null, null, 0, 0, false, null, false, null, 1071644671);
                e6xVar2.getClass();
                e6xVar2.m(null, kx10VarA2);
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jx10Var.J6((yt10) obj2);
                break;
            default:
                d720 d720Var = (d720) obj2;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = jx10Var.K;
                lx10 lx10Var3 = jx10Var.c;
                kx10 kx10Var3 = (kx10) e6xVar3.getValue();
                b720 b720Var = d720Var instanceof b720 ? (b720) d720Var : null;
                lx10Var3.getClass();
                kx10Var3.getClass();
                kx10 kx10VarA3 = b720Var != null ? kx10.a(kx10Var3, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, new qqy((int) b720Var.a, b720Var.b, b720Var.c), null, 0, 0, false, null, false, null, 1069547519) : kx10.a(kx10Var3, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, null, null, 0, 0, false, null, false, null, 1069547519);
                e6xVar3.getClass();
                e6xVar3.m(null, kx10VarA3);
                break;
        }
        return Unit.a;
    }
}
