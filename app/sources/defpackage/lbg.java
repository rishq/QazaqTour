package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.io.File;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbg {
    public final Context a;
    public final io6 b;

    public lbg(Context context, io6 io6Var) {
        io6Var.getClass();
        this.a = context;
        this.b = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var, File file, String str) {
        kbg kbgVar;
        if (yk6Var instanceof kbg) {
            kbgVar = (kbg) yk6Var;
            int i = kbgVar.j;
            if ((i & Level.ALL_INT) != 0) {
                kbgVar.j = i - Level.ALL_INT;
            } else {
                kbgVar = new kbg(this, yk6Var);
            }
        } else {
            kbgVar = new kbg(this, yk6Var);
        }
        Object objK0 = kbgVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kbgVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            unf unfVar = new unf((Object) this, (Object) str, (Object) file, (Continuation) null, (byte) 2);
            kbgVar.j = 1;
            objK0 = ln1.K0(this.b, unfVar, kbgVar);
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
