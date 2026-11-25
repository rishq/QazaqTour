package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bh10 {
    public final Resources a;
    public final q810 b;
    public final euw c;
    public final xcj d;

    public bh10(Resources resources, q810 q810Var, euw euwVar, xcj xcjVar) {
        resources.getClass();
        q810Var.getClass();
        this.a = resources;
        this.b = q810Var;
        this.c = euwVar;
        this.d = xcjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Uri uri, Context context, yk6 yk6Var) {
        ah10 ah10Var;
        Object objB;
        if (yk6Var instanceof ah10) {
            ah10Var = (ah10) yk6Var;
            int i = ah10Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ah10Var.j = i - Level.ALL_INT;
            } else {
                ah10Var = new ah10(this, yk6Var);
            }
        } else {
            ah10Var = new ah10(this, yk6Var);
        }
        Object obj = ah10Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ah10Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            ah10Var.j = 1;
            objB = this.c.B(uri, context, ah10Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        boolean z = objB instanceof fct;
        if (!z) {
            this.d.a.b(new x7u((Long) (z ? null : objB)));
        }
        return objB;
    }
}
