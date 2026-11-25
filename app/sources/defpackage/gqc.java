package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gqc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;

    public /* synthetic */ gqc(String str, String str2, Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
        this.e = function0;
        this.f = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.f;
        Function0 function1 = this.e;
        String str = this.d;
        String str2 = this.c;
        miv mivVar = (miv) obj;
        switch (b) {
            case 0:
                mivVar.getClass();
                jiv.h(mivVar, iz4.j(new r47(str2, new hua(function1, (byte) 10)), new r47(str, new hua(function0, (byte) 9))));
                break;
            default:
                mivVar.getClass();
                jiv.h(mivVar, iz4.j(new r47(str2, new k6k(function1, (byte) 8)), new r47(str, new k6k(function0, (byte) 9))));
                break;
        }
        return Unit.a;
    }
}
