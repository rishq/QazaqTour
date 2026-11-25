package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e5p implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Context e;

    public /* synthetic */ e5p(tfg tfgVar, boolean z, Context context, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = z;
        this.e = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Context context = this.e;
        boolean z = this.d;
        tfg tfgVar = this.c;
        m0i m0iVar = (m0i) obj;
        switch (b) {
            case 0:
                m0iVar.getClass();
                m0iVar.f(tfgVar.b.size(), null, new l94(tfgVar, (byte) 5), new gh5(true, 2039820996, new ln(tfgVar, z, context, tfgVar)));
                break;
            case 1:
                m0iVar.getClass();
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 27), new gh5(true, 2039820996, new rhp(tfgVar, tfgVar, z, context)));
                break;
            default:
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, mwr.m, 3);
                m0iVar.f(tfgVar.b.size(), null, new dlp(tfgVar, (byte) 12), new gh5(true, 2039820996, new rhp(tfgVar, z, context, tfgVar)));
                break;
        }
        return Unit.a;
    }
}
