package defpackage;

import com.alltrails.alltrails.worker.map.MapDownloadException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nlw implements kmw {
    public final bdj a;
    public final wvh b;
    public final wvh c;
    public final tfj d;
    public final to6 e;
    public final io6 f;
    public final ConcurrentHashMap g;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap.KeySetView i;
    public final ConcurrentHashMap j;

    public nlw(bdj bdjVar, wvh wvhVar, wvh wvhVar2, tfj tfjVar, to6 to6Var, io6 io6Var) {
        bdjVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        tfjVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = bdjVar;
        this.b = wvhVar;
        this.c = wvhVar2;
        this.d = tfjVar;
        this.e = to6Var;
        this.f = io6Var;
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        this.i = keySetViewNewKeySet;
        this.j = new ConcurrentHashMap();
    }

    @Override // defpackage.bo9
    public final void a(long j, Integer num, boolean z, Throwable th) {
        wvh wvhVar = this.c;
        if (th != null || num == null) {
            Object obj = wvhVar.get();
            obj.getClass();
            ((co9) obj).a(j, th, false);
            return;
        }
        (z ? this.h : this.g).put(Long.valueOf(j), num);
        Pair pairC = c(j);
        if (((Number) pairC.b).intValue() == ((Number) pairC.c).intValue()) {
            Object obj2 = wvhVar.get();
            obj2.getClass();
            ((co9) obj2).a(j, null, false);
        }
    }

    @Override // defpackage.bo9
    public final void b(long j, Throwable th, boolean z) {
        if (this.i.remove(Long.valueOf(j))) {
            Pair pairC = c(j);
            int iIntValue = ((Number) pairC.b).intValue();
            int iIntValue2 = ((Number) pairC.c).intValue();
            this.g.remove(Long.valueOf(j));
            this.h.remove(Long.valueOf(j));
            v30 v30Var = (v30) this.j.remove(Long.valueOf(j));
            io6 io6Var = this.f;
            to6 to6Var = this.e;
            bdj bdjVar = this.a;
            if (th != null) {
                bdjVar.b(j, th, iIntValue / iIntValue2);
                if (v30Var != null) {
                    ln1.f0(to6Var, io6Var, null, new ji1(this, v30Var.a, (Continuation) null, (byte) 26), 2);
                    return;
                }
                return;
            }
            if (!z) {
                bdjVar.a(j);
                return;
            }
            bdjVar.b(j, MapDownloadException.MapboxDownloadCancelled.c, iIntValue / iIntValue2);
            if (v30Var != null) {
                ln1.f0(to6Var, io6Var, null, new ji1(this, v30Var.a, (Continuation) null, (byte) 26), 2);
            }
        }
    }

    public final Pair c(long j) {
        Integer num = (Integer) this.h.get(Long.valueOf(j));
        Integer num2 = (Integer) this.g.get(Long.valueOf(j));
        int iIntValue = num2 != null ? num2.intValue() : 0;
        if (num != null) {
            iIntValue += num.intValue();
        }
        return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(num == null ? 100 : 200));
    }
}
