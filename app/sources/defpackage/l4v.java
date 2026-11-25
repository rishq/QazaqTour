package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l4v implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l4v(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        int i = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                m4v m4vVar = (m4v) obj2;
                x4j x4jVar = m4vVar.b;
                int iA = m4vVar.a(i);
                p5j p5jVar = x4jVar.b;
                p5jVar.getClass();
                ln1.f0(a930.G(p5jVar), null, null, new x72((Object) p5jVar, obj, iA, (Continuation) null, (byte) 8), 3);
                break;
            default:
                mk00 mk00Var = (mk00) obj2;
                mk00Var.c.invoke(new jk00(((bk00) ((dk00) ((fk00) obj)).a).b));
                xhs xhsVar = mk00Var.d;
                if (xhsVar != null) {
                    xhsVar.invoke(Integer.valueOf(i));
                }
                break;
        }
    }
}
