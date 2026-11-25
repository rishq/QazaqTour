package defpackage;

import com.alltrails.alltrails.worker.map.MapDownloadException;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m1k implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v1k c;

    public /* synthetic */ m1k(v1k v1kVar, byte b) {
        this.b = b;
        this.c = v1kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        double dCurrentTimeMillis;
        String string2;
        byte b = this.b;
        byte b2 = 3;
        v1k v1kVar = this.c;
        byte b3 = 0;
        byte b4 = 2;
        switch (b) {
            case 0:
                ucj ucjVar = v1kVar.y;
                tfj tfjVar = v1kVar.E;
                k930 k930Var = v1kVar.F;
                Pair pair = (Pair) obj;
                ogk ogkVar = (ogk) pair.b;
                on9 on9Var = (on9) pair.c;
                if (Intrinsics.f(on9Var, dn9.a)) {
                    tfj.b(tfjVar, "MapLayerDownloadWorker", "onCancel - " + ogkVar, null, 12);
                } else {
                    double dCurrentTimeMillis2 = 0.0d;
                    if (on9Var instanceof en9) {
                        en9 en9Var = (en9) on9Var;
                        long jA = en9Var.a();
                        long jB = en9Var.b();
                        tfj.b(tfjVar, "MapLayerDownloadWorker", "onComplete: " + ogkVar, null, 12);
                        ucjVar.getClass();
                        ogkVar.getClass();
                        tcj tcjVar = (tcj) ucjVar.c.remove(ogkVar);
                        hz0 hz0Var = ucjVar.a;
                        if (tcjVar != null) {
                            ((duy) ucjVar.b).getClass();
                            dCurrentTimeMillis = System.currentTimeMillis() - tcjVar.b();
                        } else {
                            dCurrentTimeMillis = 0.0d;
                        }
                        String str = (tcjVar == null || (string2 = tcjVar.a().toString()) == null) ? "" : string2;
                        hz0Var.b(new mqj(dCurrentTimeMillis, 0L, str, String.valueOf(ogkVar.c()), String.valueOf(ogkVar.d()), ogkVar.b() + "-" + ogkVar.e(), jA, jB));
                        zd5 zd5VarQ = v1kVar.u.q(ogkVar, t0k.Complete, Long.valueOf(jA), Float.valueOf(1.0f), null);
                        c6j c6jVar = v1kVar.z;
                        c6jVar.getClass();
                        oy2.D(new zd5(zd5VarQ, new zd5(ddw.f(Boolean.valueOf(rsy.isLegacyLayer(ogkVar.b()))), new bis(new yyq(ogkVar, c6jVar, (byte) 28), (byte) 4), b4), b3).f(new tni(v1kVar, jA, ogkVar)), ogkVar, k930Var);
                    } else if (on9Var instanceof hn9) {
                        MapDownloadException mapDownloadExceptionA = ((hn9) on9Var).a();
                        tfj.k(v1kVar.E, "MapLayerDownloadWorker", "onError - " + ogkVar + " - " + mapDownloadExceptionA.getB(), null, null, null, 28);
                        String string3 = tos.a.b(mapDownloadExceptionA.getClass()).toString();
                        ucjVar.getClass();
                        ogkVar.getClass();
                        string3.getClass();
                        tcj tcjVar2 = (tcj) ucjVar.c.remove(ogkVar);
                        hz0 hz0Var2 = ucjVar.a;
                        if (tcjVar2 != null) {
                            ((duy) ucjVar.b).getClass();
                            dCurrentTimeMillis2 = System.currentTimeMillis() - tcjVar2.b();
                        }
                        Double dValueOf = Double.valueOf(dCurrentTimeMillis2);
                        String str2 = (tcjVar2 == null || (string = tcjVar2.a().toString()) == null) ? "" : string;
                        hz0Var2.b(new kqj(dValueOf, string3, 0L, str2, String.valueOf(ogkVar.c()), String.valueOf(ogkVar.d()), ogkVar.b() + "-" + ogkVar.e()));
                        oy2.D(v1kVar.u.q(ogkVar, t0k.Error, null, null, mapDownloadExceptionA).f(new o63(v1kVar, ogkVar, b2)), ogkVar, k930Var);
                    } else {
                        if (!(on9Var instanceof jn9)) {
                            k530.a();
                            return null;
                        }
                        jn9 jn9Var = (jn9) on9Var;
                        float fA = jn9Var.a();
                        long jB2 = jn9Var.b();
                        if (((int) (100.0f * fA)) == 100) {
                            tfj.h(v1kVar.E, "MapLayerDownloadWorker", "ignore progress at 100%, handle in onComplete (" + ogkVar + ")", null, null, null, 28);
                        } else {
                            oy2.D(v1kVar.u.q(ogkVar, t0k.Pending, Long.valueOf(jB2), Float.valueOf(fA), null), ogkVar, k930Var);
                        }
                    }
                }
                return Unit.a;
            default:
                List list = (List) obj;
                list.getClass();
                tfj.i(v1kVar.E, "MapLayerDownloadWorker", "deleteAllMapLayerDownloads: " + list, null, 12);
                qty qtyVar = (qty) v1kVar.s;
                qtyVar.getClass();
                de5 de5Var = new de5(new rw7(qtyVar, list, b2), (byte) 2);
                rgk rgkVar = v1kVar.w;
                rgkVar.getClass();
                return new zd5(new zd5(de5Var, new de5(new rw7(rgkVar, list, (byte) 1), (byte) 2).k(rgkVar.a), b3), new de5(new o63(list, v1kVar, b4), (byte) 2), b3).l(Integer.valueOf(list.size()));
        }
    }
}
