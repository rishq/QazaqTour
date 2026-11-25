package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tli implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ b4e h;
    public final /* synthetic */ b4e i;
    public final /* synthetic */ Object j;

    public /* synthetic */ tli(tfg tfgVar, Function0 function0, boolean z, Function2 function2, b9f b9fVar, Function1 function1, Function2 function3, Function1 function4) {
        this.c = tfgVar;
        this.d = function0;
        this.e = z;
        this.g = function2;
        this.h = b9fVar;
        this.f = function1;
        this.i = function3;
        this.j = function4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.j;
        b4e b4eVar = this.i;
        b4e b4eVar2 = this.h;
        b4e b4eVar3 = this.g;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) b4eVar3;
                vli vliVar = (vli) obj2;
                Function0 function1 = (Function0) b4eVar2;
                Function0 function2 = (Function0) b4eVar;
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                byte b2 = 4;
                if (this.e) {
                    gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new y5i((byte) 10), null, new gh5(true, 1112663265, new uli(this.d, function0, (byte) 0)));
                }
                gwhVar.d((5 & 1) != 0 ? null : "lists-tab-ctas", new y5i((byte) 11), null, new gh5(true, -511546426, new sbe(vliVar, function1, (byte) 12)));
                y5i y5iVar = new y5i((byte) 12);
                hpg hpgVar = new hpg(HttpConstants.CR);
                tfg tfgVar = this.c;
                gwhVar.f(tfgVar.b.size(), new z5(y5iVar, tfgVar, (byte) 20), new p49(hpgVar, tfgVar, b2), new sk(tfgVar, (byte) 19), new gh5(true, -1117249557, new fe8((List) tfgVar, this.f, (Object) function2, (byte) 5)));
                break;
            default:
                b9f b9fVar = (b9f) b4eVar2;
                Function2 function3 = (Function2) b4eVar;
                Function1 function4 = (Function1) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                lus lusVar = new lus((byte) 25);
                tfg tfgVar2 = this.c;
                m0iVar.f(tfgVar2.b.size(), new gmu(lusVar, tfgVar2, (byte) 2), new dlp(tfgVar2, (byte) 7), new gh5(true, 2039820996, new k6v(tfgVar2, this.d, this.e, (Function2) b4eVar3, b9fVar, this.f, function3, function4)));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tli(boolean z, tfg tfgVar, Function0 function0, Function0 function1, vli vliVar, Function0 function2, Function1 function3, Function0 function4) {
        this.e = z;
        this.c = tfgVar;
        this.d = function0;
        this.g = function1;
        this.j = vliVar;
        this.h = function2;
        this.f = function3;
        this.i = function4;
    }
}
