package defpackage;

import com.alltrails.alltrails.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cvn implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cvn(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 1;
        long j = this.c;
        Object obj2 = this.d;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                pyi pyiVar = (pyi) obj;
                e6x e6xVar = ((dvn) obj2).b;
                if (pyiVar != null) {
                    if (pyiVar instanceof oyi) {
                        String str = ((gun) ((oyi) pyiVar).a).a;
                        do {
                            value2 = e6xVar.getValue();
                        } while (!e6xVar.k(value2, sjk.i((Map) value2, new Pair(new Long(j), new i4h(str)))));
                    } else if (pyiVar instanceof lyi) {
                        do {
                            value = e6xVar.getValue();
                        } while (!e6xVar.k(value, sjk.i((Map) value, new Pair(new Long(j), new h4h(null)))));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                pyi pyiVar2 = (pyi) obj;
                hnt hntVar = (hnt) obj2;
                b6x b6xVar = hntVar.c;
                if (pyiVar2 != null) {
                    boolean z = pyiVar2 instanceof oyi;
                    long j2 = this.c;
                    if (z) {
                        b6xVar.I4(new x32((Object) hntVar, ((oyi) pyiVar2).a, j2, (byte) 15));
                        hntVar.D6(new ant(j2, b610.DisplayTranslatedText));
                    } else if (pyiVar2 instanceof lyi) {
                        b6xVar.I4(new zmt(hntVar, j2, b2));
                        hntVar.D6(new bnt(j2));
                        d0e d0eVar = hntVar.d;
                        d0eVar.getClass();
                        cl20 cl20Var = d0eVar.d;
                        ((uqt) d0eVar.c).getClass();
                        cl20Var.b(new vqt(new ppy(R.string.error_on_demand_translations), b3));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 2:
                pyi pyiVar3 = (pyi) obj;
                e6x e6xVar2 = ((tqt) obj2).b;
                if (pyiVar3 != null) {
                    if (pyiVar3 instanceof oyi) {
                        String str2 = ((hq00) ((oyi) pyiVar3).a).a;
                        do {
                            value4 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value4, sjk.i((Map) value4, new Pair(new Long(j), new i4h(str2)))));
                    } else if (pyiVar3 instanceof lyi) {
                        do {
                            value3 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value3, sjk.i((Map) value3, new Pair(new Long(j), new h4h(null)))));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 3:
                ((Boolean) obj).getClass();
                Object objE = ((y1q) ((hys) obj2).d).e(j, continuation);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
            default:
                qyi qyiVar = (qyi) obj;
                gt20 gt20Var = (gt20) obj2;
                b6x b6xVar2 = gt20Var.c;
                if (qyiVar != null) {
                    boolean z2 = qyiVar instanceof kyi;
                    long j3 = this.c;
                    if (z2) {
                        b6xVar2.I4(new x32((Object) gt20Var, j3, (Object) qyiVar, (byte) 21));
                    } else if (qyiVar instanceof myi) {
                        b6xVar2.I4(new ft20(gt20Var, j3, b3));
                        dl20 dl20Var = gt20Var.d;
                        ct20 ct20Var = new ct20(new ppy(R.string.error_on_demand_translations));
                        qxa qxaVar = dl20Var.c;
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(ct20Var);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ct20Var, continuation2, (byte) 29), 3);
                    } else if (qyiVar instanceof nyi) {
                        b6xVar2.I4(new ft20(gt20Var, j3, b2));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
