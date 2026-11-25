package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class he1 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ he1(String str, byte b) {
        super(0);
        this.h = b;
        this.i = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        String str = this.i;
        switch (b) {
            case 0:
                return new xje(str);
            case 1:
                String str2 = this.i;
                str2.getClass();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                jdx jdxVar = jdx.b;
                cdx cdxVar = cdx.b;
                ml9 ml9Var = ml9.b;
                ujj ujjVar = ujj.b;
                aba abaVar = aba.b;
                lg3 lg3Var = lg3.b;
                ksy ksyVar = ksy.b;
                rl9 rl9Var = rl9.b;
                return new lxr(str2, aaaVar, jdxVar, cdxVar, ml9Var, ujjVar, ujjVar, ujjVar, jdxVar, abaVar, lg3Var, ujjVar, ksyVar, rl9Var, ujjVar, rl9Var, rl9Var);
            case 2:
                return new ofx(str);
            default:
                pk30 pk30Var = pk30.a;
                xh30 xh30Var = xh30.k;
                pk30Var.getClass();
                pk30.b(str, null, xh30Var);
                return Unit.a;
        }
    }
}
