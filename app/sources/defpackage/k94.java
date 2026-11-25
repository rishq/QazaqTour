package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k94 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ o7l g;

    public /* synthetic */ k94(String str, String str2, String str3, Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = function0;
        this.g = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                fos.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                pjf.k(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
