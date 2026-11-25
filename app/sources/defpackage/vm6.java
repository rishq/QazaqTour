package defpackage;

import android.app.Application;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vm6 {
    public final Application a;
    public final io6 b;

    public vm6(Application application, io6 io6Var) {
        io6Var.getClass();
        this.a = application;
        this.b = io6Var;
    }

    public final Object a(String str, yk6 yk6Var) {
        return ln1.K0(this.b, new qx5(this, str, null, HttpConstants.CR), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Uri uri, String str, yk6 yk6Var) {
        um6 um6Var;
        if (yk6Var instanceof um6) {
            um6Var = (um6) yk6Var;
            int i = um6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                um6Var.j = i - Level.ALL_INT;
            } else {
                um6Var = new um6(this, yk6Var);
            }
        } else {
            um6Var = new um6(this, yk6Var);
        }
        Object objK0 = um6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = um6Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            zx5 zx5Var = new zx5((Object) this, (Object) str, (Object) uri, (Continuation) null, (byte) 3);
            um6Var.j = 1;
            objK0 = ln1.K0(this.b, zx5Var, um6Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }
}
