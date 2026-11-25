package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hfx extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ pfx i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hfx(pfx pfxVar, byte b) {
        super(2);
        this.h = b;
        this.i = pfxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Continuation continuation = null;
        pfx pfxVar = this.i;
        switch (b) {
            case 0:
                ack ackVar = (ack) obj;
                ackVar.getClass();
                ((yir) obj2).getClass();
                yir yirVar = (yir) ((nqw) pfxVar.c).getValue();
                yirVar.getClass();
                if (yirVar != yir.b) {
                    ln1.f0(ackVar.i, null, null, new v3k((Object) ackVar, (Object) yirVar, continuation, (byte) 17), 3);
                }
                break;
            case 1:
                ack ackVar2 = (ack) obj;
                ackVar2.getClass();
                ((q82) obj2).getClass();
                q82 q82Var = (q82) ((nqw) pfxVar.d).getValue();
                q82Var.getClass();
                ArrayList arrayList = ackVar2.e.a.b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((m7h) it.next()).a(null);
                }
                arrayList.clear();
                ackVar2.e = q82Var;
                ln1.f0(ackVar2.i, null, null, new v3k((Object) ackVar2, (Object) q82Var, continuation, (byte) 16), 3);
                break;
            case 2:
                ack ackVar3 = (ack) obj;
                ackVar3.getClass();
                ((xwr) obj2).getClass();
                xwr xwrVar = (xwr) ((nqw) pfxVar.f).getValue();
                xwrVar.getClass();
                ArrayList arrayList2 = ackVar3.f.a.c;
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((m7h) it2.next()).a(null);
                }
                arrayList2.clear();
                ackVar3.f = xwrVar;
                ln1.f0(ackVar3.i, null, null, new v3k((Object) ackVar3, (Object) xwrVar, continuation, (byte) 18), 3);
                break;
            case 3:
                ack ackVar4 = (ack) obj;
                ackVar4.getClass();
                ((arw) obj2).getClass();
                arw arwVar = (arw) ((nqw) pfxVar.e).getValue();
                arwVar.getClass();
                ArrayList arrayList3 = ackVar4.g.a.c;
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    ((m7h) it3.next()).a(null);
                }
                arrayList3.clear();
                ackVar4.g = arwVar;
                ln1.f0(ackVar4.i, null, null, new v3k((Object) ackVar4, (Object) arwVar, continuation, (byte) 19), 3);
                break;
            default:
                ack ackVar5 = (ack) obj;
                ackVar5.getClass();
                ((khy) obj2).getClass();
                khy khyVar = (khy) ((nqw) pfxVar.g).getValue();
                khyVar.getClass();
                khy khyVar2 = ackVar5.h;
                ackVar5.h = khyVar;
                ArrayList arrayList4 = khyVar2.a.d;
                Iterator it4 = arrayList4.iterator();
                while (true) {
                    Continuation continuation2 = null;
                    if (!it4.hasNext()) {
                        arrayList4.clear();
                        ln1.f0(ackVar5.i, null, null, new n0j(ackVar5, khyVar2, khyVar, continuation2, (byte) 12), 3);
                    } else {
                        ((m7h) it4.next()).a(null);
                    }
                    break;
                }
                break;
        }
        return Unit.a;
    }
}
