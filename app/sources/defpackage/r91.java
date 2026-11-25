package defpackage;

import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r91 implements njy {
    public final View a;
    public final Function1 b;
    public final Function0 c;
    public final kil d = new kil();
    public final vqw e = new vqw(new m91(this, 0));
    public final m91 f = new m91(this, 1);
    public final m91 g = new m91(this, 2);
    public ActionMode h;
    public h1 i;
    public Runnable j;

    public r91(View view, Function1 function1, Function0 function0) {
        this.a = view;
        this.b = function1;
        this.c = function0;
    }

    @Override // defpackage.njy
    public final Object a(ejy ejyVar, lwx lwxVar) {
        Object objA = kil.a(this.d, new g60(this, ejyVar, null, (byte) 3), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
