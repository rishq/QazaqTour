package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class geb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ geb(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                Set set = (Set) obj4;
                Function0 function0 = (Function0) obj2;
                String str = (String) obj;
                str.getClass();
                set.add(str);
                if (Intrinsics.f(CollectionsKt.Q0((tfg) obj3), set)) {
                    function0.invoke();
                }
                return Unit.a;
            case 1:
                s0k s0kVar = (s0k) obj3;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                y.a("ReconcilePendingOfflineMapDownloads", "restarting download shouldShowNotification: " + (!bool.booleanValue()));
                return ((v1k) ((q6s) obj4).a).d0(s0kVar, new fdk((b40) obj2), bool.booleanValue() ? new olw() : null);
            case 2:
                fju fjuVar = (fju) obj4;
                mju mjuVar = (mju) obj2;
                nhl nhlVar = fjuVar.c;
                if (nhlVar.b(obj3)) {
                    wg3.l(d6e.n("Key ", " was used multiple times ", obj3));
                    return null;
                }
                fjuVar.b.remove(obj3);
                nhlVar.l(obj3, mjuVar);
                return new as(fjuVar, obj3, mjuVar, HttpConstants.CR);
            default:
                l07 l07Var = (l07) obj2;
                Throwable th = (Throwable) obj;
                ((z64) obj4).invoke(th);
                sm3 sm3Var = (sm3) ((q3y) obj3).d;
                sm3Var.c(th, false);
                while (true) {
                    Object objB = sh4.b(sm3Var.n());
                    if (objB == null) {
                        return Unit.a;
                    }
                    l07Var.invoke(objB, th);
                }
                break;
        }
    }
}
