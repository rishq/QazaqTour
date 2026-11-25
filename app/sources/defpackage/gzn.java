package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.shared.premium.upsell.ui.embedded.NavigatorSelectRouteUpsell$Type;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gzn {
    public static final /* synthetic */ int d = 0;
    public final k3l a;
    public final yif b;
    public final zoe c;

    static {
        byte b = zoe.k;
    }

    public gzn(k3l k3lVar, yif yifVar, zoe zoeVar) {
        yifVar.getClass();
        zoeVar.getClass();
        this.a = k3lVar;
        this.b = yifVar;
        this.c = zoeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        fzn fznVar;
        if (yk6Var instanceof fzn) {
            fznVar = (fzn) yk6Var;
            int i = fznVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fznVar.j = i - Level.ALL_INT;
            } else {
                fznVar = new fzn(this, yk6Var);
            }
        } else {
            fznVar = new fzn(this, yk6Var);
        }
        Object objA = fznVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fznVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            NavigatorSelectRouteUpsell$Type navigatorSelectRouteUpsell$Type = NavigatorSelectRouteUpsell$Type.a;
            fznVar.j = 1;
            zoe zoeVar = this.c;
            zoeVar.getClass();
            navigatorSelectRouteUpsell$Type.getClass();
            objA = zoeVar.a.a(fznVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return a.c(new zc((mom) objA));
    }
}
