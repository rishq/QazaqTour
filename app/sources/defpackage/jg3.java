package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import com.mapbox.bindgen.Value;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpStatement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class jg3 {
    public static /* synthetic */ int A(f44 f44Var) {
        if (f44Var == null) {
            return -1;
        }
        if (f44Var instanceof e44) {
            return 0;
        }
        if (f44Var instanceof d44) {
            return 1;
        }
        if (f44Var instanceof y34) {
            return 2;
        }
        if (f44Var instanceof x34) {
            return 3;
        }
        if (f44Var instanceof b44) {
            return 4;
        }
        if (f44Var instanceof z34) {
            return 5;
        }
        return f44Var instanceof a44 ? 6 : -2;
    }

    public static /* synthetic */ int B(erj erjVar) {
        if (erjVar instanceof oqj) {
            return 0;
        }
        if (erjVar instanceof tqj) {
            return 1;
        }
        if (erjVar instanceof drj) {
            return 2;
        }
        if (erjVar instanceof pqj) {
            return 3;
        }
        if (erjVar instanceof sqj) {
            return 4;
        }
        if (erjVar instanceof qqj) {
            return 5;
        }
        if (erjVar instanceof rqj) {
            return 6;
        }
        if (erjVar instanceof vqj) {
            return 7;
        }
        if (erjVar instanceof yqj) {
            return 8;
        }
        if (erjVar instanceof nqj) {
            return 9;
        }
        if (erjVar instanceof xqj) {
            return 10;
        }
        if (erjVar instanceof zqj) {
            return 11;
        }
        if (erjVar instanceof wqj) {
            return 12;
        }
        return erjVar instanceof uqj ? 13 : -2;
    }

    public static /* synthetic */ int C(f44 f44Var) {
        if (f44Var == null) {
            return -1;
        }
        if (f44Var instanceof d44) {
            return 0;
        }
        if (f44Var instanceof e44) {
            return 1;
        }
        if (f44Var instanceof y34) {
            return 2;
        }
        if (f44Var instanceof x34) {
            return 3;
        }
        if (f44Var instanceof b44) {
            return 4;
        }
        if (f44Var instanceof z34) {
            return 5;
        }
        return f44Var instanceof a44 ? 6 : -2;
    }

    public static /* synthetic */ int D(f44 f44Var) {
        if (f44Var == null) {
            return -1;
        }
        if (f44Var instanceof d44) {
            return 0;
        }
        if (f44Var instanceof e44) {
            return 1;
        }
        if (f44Var instanceof x34) {
            return 2;
        }
        if (f44Var instanceof y34) {
            return 3;
        }
        if (f44Var instanceof z34) {
            return 4;
        }
        if (f44Var instanceof a44) {
            return 5;
        }
        return f44Var instanceof b44 ? 6 : -2;
    }

    public static int a(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int b(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static cj8 c(zi8 zi8Var, String str) {
        zi8Var.getClass();
        return new cj8(str);
    }

    public static apy d(wce wceVar, int i, String str) {
        wceVar.F0(i);
        return new apy(str);
    }

    public static Object e(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static String f(StringBuilder sb, wce wceVar) {
        sb.append(UUID.randomUUID());
        String string = sb.toString();
        wceVar.R0(string);
        return string;
    }

    public static String g(StringBuilder sb, Value value, char c) {
        sb.append(value);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder h(String str, z210 z210Var, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z210Var);
        sb.append(str2);
        return sb;
    }

    public static Map i(Long l, String str) {
        return rjk.b(new Pair(str, l));
    }

    public static void j(long j, String str, String str2, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        sb.append(str2);
    }

    public static void k(gm4 gm4Var, String str, b5c b5cVar) {
        gm4Var.getClass();
        gm4Var.g(new skr(str, b5cVar));
    }

    public static void l(p9d p9dVar, y4c y4cVar, String str) {
        y4cVar.e(p9dVar.getKey());
        y4cVar.h(str);
    }

    public static void m(String str, String str2, String str3) {
        sm30.I(str3, str + str2);
    }

    public static void n(String str, String str2, String str3, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void o(StringBuilder sb, String str, double d, String str2) {
        sb.append(str);
        sb.append(d);
        sb.append(str2);
    }

    public static void p(HashMap map, String str, Integer num, int i, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i));
    }

    public static /* synthetic */ void q(List list) {
        throw new ClassCastException();
    }

    public static /* synthetic */ boolean r(sm3 sm3Var, nbv nbvVar, th4 th4Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sm3.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(sm3Var, nbvVar, th4Var)) {
            if (atomicReferenceFieldUpdater.get(sm3Var) != nbvVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean s(sm3 sm3Var, nbv nbvVar, nbv nbvVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sm3.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(sm3Var, nbvVar, nbvVar2)) {
            if (atomicReferenceFieldUpdater.get(sm3Var) != nbvVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean t(d74 d74Var, q6n q6nVar, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d74.g;
        while (!atomicReferenceFieldUpdater.compareAndSet(d74Var, q6nVar, obj)) {
            if (atomicReferenceFieldUpdater.get(d74Var) != q6nVar) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(a.c cVar, a.b bVar, a.c cVar2) {
        cVar.getClass();
        return Intrinsics.f(cVar2, bVar.getPUBLIC());
    }

    public static /* synthetic */ int v(f44 f44Var) {
        if (f44Var instanceof d44) {
            return 0;
        }
        if (f44Var instanceof e44) {
            return 1;
        }
        if (f44Var instanceof y34) {
            return 2;
        }
        if (f44Var instanceof z34) {
            return 3;
        }
        if (f44Var instanceof a44) {
            return 4;
        }
        if (f44Var instanceof x34) {
            return 5;
        }
        return f44Var instanceof b44 ? 6 : -2;
    }

    public static /* synthetic */ int w(p45 p45Var) {
        if (p45Var instanceof rh3) {
            return 0;
        }
        if (p45Var instanceof ph3) {
            return 3;
        }
        return p45Var instanceof qh3 ? 4 : -2;
    }

    public static /* synthetic */ int x(nf5 nf5Var) {
        if (nf5Var == null) {
            return -1;
        }
        if (nf5Var instanceof lf5) {
            return 0;
        }
        return nf5Var instanceof mf5 ? 1 : -2;
    }

    public static /* synthetic */ int y(u8g u8gVar) {
        if (u8gVar == null) {
            return -1;
        }
        if (u8gVar instanceof s8g) {
            return 0;
        }
        return u8gVar instanceof t8g ? 1 : -2;
    }

    public static /* synthetic */ int z(erj erjVar) {
        if (erjVar instanceof oqj) {
            return 0;
        }
        if (erjVar instanceof tqj) {
            return 1;
        }
        if (erjVar instanceof drj) {
            return 2;
        }
        if (erjVar instanceof pqj) {
            return 3;
        }
        if (erjVar instanceof xqj) {
            return 4;
        }
        if (erjVar instanceof zqj) {
            return 5;
        }
        if (erjVar instanceof wqj) {
            return 6;
        }
        if (erjVar instanceof sqj) {
            return 7;
        }
        if (erjVar instanceof qqj) {
            return 8;
        }
        if (erjVar instanceof rqj) {
            return 9;
        }
        if (erjVar instanceof vqj) {
            return 10;
        }
        if (erjVar instanceof yqj) {
            return 11;
        }
        if (erjVar instanceof nqj) {
            return 12;
        }
        return erjVar instanceof uqj ? 13 : -2;
    }
}
