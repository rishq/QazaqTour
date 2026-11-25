package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kl implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ kl(Function1 function1, tfg tfgVar) {
        this.b = (byte) 4;
        this.d = function1;
        this.c = tfgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 26;
        tfg tfgVar = this.c;
        Function1 function1 = this.d;
        switch (b) {
            case 0:
                d3i d3iVar = (d3i) CollectionsKt.W(((Integer) obj).intValue(), tfgVar);
                if (d3iVar != null) {
                    function1.invoke(d3iVar);
                }
                break;
            case 1:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.g(m0iVar, tfgVar.b.size(), new wl(tfgVar, (byte) 4), new gh5(true, 1123353417, new j57(function1, tfgVar)), 4);
                break;
            case 2:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 26), new gh5(true, 802480018, new tk(tfgVar, function1, (byte) 2)));
                break;
            case 3:
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                m0iVar3.f(tfgVar.b.size(), new z5(new v3q((byte) 5), tfgVar, b2), new dlp(tfgVar, (byte) 3), new gh5(true, 802480018, new tk(tfgVar, function1, (byte) 3)));
                break;
            default:
                jl4 jl4Var = (jl4) obj;
                if (jl4Var != null) {
                    function1.invoke(uo9.getEntries().get(tfgVar.b.indexOf(jl4Var)));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kl(tfg tfgVar, Function1 function1, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = function1;
    }
}
