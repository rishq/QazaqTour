package defpackage;

import com.alltrails.model.rpc.response.UserListCollectionResponse;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w94 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;

    public /* synthetic */ w94(List list, byte b) {
        this.b = b;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        byte b = this.b;
        boolean z = false;
        byte b2 = 1;
        List list = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                return new leb(odg.m580constructorimpl((String) list.get(iIntValue % list.size())), new apy(fbu.f(iIntValue + 1, "Trail photo ")), null, null, 28);
            case 1:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, tb20.a, 3);
                m0iVar.f(list.size(), null, new sk(list, (byte) 6), new gh5(true, 2039820996, new dw(list, list, b2)));
                return Unit.a;
            case 2:
                Long l = (Long) obj;
                if (l.longValue() != 0 && (list == null || !list.contains(l))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.K(yr9Var, ofj.M(list, Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) / 3.0f, Float.intBitsToFloat((int) (4294967295L & yr9Var.e())), 8), 0L, 0L, 0.0f, null, 126);
                return Unit.a;
            case 4:
                Throwable th = (Throwable) obj;
                th.getClass();
                cn3.i0("ListWorker", String.format("Error retrieving lists for current user", Arrays.copyOf(new Object[0], 0)), th, list);
                return UserListCollectionResponse.NONE;
            case 5:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                list.add(b40Var);
                return Unit.a;
            case 6:
                ya30 ya30Var = (ya30) obj;
                ya30Var.getClass();
                new de5(new kty((qty) ya30Var, list, b2), (byte) 1).d();
                return Unit.a;
            case 7:
                return ((qt) list.get(((Integer) obj).intValue())).a;
            case 8:
                List list2 = this.c;
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                rt60 rt60VarB0 = yr9Var2.B0();
                long jO = rt60VarB0.o();
                rt60VarB0.k().q();
                try {
                    ((s0f) rt60VarB0.b).A(1.7f, 1.0f, 0L);
                    j = jO;
                    try {
                        yr9.K(yr9Var2, new nwr(list2, null, 0L, Math.max(Float.intBitsToFloat((int) (yr9Var2.e() >> 32)), Float.intBitsToFloat((int) (4294967295L & yr9Var2.e())))), 0L, 0L, 0.0f, null, 126);
                        u.D(rt60VarB0, j);
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        u.D(rt60VarB0, j);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = jO;
                }
                break;
            case 9:
                Map map = (Map) obj;
                map.getClass();
                return new Pair(map, list);
            default:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                cn3.i0("ReviewWorker", String.format("Error retrieving reviews", Arrays.copyOf(new Object[0], 0)), th4, list);
                return null;
        }
    }
}
