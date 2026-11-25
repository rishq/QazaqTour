package defpackage;

import com.qazaqtour.model.rpc.response.TrailIdCollectionResponse;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b91 implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b91(long j, Function0 function0, boolean z) {
        this.c = j;
        this.e = function0;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                jt3 jt3Var = (jt3) obj;
                return jt3Var.c(new u81(obj2, this.d, (Object) coj.y(jt3Var, Float.intBitsToFloat((int) (jt3Var.b.e() >> 32)) / 2.0f), (Object) new ee3(this.c, 5), (byte) 0));
            default:
                final jpi jpiVar = (jpi) obj2;
                final TrailIdCollectionResponse trailIdCollectionResponse = (TrailIdCollectionResponse) obj;
                trailIdCollectionResponse.getClass();
                final long j = this.c;
                final boolean z = this.d;
                return new vf3(new uin() { // from class: poi
                    @Override // defpackage.uin
                    public final void f(ihn ihnVar) {
                        jpi jpiVar2 = jpiVar;
                        long j2 = j;
                        h220 h220Var = (h220) new qin(new qin(jpiVar2.g0(1001L, j2, z), new qni(new loi(jpiVar2, (byte) 0), (byte) 19), (byte) 0), new qni(new y5i((byte) 20), (byte) 24), (byte) 1).e(null);
                        if (h220Var == null) {
                            fy10 fy10Var = new fy10();
                            h220 h220Var2 = new h220(fy10Var);
                            fy10Var.setUserId(j2);
                            fy10Var.setRemoteId(1001L);
                            fy10Var.setType(fy10.b.USER_BUILT_IN);
                            fy10Var.setName("Completed");
                            Object objE = jpiVar2.o0(fy10Var).e(null);
                            objE.getClass();
                            h220Var2.a = (fy10) objE;
                            h220Var = h220Var2;
                        }
                        TrailIdCollectionResponse trailIdCollectionResponse2 = trailIdCollectionResponse;
                        List<Long> trailIds = trailIdCollectionResponse2.getTrailIds();
                        if (trailIds == null) {
                            trailIds = y9a.b;
                        }
                        fu8 fu8Var = new fu8((Object) h220Var, (Object) jpiVar2, (Object) trailIds, j2, (byte) 4);
                        try {
                            xhn xhnVar = new xhn(new yuf(ihnVar, (byte) 22), new qni(new gzh(trailIdCollectionResponse2, (byte) 14), (byte) 29), (byte) 1);
                            try {
                                ihn ihnVar2 = new ihn(xhnVar);
                                xhnVar.c(ihnVar2);
                                try {
                                    fu8Var.f(ihnVar2);
                                } catch (Throwable th) {
                                    hvo.K(th);
                                    ihnVar2.b(th);
                                }
                            } catch (NullPointerException e) {
                                throw e;
                            } catch (Throwable th2) {
                                hvo.K(th2);
                                eo1.E(th2);
                                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                                nullPointerException.initCause(th2);
                                throw nullPointerException;
                            }
                        } catch (NullPointerException e2) {
                            throw e2;
                        } catch (Throwable th3) {
                            hvo.K(th3);
                            eo1.E(th3);
                            NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                            nullPointerException2.initCause(th3);
                            throw nullPointerException2;
                        }
                    }
                }, (byte) 2);
        }
    }

    public /* synthetic */ b91(jpi jpiVar, long j, boolean z) {
        this.e = jpiVar;
        this.c = j;
        this.d = z;
    }
}
